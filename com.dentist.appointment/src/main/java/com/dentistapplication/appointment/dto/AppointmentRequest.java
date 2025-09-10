package com.dentistapplication.appointment.dto;

import java.time.LocalDateTime;

import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record AppointmentRequest(@NotNull(message = "patient id cannot be null. enter your id here.") Long patientId,
		@NotBlank(message = "name cannot be null. please enter your full name.") String name, @Min(2) @Max(120) int age,
		@NotBlank String address,
		@NotBlank(message = "please enter your contact. it will easy to reach out") String contact,
		@FutureOrPresent(message = "Enter Either today or Future date.") LocalDateTime appointmentDate) {

}
