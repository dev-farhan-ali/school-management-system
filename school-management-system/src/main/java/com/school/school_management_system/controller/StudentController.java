package com.school.school_management_system.controller;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.school.school_management_system.dto.StudentDto;
import com.school.school_management_system.service.StudentService;
import java.util.List;

@RestController
@RequestMapping("/students")
public class StudentController {
	
	private final StudentService studentService;
	
//	TODO : Learn IOC and use spring boot specific
	 public StudentController(StudentService studentService) {
	        this.studentService = studentService;
	 }
	 
//	 TODO : Wrap responses in ResponseEntity
	@PostMapping("/addStudent")
	 public StudentDto addStudent(@RequestBody StudentDto dto) {
		return studentService.addStudent(dto); 
	 }
	
	@GetMapping("/getAllStudent")
	public List<StudentDto> getAllStudents(){
		return studentService.getAllStudents();
	
	}
	
	@DeleteMapping("/deleteStudentById/{id}")
	public void deleteById(@PathVariable Long id) {
		studentService.deleteStudentById(id);
	}
	
	@PutMapping("/updateStudentById/{id}")
	public StudentDto updateStudent(@PathVariable Long id,@RequestBody StudentDto studentDto) {
		return studentService.updateStudent(id, studentDto);
	}

}
