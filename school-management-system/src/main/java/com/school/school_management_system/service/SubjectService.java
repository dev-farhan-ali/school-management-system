package com.school.school_management_system.service;

import java.util.List;

import com.school.school_management_system.dto.SubjectDto;

public interface SubjectService {
	
	SubjectDto addSubject(SubjectDto subjectDto);
	List<SubjectDto> getAllSubject();
	SubjectDto updateSubjectById(Long id, SubjectDto subjectDto);
	void deleteSubjectById(Long id);
	

}
