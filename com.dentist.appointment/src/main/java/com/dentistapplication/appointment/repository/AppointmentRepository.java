package com.dentistapplication.appointment.repository;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.dentistapplication.appointment.Entity.Appointment;

@Repository
public interface AppointmentRepository extends JpaRepository<Appointment, Long> {

	List<Appointment> findByPatientId(Long patientId);

	List<Appointment> findByAppointmentDateBetween(LocalDateTime startDate, LocalDateTime endDate);

	boolean existsByPatientId(Long patientId);

}
