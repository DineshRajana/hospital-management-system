package com.hms.pharmacyservice.repository;

import com.hms.pharmacyservice.entity.PrescriptionItem;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PrescriptionItemRepository
        extends JpaRepository<PrescriptionItem, Long> {

    List<PrescriptionItem> findByPrescriptionId(
            Long prescriptionId);

    List<PrescriptionItem> findByMedicineId(
            Long medicineId);
}