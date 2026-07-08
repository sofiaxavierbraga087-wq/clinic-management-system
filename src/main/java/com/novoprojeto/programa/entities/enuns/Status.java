package com.novoprojeto.programa.entities.enuns;

public enum Status {
	
	SCHEDULED(0),
	CONFIRMED(1),
	COMPLETED(3),
	CANCELLED(4);
	
	
	private int code;

	private Status(int code) {
		this.code=code;
	}
	public int getCode() {
		return code;
	}
	
	public static Status valueOf(int code) {
		for(Status value:Status.values()) {
			if(value.getCode()==code) {
				return value;
			}
		}
		throw new IllegalArgumentException("Code not found");
	}

}
