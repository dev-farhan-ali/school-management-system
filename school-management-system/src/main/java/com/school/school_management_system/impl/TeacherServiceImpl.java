package com.school.school_management_system.impl;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.school.school_management_system.dto.TeacherDto;
import com.school.school_management_system.entity.Teacher;
import com.school.school_management_system.repository.TeacherRepository;
import com.school.school_management_system.service.TeacherService;

@Service
public class TeacherServiceImpl implements TeacherService {
	
	private final TeacherRepository teacherRepository;
	
	
	
	public TeacherServiceImpl(TeacherRepository teacherRepository) {
		this.teacherRepository = teacherRepository;
	}



	@Override
	public TeacherDto addTeacher(TeacherDto dto) {
		Teacher teacher = new Teacher();
		teacher.setName(dto.getName());
		teacher.setContactInfo(dto.getContactInfo());
		
		Teacher saveTeacher = teacherRepository.save(teacher);
		
		TeacherDto savedTeacher = new TeacherDto();
		savedTeacher.setName(saveTeacher.getName());
		savedTeacher.setContactInfo(saveTeacher.getContactInfo());
		return savedTeacher;
	}
	
	@Override
	public List<TeacherDto> getAllTeacher() {
		List<Teacher > teachers  = teacherRepository.findAll();
		
		List<TeacherDto> allTeacher = teachers.stream()
				.map(teacher -> new TeacherDto(teacher.getName(),teacher.getContactInfo())).collect(Collectors.toList());
		
		return allTeacher;
	}



	@Override
	public TeacherDto upadateTeacher(Long id, TeacherDto teacherDto) {
		Teacher  existTeacher= teacherRepository.findById(id).orElseThrow(()-> new IllegalArgumentException("Teacher not found by Id "+id));
		
		existTeacher.setName(teacherDto.getName());
		existTeacher.setContactInfo(teacherDto.getContactInfo());
		Teacher updateTeacher = teacherRepository.save(existTeacher);
		
		TeacherDto updatedTeacher = new TeacherDto();
		updatedTeacher.setName(updateTeacher.getName());
		updatedTeacher.setContactInfo(updateTeacher.getContactInfo());
		return updatedTeacher;
		
	}
	@Override
	public void deleteTeacher(Long id) {
		if(!teacherRepository.existsById(id)) {
			System.out.print("teacher not found by Id "+id);
		}
		teacherRepository.deleteById(id);
		
	}
	
	

}
