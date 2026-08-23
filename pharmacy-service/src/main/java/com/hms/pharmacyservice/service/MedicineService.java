package com.hms.pharmacyservice.service;

import com.hms.pharmacyservice.dto.MedicineRequestDTO;
import com.hms.pharmacyservice.dto.MedicineResponseDTO;

import java.util.List;

public interface MedicineService {

    MedicineResponseDTO createMedicine(
            MedicineRequestDTO requestDTO);

    List<MedicineResponseDTO> getAllMedicines();

    List<MedicineResponseDTO> getActiveMedicines();

    List<MedicineResponseDTO> searchMedicines(
            String name);

    List<MedicineResponseDTO> getMedicinesByCategory(
            String category);

    List<MedicineResponseDTO> getLowStockMedicines();

    MedicineResponseDTO getMedicineById(Long id);

    MedicineResponseDTO updateMedicine(
            Long id,
            MedicineRequestDTO requestDTO);

    void deactivateMedicine(Long id);

    void activateMedicine(Long id);
}