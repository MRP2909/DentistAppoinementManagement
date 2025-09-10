package com.dentistapplication.appointment.service;

import java.util.List;

import com.dentistapplication.appointment.dto.AppointmentRequest;
import com.dentistapplication.appointment.dto.AppointmentResponse;

public interface AppointmentService {

	AppointmentResponse createAppointment(AppointmentRequest appointmentRequest);

	AppointmentResponse getAppointmentById(Long id);

	List<AppointmentResponse> getAllAppointments();

	AppointmentResponse updateAppointDetails(Long id, AppointmentRequest appointmentRequest);
	List<AppointmentResponse> getAppointmentsByPatient(Long patientId);
	

	String deleteAppointment(Long patientId);

}
