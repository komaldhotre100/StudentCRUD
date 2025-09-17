package com.example.student_crud.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.student_crud.exception.ResourceNotFoundException;
import com.example.student_crud.model.Student;
import com.example.student_crud.repository.StudentRepository;

import java.util.List;
import java.util.Map;
import java.util.Optional;

@Service
@Transactional
public class StudentServiceImpl implements StudentService {
	
	private final StudentRepository repo;

    public StudentServiceImpl(StudentRepository repo) {
        this.repo = repo;
    }

    @Override
    public List<Student> getAll() {
        return repo.findAll();
    }

    @Override
    public Optional<Student> getById(Long id) {
        return repo.findById(id);
    }
    
    @Override
    public Student create(Student student) {
        // business-level check: unique email
        if (student.getEmail() != null && repo.existsByEmail(student.getEmail())) {
            throw new IllegalArgumentException("Email already exists.");
        }
        return repo.save(student);
    }

    @Override
    public Student updateFull(Long id, Student student) {
        Student found = repo.findById(id).orElseThrow(() -> new ResourceNotFoundException("Student", "id", id));
        // replace fields
        found.setName(student.getName());
        found.setEmail(student.getEmail());
        found.setAge(student.getAge());
        return repo.save(found);
    }
    
    @Override
    public Student updatePartial(Long id, Map<String, Object> updates) {
        Student found = repo.findById(id).orElseThrow(() -> new ResourceNotFoundException("Student", "id", id));

        // apply changes if present
        if (updates.containsKey("name")) {
            Object name = updates.get("name");
            if (name != null) found.setName(name.toString());
            else found.setName(null);
        }
        if (updates.containsKey("email")) {
            Object email = updates.get("email");
            if (email != null) found.setEmail(email.toString());
            else found.setEmail(null);
        }
        if (updates.containsKey("age")) {
            Object age = updates.get("age");
            if (age != null) {
                int a;
                if (age instanceof Number) a = ((Number) age).intValue();
                else a = Integer.parseInt(age.toString());
                found.setAge(a);
            }
        }

        return repo.save(found);
    }

    @Override
    public void delete(Long id) {
        Student found = repo.findById(id).orElseThrow(() -> new ResourceNotFoundException("Student", "id", id));
        repo.delete(found);
    }

}
