package com.school.school_management_system.dto;


public class TeacherDto {
	
	private String name;
	private String contactInfo;
//	private ClassDto classDto;
//	private List<SubjectDto> subjectDto;
	
	
	
	public TeacherDto() {
	}

	public TeacherDto(String name, String contactInfo) {
		this.name = name;
		this.contactInfo = contactInfo;
		
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getContactInfo() {
		return contactInfo;
	}

	public void setContactInfo(String contactinfo) {
		this.contactInfo = contactinfo;
	}

//	public ClassDto getClassDto() {
//		return classDto;
//	}
//
//	public void setClassDto(ClassDto classDto) {
//		this.classDto = classDto;
//	}
//
//	public List<SubjectDto> getSubjectDto() {
//		return subjectDto;
//	}
//
//	public void setSubjectDto(List<SubjectDto> subjectDto) {
//		this.subjectDto = subjectDto;
//	}

	
}
