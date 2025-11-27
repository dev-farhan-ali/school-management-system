package com.school.school_management_system.service;

import java.util.List;

import com.school.school_management_system.dto.TeacherDto;

public interface TeacherService {
	
	TeacherDto addTeacher(TeacherDto tDto);
	TeacherDto upadateTeacher(Long id,TeacherDto teacherDto);
	void deleteTeacher(Long id);
	List<TeacherDto> getAllTeacher();
//	TeacherDto getTeacherById(long id);
	
	

}
