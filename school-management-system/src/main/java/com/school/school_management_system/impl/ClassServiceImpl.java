package com.school.school_management_system.impl;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.school.school_management_system.dto.ClassDto;
import com.school.school_management_system.entity.ClassEntity;
import com.school.school_management_system.repository.ClassRepository;
import com.school.school_management_system.service.ClassService;

@Service
public class ClassServiceImpl implements ClassService {
	
	private final ClassRepository classRepository;

	public ClassServiceImpl(ClassRepository classRepository) {
		this.classRepository = classRepository;
	}
	
	
	@Override
	public ClassDto addClass(ClassDto classDto) {
		ClassEntity classEntity = new ClassEntity();
		classEntity.setStandard(classDto.getStandard());
		classEntity.setSection(classDto.getSection());
       
	ClassEntity newEntity= classRepository.save(classEntity);
	
	ClassDto  newClassDto = new ClassDto();
		newClassDto.setStandard(newEntity.getStandard());
		newClassDto.setSection(newEntity.getSection());
        return newClassDto;
	}


	@Override
	public List<ClassDto> getAllClass() {
		List<ClassEntity> classEntities = classRepository.findAll();
		List<ClassDto> classes =classEntities.stream()
				.map(classEntity-> new ClassDto(classEntity.getStandard(),classEntity.getSection())).collect(Collectors.toList());
		return classes;
	}


	@Override
	public ClassDto updateClass(Long id, ClassDto classDto) {
		ClassEntity existingClass = classRepository.findById(id).orElseThrow(()->  new IllegalArgumentException("Class not found by Id "+id));
		
		existingClass.setStandard(classDto.getStandard());
		existingClass.setSection(classDto.getSection());
		
		ClassEntity updateEntity = classRepository.save(existingClass);
		
		ClassDto updatedDto = new ClassDto();
		updatedDto.setStandard(updateEntity.getStandard());
		updatedDto.setSection(updateEntity.getSection());
		return updatedDto;
	}


	@Override
	public void deleteClassById(Long id) {
		boolean existStudent = classRepository.existsById(id);
		if(existStudent!=true) {
			throw new IllegalArgumentException("class not found by Id "+id);
		}
		
		classRepository.deleteById(id);
	}
	
	

}
