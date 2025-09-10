package com.dentistapplication.appointment.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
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
public class AppintmentController {

	private final AppointmentService appointmentService;

	// TODO : not able to add the data
	@PostMapping("/createAppointment")
	public ResponseEntity<AppointmentResponse> createAppointment(
			@Valid @RequestBody AppointmentRequest appointmentRequest) {

		return ResponseEntity.status(HttpStatus.CREATED).body(appointmentService.createAppointment(appointmentRequest));
	}

	// working
	@GetMapping("/getAppointById/{id}")
	public ResponseEntity<AppointmentResponse> getById(@PathVariable Long id) {
		return ResponseEntity.ok(appointmentService.getAppointmentById(id));
	}

	// TODO : Not working reply is getting blank
	@GetMapping("/patient/{patientId}")
	public ResponseEntity<List<AppointmentResponse>> getByPatient(@PathVariable Long patientId) {
		return ResponseEntity.ok(appointmentService.getAppointmentsByPatient(patientId));
	}

}
