package com.hms.pharmacyservice.repository;

import com.hms.pharmacyservice.entity.Dispensing;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface DispensingRepository
        extends JpaRepository<Dispensing, Long> {

    List<Dispensing> findByPrescriptionId(
            Long prescriptionId);

    List<Dispensing> findByPatientId(
            Long patientId);

    List<Dispensing> findByPharmacistId(
            Long pharmacistId);
}