package com.dentistapplication.appointment.mapper;

import org.springframework.stereotype.Component;

//import org.springframework.stereotype.Component;

import com.dentistapplication.appointment.Entity.Appointment;
import com.dentistapplication.appointment.dto.AppointmentRequest;
import com.dentistapplication.appointment.dto.AppointmentResponse;

@Component
public class AppointmentMapper {

	public static Appointment toEntity(AppointmentRequest request) {
		return Appointment.builder().patientId(request.patientId()).name(request.name()).age(request.age())
				.address(request.address()).contact(request.contact()).appointmentDate(request.appointmentDate())
				.build();
	}

	public static AppointmentResponse toResponse(Appointment entity) {
		return new AppointmentResponse(entity.getId(), entity.getPatientId(), entity.getName(), entity.getAge(),
				entity.getAddress(), entity.getContact(), entity.getAppointmentDate());

	}
}
