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

import com.school.school_management_system.dto.ClassDto;
import com.school.school_management_system.service.ClassService;

@RestController
@RequestMapping("/class")

public class ClassController {
	
	private final  ClassService classService ;
	
	
	public ClassController(ClassService classService) {
		this.classService = classService;
	}


	@PostMapping("/addClass")
	public ClassDto addClass(@RequestBody ClassDto dto) {
		return classService.addClass(dto);
		
	}
	
	@GetMapping("/getAllClass")
	public List<ClassDto> getAllClasses(){
		return classService.getAllClass();
	}
	
	@PutMapping("/updateClassById/{id}")
	public ClassDto updateClass(@PathVariable Long id, @RequestBody ClassDto dto) {
		return classService.updateClass(id, dto);
	}
	
	@DeleteMapping("/deleteClassById/{id}")
	public void deleteClass(@PathVariable Long id) {
		classService.deleteClassById(id);
	}

}
