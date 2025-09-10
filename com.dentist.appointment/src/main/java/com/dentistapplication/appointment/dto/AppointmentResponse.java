package com.dentistapplication.appointment.dto;

import java.time.LocalDateTime;

public record AppointmentResponse(Long id, Long patientId, String name, int age, String address, String contact,
		LocalDateTime appointmentDate) {

}
