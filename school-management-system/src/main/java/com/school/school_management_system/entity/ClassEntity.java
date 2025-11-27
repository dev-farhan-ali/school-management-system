package com.school.school_management_system.entity;

import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;

@Entity
public class ClassEntity {
	
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private Long classId;
	
	private String standard;
	private String section;
	
	
	@ManyToOne
	@JoinColumn(name = "teacher_Id")
	private Teacher classTeacher;
	
	@OneToMany(mappedBy = "classEntity")
	private List<Student> student;
	
	

	public ClassEntity() {
	}

	public ClassEntity(Long classId, String standard, String section) {
		this.classId = classId;
		this.standard = standard;
		this.section = section;
	}
 


	public Long getClassId() {
		return classId;
	}



	public void setClassId(Long classId) {
		this.classId = classId;
	}



	public String getStandard() {
		return standard;
	}



	public void setStandard(String standard) {
		this.standard = standard;
	}



	public String getSection() {
		return section;
	}



	public void setSection(String section) {
		this.section = section;
	}



	public Teacher getTeacher() {
		return classTeacher;
	}


	public void setTeacher(Teacher classTeacher) {
		this.classTeacher = classTeacher;
	}



	public List<Student> getStudent() {
		return student;
	}



	public void setStudent(List<Student> student) {
		this.student = student;
	}
	

}
