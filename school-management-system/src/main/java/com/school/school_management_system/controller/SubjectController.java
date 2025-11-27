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

import com.school.school_management_system.dto.SubjectDto;
import com.school.school_management_system.service.SubjectService;

@RestController
@RequestMapping("/subject")
public class SubjectController {
	private final SubjectService subjectService;

	public SubjectController(SubjectService subjectService) {
		this.subjectService = subjectService;
	}
	
	@PostMapping("/addSubject")
	public SubjectDto addNewSubject(@RequestBody SubjectDto dto) {
		return subjectService.addSubject(dto);
	}
	
	@GetMapping("/getAllSubject")
	public List<SubjectDto> getAllSubject(){
		return subjectService.getAllSubject();
	}
	
	@PutMapping("/updateSubjectById/{id}")
	public SubjectDto updateSubject(@PathVariable Long id, @RequestBody SubjectDto dto) {
		return subjectService.updateSubjectById(id, dto);
	}
	
	@DeleteMapping("/deleteSubjectById/{id}")
	public void deleteSubject(@PathVariable Long id) {
		 subjectService.deleteSubjectById(id);
	}
	

}
