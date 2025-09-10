package com.dentistapplication.appointment.service;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.web.client.ResourceAccessException;

import com.dentistapplication.appointment.Entity.Appointment;
import com.dentistapplication.appointment.dto.AppointmentRequest;
import com.dentistapplication.appointment.dto.AppointmentResponse;
import com.dentistapplication.appointment.exception.ResourceNotFoundException;
import com.dentistapplication.appointment.mapper.AppointmentMapper;
import com.dentistapplication.appointment.repository.AppointmentRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AppointmentServiceImpl implements AppointmentService {

	private final AppointmentRepository appointmentRepository;
	
	private final Logger logger = LoggerFactory.getLogger(AppointmentServiceImpl.class);
	

	@Override
	public AppointmentResponse createAppointment(AppointmentRequest appointmentRequest) {
		  logger.info("Creating appointment for patientId={}", appointmentRequest.patientId());
		  
		Appointment appointmentEntity = AppointmentMapper.toEntity(appointmentRequest);

		Appointment appointSaved = appointmentRepository.save(appointmentEntity);
		return AppointmentMapper.toResponse(appointSaved);

	}

	@Override
	public AppointmentResponse getAppointmentById(Long id) {

		Appointment appointmentEntity = appointmentRepository.findById(id)
				.orElseThrow(() -> new ResourceAccessException("Appointment Not found :" + id));

		return AppointmentMapper.toResponse(appointmentEntity);

	}

	@Override
	public String deleteAppointment(Long patientId) {
		if (!appointmentRepository.existsById(patientId)) {
			throw new ResourceNotFoundException("Appointment not found: " + patientId);
		}
		appointmentRepository.deleteById(patientId);
		return "Patient details deleted succesfully...";
	}

	@Override
	public List<AppointmentResponse> getAllAppointments() {
		return appointmentRepository.findAll().stream().map(AppointmentMapper::toResponse).toList();
	}

	@Override
	public AppointmentResponse updateAppointDetails(Long id, AppointmentRequest appointmentRequest) {
		Appointment appointmentEntity = appointmentRepository.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("Appointment not found: " + id));
		appointmentEntity.setName(appointmentRequest.name());
		appointmentEntity.setAge(appointmentRequest.age());
		appointmentEntity.setAddress(appointmentRequest.address());
		appointmentEntity.setContact(appointmentRequest.contact());
		appointmentEntity.setAppointmentDate(appointmentRequest.appointmentDate());
		return AppointmentMapper.toResponse(appointmentRepository.save(appointmentEntity));
	}

	@Override
	public List<AppointmentResponse> getAppointmentsByPatient(Long patientId) {
		return appointmentRepository.findByPatientId(patientId).stream().map(AppointmentMapper::toResponse).toList();
	}

}
