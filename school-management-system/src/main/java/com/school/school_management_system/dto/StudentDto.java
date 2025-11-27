package com.school.school_management_system.dto;

public class StudentDto {
	
	private String name;
	private String rollno;
	
//	private ClassDto classDto;
	

	public StudentDto() {
	}

	public StudentDto(String name, String rollno) {
		this.name = name;
		this.rollno = rollno;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getRollno() {
		return rollno;
	}

	public void setRollno(String rollno) {
		this.rollno = rollno;
	}

//	public ClassDto getClassDto() {
//		return classDto;
//	}
//
//	public void setClassDto(ClassDto classDto) {
//		this.classDto = classDto;
//	}
	
	
	
	
	
	
	
	

}
