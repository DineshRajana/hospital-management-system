package com.hms.pharmacyservice.repository;

import com.hms.pharmacyservice.entity.InventoryTransaction;
import com.hms.pharmacyservice.entity.InventoryTransactionType;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface InventoryTransactionRepository
        extends JpaRepository<InventoryTransaction, Long> {

    List<InventoryTransaction> findByMedicineId(Long medicineId);

    List<InventoryTransaction> findByMedicineIdOrderByTransactionDateDesc(
            Long medicineId);

    List<InventoryTransaction> findByTransactionType(
            InventoryTransactionType transactionType);

    List<InventoryTransaction> findByBatchNumber(
            String batchNumber);
}