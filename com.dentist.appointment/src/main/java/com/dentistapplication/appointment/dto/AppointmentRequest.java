package com.dentistapplication.appointment.dto;

import java.time.LocalDateTime;

import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;



public record AppointmentRequest(@NotNull Long patientId, @NotBlank String name, @Min(2) @Max(120) int age,
		@NotBlank String address, @NotBlank String contact, @FutureOrPresent LocalDateTime appointmentDate) {

}
