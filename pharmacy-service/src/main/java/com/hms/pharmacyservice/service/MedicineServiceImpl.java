package com.hms.pharmacyservice.service;

import com.hms.pharmacyservice.dto.MedicineRequestDTO;
import com.hms.pharmacyservice.dto.MedicineResponseDTO;
import com.hms.pharmacyservice.entity.Medicine;
import com.hms.pharmacyservice.exception.MedicineNotFoundException;
import com.hms.pharmacyservice.repository.MedicineRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class MedicineServiceImpl implements MedicineService {

    private final MedicineRepository medicineRepository;

    // =========================================================
    // CREATE
    // =========================================================

    @Override
    public MedicineResponseDTO createMedicine(
            MedicineRequestDTO requestDTO) {

        Medicine medicine = Medicine.builder()
                .medicineCode(requestDTO.getMedicineCode())
                .medicineName(requestDTO.getMedicineName())
                .genericName(requestDTO.getGenericName())
                .manufacturer(requestDTO.getManufacturer())
                .category(requestDTO.getCategory())
                .unitPrice(requestDTO.getUnitPrice())
                .stockQuantity(requestDTO.getStockQuantity())
                .reorderLevel(requestDTO.getReorderLevel())
                .expiryDate(requestDTO.getExpiryDate())
                .active(
                        requestDTO.getActive() != null
                                ? requestDTO.getActive()
                                : true
                )
                .build();

        Medicine savedMedicine =
                medicineRepository.save(medicine);

        return toResponse(savedMedicine);
    }

    // =========================================================
    // GET ALL
    // =========================================================

    @Override
    @Transactional(readOnly = true)
    public List<MedicineResponseDTO> getAllMedicines() {

        return medicineRepository.findAll()
                .stream()
                .map(this::toResponse)
                .toList();
    }

    // =========================================================
    // GET ACTIVE
    // =========================================================

    @Override
    @Transactional(readOnly = true)
    public List<MedicineResponseDTO> getActiveMedicines() {

        return medicineRepository
                .findByActiveTrue()
                .stream()
                .map(this::toResponse)
                .toList();
    }

    // =========================================================
    // SEARCH
    // =========================================================

    @Override
    @Transactional(readOnly = true)
    public List<MedicineResponseDTO> searchMedicines(
            String name) {

        return medicineRepository
                .findByMedicineNameContainingIgnoreCase(name)
                .stream()
                .map(this::toResponse)
                .toList();
    }

    // =========================================================
    // CATEGORY
    // =========================================================

    @Override
    @Transactional(readOnly = true)
    public List<MedicineResponseDTO> getMedicinesByCategory(
            String category) {

        return medicineRepository
                .findByCategoryIgnoreCase(category)
                .stream()
                .map(this::toResponse)
                .toList();
    }

    // =========================================================
    // LOW STOCK
    // =========================================================

    @Override
    @Transactional(readOnly = true)
    public List<MedicineResponseDTO> getLowStockMedicines() {

        return medicineRepository
                .findLowStockMedicines()
                .stream()
                .map(this::toResponse)
                .toList();
    }

    // =========================================================
    // GET BY ID
    // =========================================================

    @Override
    @Transactional(readOnly = true)
    public MedicineResponseDTO getMedicineById(Long id) {

        Medicine medicine =
                medicineRepository.findById(id)
                        .orElseThrow(() ->
                                new MedicineNotFoundException(
                                        "Medicine not found with id "
                                                + id));

        return toResponse(medicine);
    }

    // =========================================================
    // UPDATE
    // =========================================================

    @Override
    public MedicineResponseDTO updateMedicine(
            Long id,
            MedicineRequestDTO requestDTO) {

        Medicine medicine =
                medicineRepository.findById(id)
                        .orElseThrow(() ->
                                new MedicineNotFoundException(
                                        "Medicine not found with id "
                                                + id));

        medicine.setMedicineCode(
                requestDTO.getMedicineCode());

        medicine.setMedicineName(
                requestDTO.getMedicineName());

        medicine.setGenericName(
                requestDTO.getGenericName());

        medicine.setManufacturer(
                requestDTO.getManufacturer());

        medicine.setCategory(
                requestDTO.getCategory());

        medicine.setUnitPrice(
                requestDTO.getUnitPrice());

        medicine.setStockQuantity(
                requestDTO.getStockQuantity());

        medicine.setReorderLevel(
                requestDTO.getReorderLevel());

        medicine.setExpiryDate(
                requestDTO.getExpiryDate());

        if (requestDTO.getActive() != null) {
            medicine.setActive(
                    requestDTO.getActive());
        }

        Medicine updatedMedicine =
                medicineRepository.save(medicine);

        return toResponse(updatedMedicine);
    }

    // =========================================================
    // DEACTIVATE
    // =========================================================

    @Override
    public void deactivateMedicine(Long id) {

        Medicine medicine =
                medicineRepository.findById(id)
                        .orElseThrow(() ->
                                new MedicineNotFoundException(
                                        "Medicine not found with id "
                                                + id));

        medicine.setActive(false);

        medicineRepository.save(medicine);
    }

    // =========================================================
    // ACTIVATE
    // =========================================================

    @Override
    public void activateMedicine(Long id) {

        Medicine medicine =
                medicineRepository.findById(id)
                        .orElseThrow(() ->
                                new MedicineNotFoundException(
                                        "Medicine not found with id "
                                                + id));

        medicine.setActive(true);

        medicineRepository.save(medicine);
    }

    // =========================================================
    // ENTITY → DTO
    // =========================================================

    private MedicineResponseDTO toResponse(
            Medicine medicine) {

        return MedicineResponseDTO.builder()
                .id(medicine.getId())
                .medicineCode(
                        medicine.getMedicineCode())
                .medicineName(
                        medicine.getMedicineName())
                .genericName(
                        medicine.getGenericName())
                .manufacturer(
                        medicine.getManufacturer())
                .category(
                        medicine.getCategory())
                .unitPrice(
                        medicine.getUnitPrice())
                .stockQuantity(
                        medicine.getStockQuantity())
                .reorderLevel(
                        medicine.getReorderLevel())
                .expiryDate(
                        medicine.getExpiryDate())
                .active(
                        medicine.getActive())
                .build();
    }
}