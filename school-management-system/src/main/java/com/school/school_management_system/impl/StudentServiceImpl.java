package com.school.school_management_system.impl;
import com.school.school_management_system.dto.StudentDto;
import com.school.school_management_system.repository.StudentRepository;
import com.school.school_management_system.service.StudentService;
import com.school.school_management_system.entity.Student;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.stream.Collectors;



@Service
public   class StudentServiceImpl implements StudentService {
	

	private final StudentRepository studentRepository;
	
//	TODO : Learn IOC and use framework way
	public StudentServiceImpl(StudentRepository studentRepository) {
			this.studentRepository = studentRepository;
	}
	
//	TODO : Always fix code formatting
	public StudentDto addStudent(StudentDto newStudentDto) {
		
		if(newStudentDto.getName().equals("Danish")) {
			 throw new ResponseStatusException(
				        HttpStatus.UNPROCESSABLE_ENTITY,
				        "Name 'Danish' cannot be processed"
				    );
		}
		
		 Student student = new Student();
	        student.setName(newStudentDto.getName());
	        student.setRollno(newStudentDto.getRollno());
	       
		Student saveStudent = studentRepository.save(student);
		
//		TODO: Use object mapper instead, and also checkout copy constructors
		 StudentDto savedDto = new StudentDto();
	        savedDto.setName(saveStudent.getName());
	        savedDto.setRollno(saveStudent.getRollno());
	        return savedDto;
	}
	
	public List<StudentDto> getAllStudents(){
		List<Student> students = studentRepository.findAll();
		return students.stream()
				.map(student -> new StudentDto(student.getName(),student.getRollno())).collect(Collectors.toList());
	
	}
	@Override
	public void deleteStudentById(Long id) {
		if(!studentRepository.existsById(id)) {
			throw new IllegalArgumentException("student not exist by Id "+id);
		
	}
		studentRepository.deleteById(id);
	}

	@Override
	public StudentDto updateStudent(Long id, StudentDto studentDto) {
		Student existingStudent = studentRepository.findById(id).orElseThrow(()->  new IllegalArgumentException("student not found"));
		
		existingStudent.setName(studentDto.getName());
		existingStudent.setRollno(studentDto.getRollno());
		
		Student updateStudent = studentRepository.save(existingStudent);
		
		StudentDto updatedStudentDto = new StudentDto();
		
		updatedStudentDto.setName(updateStudent.getName());
		updatedStudentDto.setRollno(updateStudent.getRollno());
			
			return updatedStudentDto;
		
	}
	
	
	
}
			
			

    
