package com.example.student_crud.service;

import com.example.student_crud.model.Student;

import java.util.List;
import java.util.Map;
import java.util.Optional;

public interface StudentService {
	
	List<Student> getAll();
    Optional<Student> getById(Long id);
    Student create(Student student);
    Student updateFull(Long id, Student student);
    Student updatePartial(Long id, Map<String, Object> updates);
    void delete(Long id);

}
