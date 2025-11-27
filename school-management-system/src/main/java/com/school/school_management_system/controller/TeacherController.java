package com.school.school_management_system.controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.school.school_management_system.dto.TeacherDto;
import com.school.school_management_system.service.TeacherService;

@RestController
@RequestMapping("/teacher")
public class TeacherController {
	
	private final TeacherService teacherService;

	public TeacherController(TeacherService teacherService) {
		this.teacherService = teacherService;
	}
	
	@PostMapping("/addTeacher")
	public TeacherDto addTeacher(@RequestBody TeacherDto dto) {
		return teacherService.addTeacher(dto);
	}
	
	@DeleteMapping("/deleteTeacher/{id}")
	public void deleteTeacherById(@PathVariable Long id) {
		
		teacherService.deleteTeacher(id);
	}
	
	@GetMapping("/getAllTeacher")
	public List<TeacherDto> getAllTeacher() {
		return teacherService.getAllTeacher();
	}
	
	@PutMapping("/updateTeacher/{id}")
	public TeacherDto updateTeacher(@PathVariable Long id, @RequestBody TeacherDto dto) {
		return teacherService.upadateTeacher(id, dto);
		
	}

}
