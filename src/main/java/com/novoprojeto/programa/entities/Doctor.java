package com.novoprojeto.programa.entities;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import jakarta.persistence.OneToMany;

public class Doctor implements Serializable{

	private static final long serialVersionUID = 1L;

	private Long id;
	private String name;
	private String specialty;
	
	@OneToMany(mappedBy = "doctor")
	private List<Appointment>appointments=new ArrayList<>();
	
	public Doctor() {
		
	}

	public Doctor(Long id, String name, String specialty) {
		this.id = id;
		this.name = name;
		this.specialty = specialty;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getSpecialty() {
		return specialty;
	}

	public void setSpecialty(String specialty) {
		this.specialty = specialty;
	}

	public static long getSerialversionuid() {
		return serialVersionUID;
	}
	
	

	public List<Appointment> getAppointments() {
		return appointments;
	}

	@Override
	public int hashCode() {
		return Objects.hash(id);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Doctor other = (Doctor) obj;
		return Objects.equals(id, other.id);
	}
	
	
}
 