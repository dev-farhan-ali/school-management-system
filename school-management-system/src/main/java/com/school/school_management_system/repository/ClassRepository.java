package com.school.school_management_system.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.school.school_management_system.entity.ClassEntity;

public interface ClassRepository extends JpaRepository<ClassEntity, Long>{

}
