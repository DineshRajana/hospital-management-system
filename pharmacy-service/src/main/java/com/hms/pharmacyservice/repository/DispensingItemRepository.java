package com.hms.pharmacyservice.repository;

import com.hms.pharmacyservice.entity.DispensingItem;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface DispensingItemRepository
        extends JpaRepository<DispensingItem, Long> {

    List<DispensingItem> findByDispensingId(
            Long dispensingId);

    List<DispensingItem> findByPrescriptionItemId(
            Long prescriptionItemId);

    List<DispensingItem> findByMedicineId(
            Long medicineId);
}