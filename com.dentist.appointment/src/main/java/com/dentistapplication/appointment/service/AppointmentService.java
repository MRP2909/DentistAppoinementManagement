package com.dentistapplication.appointment.service;

import java.time.LocalDateTime;
import java.util.List;

import org.apache.coyote.BadRequestException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.dentistapplication.appointment.dto.AppointmentRequest;
import com.dentistapplication.appointment.dto.AppointmentResponse;

public interface AppointmentService {

	AppointmentResponse createAppointment(AppointmentRequest appointmentRequest) throws BadRequestException;

	AppointmentResponse getAppointmentById(Long id);

	Page<AppointmentResponse> getAllAppointments(Pageable pageable);

	AppointmentResponse updateAppointDetails(Long id, AppointmentRequest appointmentRequest);

	List<AppointmentResponse> getAppointmentsByPatient(Long patientId);

	String deleteAppointment(Long patientId);

	List<AppointmentResponse> getAppointmentsBetweenDates(LocalDateTime startDate, LocalDateTime endDate);
}
