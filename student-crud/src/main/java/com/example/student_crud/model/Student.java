package com.example.student_crud.model;
import lombok.*;
import javax.persistence.*;
import javax.validation.constraints.*;

@Data
@Entity
@Table(name = "students")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder

public class Student {
	
	
	
	  @Id
	  
	  @GeneratedValue(strategy = GenerationType.IDENTITY) private Long id;
	  
	  @NotBlank(message = "Name is required")
	  
	  @Column(nullable = false) private String name;
	  
	  @NotBlank(message = "Email is required")
	  
	  @Email(message = "Email should be valid")
	  
	  @Column(nullable = false, unique = true) private String email;
	  
	  @Min(value = 0, message = "Age must be >= 0") private int age;
	 

}
