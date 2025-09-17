package com.example.student_crud.repository;

import org.springframework.stereotype.Repository;

import com.example.student_crud.model.Student;

import org.springframework.data.jpa.repository.JpaRepository;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {
	boolean existsByEmail(String email);

}
