package com.school.school_management_system.service;

import java.util.List;

import com.school.school_management_system.dto.StudentDto;

public interface StudentService {
	
	StudentDto addStudent(StudentDto newStudentDto);
	void deleteStudentById(Long id);
//	StudentDto getStudentById(Long id);
	List<StudentDto> getAllStudents();
	StudentDto updateStudent(Long id, StudentDto studentDto);
	
	
	

}
