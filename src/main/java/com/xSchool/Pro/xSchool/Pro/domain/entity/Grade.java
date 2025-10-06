package com.xSchool.Pro.xSchool.Pro.domain.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Entity
@Table(name = "grades")
@Data
public class Grade {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@NotNull
	@ManyToOne
	@JoinColumn(name = "student_id")
	private Student student;

	@NotNull
	@ManyToOne
	@JoinColumn(name = "subject_id")
	private Subject subject;

	@Min(0)
	@Max(100)
	private Integer score;

	// Calculated letter grade cached for reporting
	private String letter;
}


