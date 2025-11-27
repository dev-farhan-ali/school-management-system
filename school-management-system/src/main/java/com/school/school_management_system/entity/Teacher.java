package com.school.school_management_system.entity;


import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;

@Entity
public class Teacher {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long teacherId;
	private String name;
	private String contactInfo;
	
	@OneToMany(mappedBy = "classTeacher")
	private List<ClassEntity> classEntity;
	
	@OneToOne 
	private Subject subject;
	
	
	public Teacher() {
	}
	
	public Teacher(Long teacherId, String name, String contactInfo) {
		this.teacherId = teacherId;
		this.name = name;
		this.contactInfo = contactInfo;
	}

	public long getTeacherId() {
		return teacherId;
	}
	public void setTeacherId(long teacherId) {
		this.teacherId = teacherId;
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
	public void setContactInfo(String contactInfo) {
		this.contactInfo = contactInfo;
	}
	public List<ClassEntity> getClassEntity() {
		return classEntity;
	}
	public void setClassEntity(List<ClassEntity> classEntity) {
		this.classEntity = classEntity;
	}
	
	
	
	
	

}
