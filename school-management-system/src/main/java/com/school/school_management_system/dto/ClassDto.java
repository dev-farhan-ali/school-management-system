package com.school.school_management_system.dto;

public class ClassDto {
	
	private String standard;
	private String section;
//	private TeacherDto teacherDto;
//	private StudentDto studentDto;
	

	public ClassDto() {
	}

	public ClassDto(String standard, String section) {
		this.standard = standard;
		this.section = section;
	}




	public String getSection() {
		return section;
	}


	public void setSection(String section) {
		this.section = section;
	}


	public String getStandard() {
		return standard;
	}


	public void setStandard(String standard) {
		this.standard = standard;
	}


//	public TeacherDto getTeacherDto() {
//		return teacherDto;
//	}
//
//
//	public void setTeacherDto(TeacherDto teacherDto) {
//		this.teacherDto = teacherDto;
//	}
//
//
//	public StudentDto getStudentDto() {
//		return studentDto;
//	}
//
//
//	public void setStudentDto(StudentDto studentDto) {
//		this.studentDto = studentDto;
//	}
	
	
	

}

