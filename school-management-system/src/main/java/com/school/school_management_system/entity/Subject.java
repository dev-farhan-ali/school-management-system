package com.school.school_management_system.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;

@Entity
public class Subject {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long subjectId;
	
	private String subjectName;
	
	
	@ManyToOne
	@JoinColumn(name = "class_Id")
	private ClassEntity assignedClass;
	
	@OneToOne
	@JoinColumn(name = "Teacher_Id")
	private Teacher assignedTeacher;
	
	

	public Subject() {
	}

	public Subject(Long subjectId, String subjectName) {
		this.subjectId = subjectId;
		this.subjectName = subjectName;
	}

	public long getSubjectId() {
		return subjectId;
	}

	public void setSubjectId(long subjectId) {
		this.subjectId = subjectId;
	}

	public String getSubjectName() {
		return subjectName;
	}

	public void setSubjectName(String subjectName) {
		this.subjectName = subjectName;
	}

	public ClassEntity getAssignedClass() {
		return assignedClass;
	}

	public void setAssignedClass(ClassEntity assignedClass) {
		this.assignedClass = assignedClass;
	}

	public Teacher getAssignedTeacher() {
		return assignedTeacher;
	}

	public void setAssignedTeacher(Teacher assignedTeacher) {
		this.assignedTeacher = assignedTeacher;
	}
	
	
	
}


