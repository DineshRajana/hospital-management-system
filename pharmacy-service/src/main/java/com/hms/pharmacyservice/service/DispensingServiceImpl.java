package com.hms.pharmacyservice.service;

import com.hms.pharmacyservice.dto.DispensingItemRequestDTO;
import com.hms.pharmacyservice.dto.DispensingItemResponseDTO;
import com.hms.pharmacyservice.dto.DispensingRequestDTO;
import com.hms.pharmacyservice.dto.DispensingResponseDTO;
import com.hms.pharmacyservice.entity.Dispensing;
import com.hms.pharmacyservice.entity.DispensingItem;
import com.hms.pharmacyservice.entity.Prescription;
import com.hms.pharmacyservice.entity.PrescriptionItem;
import com.hms.pharmacyservice.entity.PrescriptionStatus;
import com.hms.pharmacyservice.entity.InventoryTransactionType;
import com.hms.pharmacyservice.dto.InventoryTransactionRequestDTO;
import com.hms.pharmacyservice.repository.DispensingItemRepository;
import com.hms.pharmacyservice.repository.DispensingRepository;
import com.hms.pharmacyservice.repository.PrescriptionItemRepository;
import com.hms.pharmacyservice.repository.PrescriptionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class DispensingServiceImpl
        implements DispensingService {

    private final DispensingRepository dispensingRepository;

    private final DispensingItemRepository dispensingItemRepository;

    private final PrescriptionRepository prescriptionRepository;

    private final PrescriptionItemRepository prescriptionItemRepository;

    private final InventoryService inventoryService;

    @Override
    public DispensingResponseDTO createDispensing(
            DispensingRequestDTO requestDTO,
            Long pharmacistId) {

        /*
         * =========================================================
         * 1. Find prescription
         * =========================================================
         */

        Prescription prescription =
                prescriptionRepository
                        .findById(requestDTO.getPrescriptionId())
                        .orElseThrow(() ->
                                new IllegalStateException(
                                        "Prescription not found with id "
                                                + requestDTO.getPrescriptionId()
                                )
                        );

        /*
         * =========================================================
         * 2. Validate prescription status
         * =========================================================
         */

        if (prescription.getStatus()
                == PrescriptionStatus.CANCELLED) {

            throw new IllegalStateException(
                    "Cancelled prescription cannot be dispensed"
            );
        }

        if (prescription.getStatus()
                == PrescriptionStatus.DISPENSED) {

            throw new IllegalStateException(
                    "Prescription is already fully dispensed"
            );
        }

        /*
         * =========================================================
         * 3. Create dispensing record
         * =========================================================
         */

        Dispensing dispensing =
                Dispensing.builder()
                        .prescriptionId(
                                prescription.getId())
                        .patientId(
                                prescription.getPatientId())
                        .pharmacistId(
                                pharmacistId)
                        .dispensingDate(
                                LocalDateTime.now())
                        .notes(
                                requestDTO.getNotes())
                        .build();

        Dispensing savedDispensing =
                dispensingRepository.save(dispensing);

        /*
         * =========================================================
         * 4. Process each dispensing item
         * =========================================================
         */

        for (DispensingItemRequestDTO requestItem
                : requestDTO.getItems()) {

            PrescriptionItem prescriptionItem =
                    prescriptionItemRepository
                            .findById(
                                    requestItem
                                            .getPrescriptionItemId())
                            .orElseThrow(() ->
                                    new IllegalStateException(
                                            "Prescription item not found with id "
                                                    + requestItem
                                                    .getPrescriptionItemId()
                                    )
                            );

            /*
             * Make sure the item belongs to this prescription.
             */

            if (!prescriptionItem
                    .getPrescription()
                    .getId()
                    .equals(prescription.getId())) {

                throw new IllegalStateException(
                        "Prescription item "
                                + prescriptionItem.getId()
                                + " does not belong to prescription "
                                + prescription.getId()
                );
            }

            /*
             * =====================================================
             * Calculate remaining quantity
             * =====================================================
             */

            int prescribedQuantity =
                    prescriptionItem.getQuantity();

            int alreadyDispensed =
                    prescriptionItem
                            .getDispensedQuantity();

            int remainingQuantity =
                    prescribedQuantity
                            - alreadyDispensed;

            /*
             * Requested quantity cannot exceed remaining
             * prescribed quantity.
             */

            if (requestItem.getQuantity()
                    > remainingQuantity) {

                throw new IllegalStateException(
                        "Cannot dispense "
                                + requestItem.getQuantity()
                                + " units for prescription item "
                                + prescriptionItem.getId()
                                + ". Remaining quantity: "
                                + remainingQuantity
                );
            }

            /*
             * =====================================================
             * Create INVENTORY STOCK_OUT
             * =====================================================
             *
             * InventoryService is responsible for:
             *
             * - checking stock
             * - reducing stock
             * - creating inventory transaction
             */

            InventoryTransactionRequestDTO inventoryRequest =
                    InventoryTransactionRequestDTO.builder()
                            .medicineId(
                                    prescriptionItem
                                            .getMedicineId())
                            .batchNumber(
                                    "DISPENSING-"
                                            + savedDispensing.getId())
                            .transactionType(
                                    InventoryTransactionType.STOCK_OUT)
                            .quantity(
                                    requestItem.getQuantity())
                            .unitPrice(null)
                            .referenceNumber(
                                    "DISP-"
                                            + savedDispensing.getId())
                            .reason(
                                    "Prescription dispensing")
                            .supplierName(null)
                            .expiryDate(null)
                            .build();

            inventoryService.createTransaction(
                    inventoryRequest);

            /*
             * =====================================================
             * Update prescription item
             * =====================================================
             */

            prescriptionItem.setDispensedQuantity(
                    alreadyDispensed
                            + requestItem.getQuantity());

            prescriptionItemRepository.save(
                    prescriptionItem);

            /*
             * =====================================================
             * Create dispensing item
             * =====================================================
             */

            DispensingItem dispensingItem =
                    DispensingItem.builder()
                            .dispensing(
                                    savedDispensing)
                            .prescriptionItemId(
                                    prescriptionItem.getId())
                            .medicineId(
                                    prescriptionItem
                                            .getMedicineId())
                            .quantity(
                                    requestItem.getQuantity())
                            .build();

            dispensingItemRepository.save(
                    dispensingItem);
        }

        /*
         * =========================================================
         * 5. Determine prescription status
         * =========================================================
         */

        List<PrescriptionItem> allItems =
                prescriptionItemRepository
                        .findByPrescriptionId(
                                prescription.getId());

        boolean fullyDispensed =
                allItems.stream()
                        .allMatch(item ->
                                item.getDispensedQuantity()
                                        >= item.getQuantity());

        boolean partiallyDispensed =
                allItems.stream()
                        .anyMatch(item ->
                                item.getDispensedQuantity() > 0);

        if (fullyDispensed) {

            prescription.setStatus(
                    PrescriptionStatus.DISPENSED);

        } else if (partiallyDispensed) {

            prescription.setStatus(
                    PrescriptionStatus.PARTIALLY_DISPENSED);

        } else {

            prescription.setStatus(
                    PrescriptionStatus.ACTIVE);
        }

        prescriptionRepository.save(prescription);

        /*
         * =========================================================
         * 6. Return response
         * =========================================================
         */

        return toResponse(savedDispensing);
    }

    // =============================================================
    // Get dispensing by ID
    // =============================================================

    @Override
    @Transactional(readOnly = true)
    public DispensingResponseDTO getDispensingById(
            Long id) {

        Dispensing dispensing =
                dispensingRepository
                        .findById(id)
                        .orElseThrow(() ->
                                new IllegalStateException(
                                        "Dispensing not found with id "
                                                + id
                                )
                        );

        return toResponse(dispensing);
    }

    // =============================================================
    // Get all dispensings
    // =============================================================

    @Override
    @Transactional(readOnly = true)
    public List<DispensingResponseDTO> getAllDispensings() {

        return dispensingRepository
                .findAll()
                .stream()
                .map(this::toResponse)
                .toList();
    }

    // =============================================================
    // Get by prescription
    // =============================================================

    @Override
    @Transactional(readOnly = true)
    public List<DispensingResponseDTO>
    getDispensingsByPrescription(
            Long prescriptionId) {

        return dispensingRepository
                .findByPrescriptionId(prescriptionId)
                .stream()
                .map(this::toResponse)
                .toList();
    }

    // =============================================================
    // Get by patient
    // =============================================================

    @Override
    @Transactional(readOnly = true)
    public List<DispensingResponseDTO>
    getDispensingsByPatient(
            Long patientId) {

        return dispensingRepository
                .findByPatientId(patientId)
                .stream()
                .map(this::toResponse)
                .toList();
    }

    // =============================================================
    // Convert entity to response
    // =============================================================

    private DispensingResponseDTO toResponse(
            Dispensing dispensing) {

        List<DispensingItemResponseDTO> items =
                dispensingItemRepository
                        .findByDispensingId(
                                dispensing.getId())
                        .stream()
                        .map(this::toItemResponse)
                        .toList();

        return DispensingResponseDTO.builder()
                .id(dispensing.getId())
                .prescriptionId(
                        dispensing.getPrescriptionId())
                .patientId(
                        dispensing.getPatientId())
                .pharmacistId(
                        dispensing.getPharmacistId())
                .dispensingDate(
                        dispensing.getDispensingDate())
                .notes(
                        dispensing.getNotes())
                .items(items)
                .build();
    }

    private DispensingItemResponseDTO toItemResponse(
            DispensingItem item) {

        return DispensingItemResponseDTO.builder()
                .id(item.getId())
                .prescriptionItemId(
                        item.getPrescriptionItemId())
                .medicineId(
                        item.getMedicineId())
                .quantity(
                        item.getQuantity())
                .build();
    }
}