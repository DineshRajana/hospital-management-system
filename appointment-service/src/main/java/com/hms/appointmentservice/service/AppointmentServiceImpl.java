package com.hms.appointmentservice.service;

import com.hms.appointmentservice.dto.AppointmentRequestDTO;
import com.hms.appointmentservice.dto.AppointmentResponseDTO;
import com.hms.appointmentservice.entity.Appointment;
import com.hms.appointmentservice.entity.AppointmentStatus;
import com.hms.appointmentservice.exception.AppointmentNotFoundException;
import com.hms.appointmentservice.mapper.AppointmentMapper;
import com.hms.appointmentservice.repository.AppointmentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class AppointmentServiceImpl implements AppointmentService {

    private final AppointmentRepository appointmentRepository;

    @Override
    public AppointmentResponseDTO createAppointment(
            AppointmentRequestDTO requestDTO) {

        // Prevent double booking of the same doctor
        boolean alreadyBooked =
                appointmentRepository
                        .existsByDoctorIdAndAppointmentDateAndAppointmentTime(
                                requestDTO.getDoctorId(),
                                requestDTO.getAppointmentDate(),
                                requestDTO.getAppointmentTime());

        if (alreadyBooked) {
            throw new IllegalStateException(
                    "Doctor is already booked for the selected date and time");
        }

        Appointment appointment =
                AppointmentMapper.toEntity(requestDTO);

        Appointment savedAppointment =
                appointmentRepository.save(appointment);

        return AppointmentMapper.toResponse(savedAppointment);
    }

    @Override
    @Transactional(readOnly = true)
    public AppointmentResponseDTO getAppointmentById(Long id) {

        Appointment appointment =
                appointmentRepository.findById(id)
                        .orElseThrow(() ->
                                new AppointmentNotFoundException(
                                        "Appointment not found with id " + id));

        return AppointmentMapper.toResponse(appointment);
    }

    @Override
    @Transactional(readOnly = true)
    public List<AppointmentResponseDTO> getAllAppointments() {

        return appointmentRepository.findAll()
                .stream()
                .map(AppointmentMapper::toResponse)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<AppointmentResponseDTO> getAppointmentsByPatientId(
            Long patientId) {

        return appointmentRepository
                .findByPatientId(patientId)
                .stream()
                .map(AppointmentMapper::toResponse)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<AppointmentResponseDTO> getAppointmentsByDoctorId(
            Long doctorId) {

        return appointmentRepository
                .findByDoctorId(doctorId)
                .stream()
                .map(AppointmentMapper::toResponse)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<AppointmentResponseDTO> getAppointmentsByDate(
            LocalDate date) {

        return appointmentRepository
                .findByAppointmentDate(date)
                .stream()
                .map(AppointmentMapper::toResponse)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<AppointmentResponseDTO> getAppointmentsByStatus(
            AppointmentStatus status) {

        return appointmentRepository
                .findByStatus(status)
                .stream()
                .map(AppointmentMapper::toResponse)
                .toList();
    }

    @Override
    public AppointmentResponseDTO updateAppointment(
            Long id,
            AppointmentRequestDTO requestDTO) {

        Appointment appointment =
                appointmentRepository.findById(id)
                        .orElseThrow(() ->
                                new AppointmentNotFoundException(
                                        "Appointment not found with id " + id));

        // Check whether doctor/date/time has changed
        boolean slotChanged =
                !appointment.getDoctorId()
                        .equals(requestDTO.getDoctorId())
                        || !appointment.getAppointmentDate()
                        .equals(requestDTO.getAppointmentDate())
                        || !appointment.getAppointmentTime()
                        .equals(requestDTO.getAppointmentTime());

        // Prevent double booking when the appointment slot changes
        if (slotChanged) {

            boolean alreadyBooked =
                    appointmentRepository
                            .existsByDoctorIdAndAppointmentDateAndAppointmentTime(
                                    requestDTO.getDoctorId(),
                                    requestDTO.getAppointmentDate(),
                                    requestDTO.getAppointmentTime());

            if (alreadyBooked) {
                throw new IllegalStateException(
                        "Doctor is already booked for the selected date and time");
            }
        }

        appointment.setPatientId(requestDTO.getPatientId());
        appointment.setDoctorId(requestDTO.getDoctorId());
        appointment.setAppointmentDate(
                requestDTO.getAppointmentDate());
        appointment.setAppointmentTime(
                requestDTO.getAppointmentTime());
        appointment.setReason(requestDTO.getReason());
        appointment.setNotes(requestDTO.getNotes());

        if (requestDTO.getStatus() != null) {
            appointment.setStatus(requestDTO.getStatus());
        }

        Appointment updatedAppointment =
                appointmentRepository.save(appointment);

        return AppointmentMapper.toResponse(updatedAppointment);
    }

    @Override
    public AppointmentResponseDTO updateAppointmentStatus(
            Long id,
            AppointmentStatus status) {

        Appointment appointment =
                appointmentRepository.findById(id)
                        .orElseThrow(() ->
                                new AppointmentNotFoundException(
                                        "Appointment not found with id " + id));

        appointment.setStatus(status);

        Appointment updatedAppointment =
                appointmentRepository.save(appointment);

        return AppointmentMapper.toResponse(updatedAppointment);
    }

    @Override
    public void deleteAppointment(Long id) {

        Appointment appointment =
                appointmentRepository.findById(id)
                        .orElseThrow(() ->
                                new AppointmentNotFoundException(
                                        "Appointment not found with id " + id));

        appointmentRepository.delete(appointment);
    }
}