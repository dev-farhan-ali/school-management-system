package com.school.school_management_system.impl;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.school.school_management_system.dto.SubjectDto;
import com.school.school_management_system.entity.Subject;
import com.school.school_management_system.repository.SubjectRepository;
import com.school.school_management_system.service.SubjectService;

@Service
public class SubjectServiceImpl implements SubjectService{
	
	private final SubjectRepository subjectRepository;

	public SubjectServiceImpl(SubjectRepository subjectRepository) {
		this.subjectRepository = subjectRepository;
	}
	
	
	@Override
	public SubjectDto addSubject(SubjectDto subjectDto) {
		Subject subject = new Subject();
		subject.setSubjectName(subjectDto.getSubjectName());
		
		Subject newStudent = subjectRepository.save(subject);
		
		SubjectDto savedSubject = new SubjectDto();
		savedSubject.setSubjectName(newStudent.getSubjectName());
		return savedSubject;
	}
	@Override
	public List<SubjectDto> getAllSubject() {
		List<Subject> allSubject = subjectRepository.findAll();
		
		List<SubjectDto> allSubjectDto = allSubject.stream().map(subject -> new SubjectDto(subject.getSubjectName())).collect(Collectors.toList());
		return allSubjectDto;
	}
	
	@Override
	public SubjectDto updateSubjectById(Long id, SubjectDto subjectDto) {
		Subject  existSubject= subjectRepository.findById(id).orElseThrow(null);
		existSubject.setSubjectName(subjectDto.getSubjectName());
		Subject updateSubject = subjectRepository.save(existSubject);
		
		SubjectDto updatedSubject = new SubjectDto();
		updatedSubject.setSubjectName(updateSubject.getSubjectName());
		return updatedSubject;
	}
	
	@Override
	public void deleteSubjectById(Long id) {
		boolean existSubject = subjectRepository.existsById(id);
		if(existSubject!=true) {
			throw new IllegalArgumentException("Subect not found by Id "+id);
		}
		subjectRepository.deleteById(id);
	}

}
