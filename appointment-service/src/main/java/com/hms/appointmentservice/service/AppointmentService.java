package com.hms.appointmentservice.service;

import com.hms.appointmentservice.dto.AppointmentRequestDTO;
import com.hms.appointmentservice.dto.AppointmentResponseDTO;
import com.hms.appointmentservice.entity.AppointmentStatus;

import java.time.LocalDate;
import java.util.List;

public interface AppointmentService {

    AppointmentResponseDTO createAppointment(
            AppointmentRequestDTO requestDTO);

    AppointmentResponseDTO getAppointmentById(Long id);

    List<AppointmentResponseDTO> getAllAppointments();

    List<AppointmentResponseDTO> getAppointmentsByPatientId(
            Long patientId);

    List<AppointmentResponseDTO> getAppointmentsByDoctorId(
            Long doctorId);

    List<AppointmentResponseDTO> getAppointmentsByDate(
            LocalDate date);

    List<AppointmentResponseDTO> getAppointmentsByStatus(
            AppointmentStatus status);

    AppointmentResponseDTO updateAppointment(
            Long id,
            AppointmentRequestDTO requestDTO);

    AppointmentResponseDTO updateAppointmentStatus(
            Long id,
            AppointmentStatus status);

    void deleteAppointment(Long id);
}
