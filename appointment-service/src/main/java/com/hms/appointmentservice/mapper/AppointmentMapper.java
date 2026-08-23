package com.hms.appointmentservice.mapper;

import com.hms.appointmentservice.dto.AppointmentRequestDTO;
import com.hms.appointmentservice.dto.AppointmentResponseDTO;
import com.hms.appointmentservice.entity.Appointment;

public class AppointmentMapper {

    private AppointmentMapper() {
        // Utility class
    }

    public static Appointment toEntity(AppointmentRequestDTO dto) {

        return Appointment.builder()
                .patientId(dto.getPatientId())
                .doctorId(dto.getDoctorId())
                .appointmentDate(dto.getAppointmentDate())
                .appointmentTime(dto.getAppointmentTime())
                .status(dto.getStatus() != null
                        ? dto.getStatus()
                        : com.hms.appointmentservice.entity.AppointmentStatus.BOOKED)
                .reason(dto.getReason())
                .notes(dto.getNotes())
                .build();
    }

    public static AppointmentResponseDTO toResponse(Appointment appointment) {

        return AppointmentResponseDTO.builder()
                .id(appointment.getId())
                .patientId(appointment.getPatientId())
                .doctorId(appointment.getDoctorId())
                .appointmentDate(appointment.getAppointmentDate())
                .appointmentTime(appointment.getAppointmentTime())
                .status(appointment.getStatus())
                .reason(appointment.getReason())
                .notes(appointment.getNotes())
                .build();
    }
}
