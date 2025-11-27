package com.school.school_management_system.service;

import java.util.List;

import com.school.school_management_system.dto.ClassDto;

public interface ClassService {
	
	ClassDto addClass(ClassDto classDto);
	List<ClassDto> getAllClass();
	ClassDto updateClass(Long id, ClassDto classDto);
	void deleteClassById(Long id);
	

}
