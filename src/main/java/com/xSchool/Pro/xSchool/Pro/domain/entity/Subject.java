package com.xSchool.Pro.xSchool.Pro.domain.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "subjects")
@Data
public class Subject {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@NotBlank
	@Column(unique = true)
	private String code;

	@NotBlank
	private String description;

	@ManyToMany(mappedBy = "subjects")
	private Set<Student> students = new HashSet<>();

	@ManyToMany(mappedBy = "subjects")
	private Set<SchoolClass> classes = new HashSet<>();
}


