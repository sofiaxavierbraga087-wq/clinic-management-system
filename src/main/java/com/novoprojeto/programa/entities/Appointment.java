package com.novoprojeto.programa.entities;

import java.time.LocalDate;

import com.novoprojeto.programa.entities.enuns.Status;

import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

public class Appointment {
	
	private Long id;
	private LocalDate date;
	private Status status;
	
	@ManyToOne
	private Patient patient;
	
	@ManyToOne
	@JoinColumn(name = "doctor_id")
	private Doctor doctor;
	

}
