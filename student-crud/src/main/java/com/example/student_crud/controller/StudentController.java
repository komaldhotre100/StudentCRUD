package com.example.student_crud.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import com.example.student_crud.exception.ResourceNotFoundException;
import com.example.student_crud.model.Student;
import com.example.student_crud.service.StudentService;

import javax.validation.Valid;
import java.net.URI;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/students")
@Validated
public class StudentController {
	
	private final StudentService service;

    public StudentController(StudentService service) {
        this.service = service;
    }
    
    // GET /api/students
    @GetMapping
    public ResponseEntity<List<Student>> getAll() {
        List<Student> students = service.getAll();
        return ResponseEntity.ok(students);
    }
    
 // GET /api/students/{id}
    @GetMapping("/{id}")
    public ResponseEntity<Student> getById(@PathVariable Long id) {
        return service.getById(id)
                .map(ResponseEntity::ok)
                .orElseThrow(() -> new ResourceNotFoundException("Student", "id", id));
    }
    
 // POST /api/students
    @PostMapping
    public ResponseEntity<Student> create(@Valid @RequestBody Student student) {
        Student created = service.create(student);
        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(created.getId())
                .toUri();
        return ResponseEntity.created(location).body(created);
    }
    
    // PUT /api/students/{id}  - full update (replace)
    @PutMapping("/{id}")
    public ResponseEntity<Student> updateFull(@PathVariable Long id, @Valid @RequestBody Student student) {
        Student updated = service.updateFull(id, student);
        return ResponseEntity.ok(updated);
    }

    // PATCH /api/students/{id} - partial update
    @PatchMapping("/{id}")
    public ResponseEntity<Student> updatePartial(@PathVariable Long id, @RequestBody Map<String, Object> updates) {
        Student updated = service.updatePartial(id, updates);
        return ResponseEntity.ok(updated);
    }

    // DELETE /api/students/{id}
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }

}
