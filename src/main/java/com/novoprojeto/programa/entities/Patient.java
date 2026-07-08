package com.novoprojeto.programa.entities;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.Objects;

public class Patient implements Serializable {
	private static final long serialVersionUID = 1L;
	
	private Long id;
	private String Name;
	private String email;
	private String phone;
	private LocalDate birthDate;
	
	public Patient() {
		
	}

	public Patient(Long id, String name, String email, String phone, LocalDate birthDate) {
		this.id = id;
		Name = name;
		this.email = email;
		this.phone = phone;
		this.birthDate = birthDate;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getName() {
		return Name;
	}

	public void setName(String name) {
		Name = name;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getPhone() {
		return phone;
	}

	public void setPhone(String phone) {
		this.phone = phone;
	}

	public LocalDate getBirthDate() {
		return birthDate;
	}

	public void setBirthDate(LocalDate birthDate) {
		this.birthDate = birthDate;
	}

	public static long getSerialversionuid() {
		return serialVersionUID;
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
		Patient other = (Patient) obj;
		return Objects.equals(id, other.id);
	}
	
	

}
