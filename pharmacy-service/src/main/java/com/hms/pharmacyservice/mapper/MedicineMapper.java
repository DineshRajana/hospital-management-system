package com.hms.pharmacyservice.mapper;

import com.hms.pharmacyservice.dto.MedicineRequestDTO;
import com.hms.pharmacyservice.dto.MedicineResponseDTO;
import com.hms.pharmacyservice.entity.Medicine;

public final class MedicineMapper {

    private MedicineMapper() {
    }

    public static Medicine toEntity(MedicineRequestDTO dto) {

        return Medicine.builder()
                .medicineCode(dto.getMedicineCode())
                .medicineName(dto.getMedicineName())
                .genericName(dto.getGenericName())
                .manufacturer(dto.getManufacturer())
                .category(dto.getCategory())
                .unitPrice(dto.getUnitPrice())
                .stockQuantity(dto.getStockQuantity())
                .reorderLevel(dto.getReorderLevel())
                .expiryDate(dto.getExpiryDate())
                .active(dto.getActive() != null
                        ? dto.getActive()
                        : true)
                .build();
    }

    public static MedicineResponseDTO toResponse(Medicine medicine) {

        return MedicineResponseDTO.builder()
                .id(medicine.getId())
                .medicineCode(medicine.getMedicineCode())
                .medicineName(medicine.getMedicineName())
                .genericName(medicine.getGenericName())
                .manufacturer(medicine.getManufacturer())
                .category(medicine.getCategory())
                .unitPrice(medicine.getUnitPrice())
                .stockQuantity(medicine.getStockQuantity())
                .reorderLevel(medicine.getReorderLevel())
                .expiryDate(medicine.getExpiryDate())
                .active(medicine.getActive())
                .build();
    }
}