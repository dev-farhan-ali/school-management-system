package com.school.school_management_system.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.school.school_management_system.entity.Subject;

public interface SubjectRepository extends JpaRepository<Subject, Long> {

}
