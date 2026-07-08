package com.novoprojeto.programa.entities.enuns;

public enum Specialty {
	
	Cardiology(0),
	Dermatology(1),
	Pediatrics(2),
	Orthopedics(3);
	
	private int code;
	
	private Specialty(int code) {
		this.code=code;
	}

	public int getCode() {
		return code;
	}

	public Specialty valueOf(int code) {
		for(Specialty specialty:Specialty.values()) {
			if(specialty.getCode()==code) {
				return specialty;
			}
		}
		throw new IllegalArgumentException("Argument invalid");
	}
}
