package com.hms.pharmacyservice.repository;

import com.hms.pharmacyservice.entity.Medicine;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface MedicineRepository
        extends JpaRepository<Medicine, Long> {

    // =========================================================
    // FIND BY MEDICINE CODE
    // =========================================================

    Optional<Medicine> findByMedicineCode(String medicineCode);

    // =========================================================
    // CHECK MEDICINE CODE
    // =========================================================

    boolean existsByMedicineCode(String medicineCode);

    // =========================================================
    // ACTIVE MEDICINES
    // =========================================================

    List<Medicine> findByActiveTrue();

    // =========================================================
    // SEARCH BY MEDICINE NAME
    // =========================================================

    List<Medicine> findByMedicineNameContainingIgnoreCase(
            String name);

    // =========================================================
    // FIND BY CATEGORY
    // =========================================================

    List<Medicine> findByCategoryIgnoreCase(
            String category);

    // =========================================================
    // LOW STOCK
    // =========================================================

    @Query("""
            SELECT m
            FROM Medicine m
            WHERE m.active = true
            AND m.stockQuantity <= m.reorderLevel
            """)
    List<Medicine> findLowStockMedicines();
}