package com.xSchool.Pro.xSchool.Pro.domain.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "fees")
@Data
public class Fee {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@NotNull
	private BigDecimal amount;

	@NotNull
	private LocalDate dueDate;

	private boolean paid;

	@ManyToOne
	@JoinColumn(name = "student_id")
	private Student student;
}


