package com.dentistapplication.appointment.controller;

import java.util.List;

import org.apache.coyote.BadRequestException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.dentistapplication.appointment.dto.AppointmentRequest;
import com.dentistapplication.appointment.dto.AppointmentResponse;
import com.dentistapplication.appointment.service.AppointmentService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/dentalAppointment")
public class AppointmentController {

	private final AppointmentService appointmentService;

	private final Logger logger = LoggerFactory.getLogger(AppointmentController.class);

	// Working
	@PostMapping("/createAppointment")
	public ResponseEntity<AppointmentResponse> createAppointment(
			@Valid @RequestBody AppointmentRequest appointmentRequest) throws BadRequestException {
		logger.info("POST /api/appointments - Request received for patientId={}", appointmentRequest.patientId());

		return ResponseEntity.status(HttpStatus.CREATED).body(appointmentService.createAppointment(appointmentRequest));
	}

	// working
	@GetMapping("/getAppointById/{id}")
	public ResponseEntity<AppointmentResponse> getById(@PathVariable Long id) {
		logger.info("GET /api/appointments/{} - Fetching appointment", id);

		return ResponseEntity.ok(appointmentService.getAppointmentById(id));
	}

	// working
	@GetMapping("/patient/{patientId}")
	public ResponseEntity<List<AppointmentResponse>> getByPatient(@PathVariable Long patientId) {

		logger.info("GET /patient/{patientId/{} - Fetching appointments by ptientId", patientId);
		return ResponseEntity.ok(appointmentService.getAppointmentsByPatient(patientId));
	}

	// delete patient id details
	@DeleteMapping("/deleteByPatientId/{patientId}")
	public ResponseEntity<String> deleteByPatientId(@PathVariable Long patientId) {
		logger.info("Delete /deleteByPatientId/{patientId} - Request received for patientId={}", patientId);
		return ResponseEntity.ok(appointmentService.deleteAppointment(patientId));
	}
}
