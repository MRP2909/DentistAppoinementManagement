package com.dentistapplication.appointment.Entity;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Date;

import org.hibernate.annotations.Generated;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Table(name="AppointmentList")
public class Appointment {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id; // primary key 
	
	@NotNull(message= "patient id cannot be null. enter your id here.")
	private Long patientId; // foreign key
	
	@NotNull (message="name cannot be null. please enter your full name.")
	private String name;
	
	@Min(2)
	@Max(120) 
	private int age;
	
	@FutureOrPresent (message="Enter Either today or Future date.")
	private LocalDateTime appointmentDate ;
	
	@NotBlank
	private String address;
	
	@NotBlank (message="please enter your contact. it will easy to reach out")
	private String contact ;
	

}
