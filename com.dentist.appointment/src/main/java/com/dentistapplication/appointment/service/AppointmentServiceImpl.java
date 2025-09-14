package com.dentistapplication.appointment.service;

import java.time.LocalDateTime;
import java.util.List;

import org.apache.coyote.BadRequestException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.web.client.ResourceAccessException;

import com.dentistapplication.appointment.Entity.Appointment;
import com.dentistapplication.appointment.dto.AppointmentRequest;
import com.dentistapplication.appointment.dto.AppointmentResponse;
import com.dentistapplication.appointment.exception.ResourceNotFoundException;
import com.dentistapplication.appointment.mapper.AppointmentMapper;
import com.dentistapplication.appointment.repository.AppointmentRepository;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@Transactional
public class AppointmentServiceImpl implements AppointmentService {

	private final AppointmentRepository appointmentRepository;
	private final AppointmentMapper appointmentMapper;

	private final Logger logger = LoggerFactory.getLogger(AppointmentServiceImpl.class);

	@Override
	public AppointmentResponse createAppointment(AppointmentRequest appointmentRequest) throws BadRequestException {
		logger.info("Creating appointment for patientId={}", appointmentRequest.patientId());

		// Check if patient already has an appointment
		boolean appointmentExist = appointmentRepository.existsByPatientId(appointmentRequest.patientId());

		if (appointmentExist) {
			throw new BadRequestException("You already have an active appointment booked.");
		}
		// Map DTO -> Entity
		Appointment appointment = appointmentMapper.toEntity(appointmentRequest);

		Appointment savedAppointment = appointmentRepository.save(appointment);
		return appointmentMapper.toResponse(savedAppointment);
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

	@Override
	public Page<AppointmentResponse> getAllAppointments(Pageable pageable) {
		Page<Appointment> page = appointmentRepository.findAll(pageable);
		return page.map(appointment -> AppointmentMapper.toResponse(appointment));
	}

	@Override
	public List<AppointmentResponse> getAppointmentsBetweenDates(LocalDateTime startDate, LocalDateTime endDate) {

		return appointmentRepository.findByAppointmentDateBetween(startDate, endDate).stream()
				.map(AppointmentMapper::toResponse).toList();
	}

}
