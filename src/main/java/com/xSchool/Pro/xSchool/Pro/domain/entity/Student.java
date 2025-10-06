package com.xSchool.Pro.xSchool.Pro.domain.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.PastOrPresent;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "students")
@Data
public class Student {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@NotBlank
	private String firstName;

	@NotBlank
	private String lastName;

	private String address;

	@Email
	private String email;

	private String phone;

	@PastOrPresent
	private LocalDate enrollmentDate;

	// Many-to-Many with Subjects
	@ManyToMany
	@JoinTable(name = "student_subjects",
			joinColumns = @JoinColumn(name = "student_id"),
			inverseJoinColumns = @JoinColumn(name = "subject_id"))
	@ToString.Exclude
	@EqualsAndHashCode.Exclude
	private Set<Subject> subjects = new HashSet<>();

	// Many-to-Many with Classes
	@ManyToMany
	@JoinTable(name = "student_classes",
			joinColumns = @JoinColumn(name = "student_id"),
			inverseJoinColumns = @JoinColumn(name = "class_id"))
	@ToString.Exclude
	@EqualsAndHashCode.Exclude
	private Set<SchoolClass> classes = new HashSet<>();

	// One-to-Many Attendance
	@OneToMany(mappedBy = "student", cascade = CascadeType.ALL, orphanRemoval = true)
	@ToString.Exclude
	@EqualsAndHashCode.Exclude
	private Set<Attendance> attendanceRecords = new HashSet<>();

	// One-to-Many Fees
	@OneToMany(mappedBy = "student", cascade = CascadeType.ALL, orphanRemoval = true)
	@ToString.Exclude
	@EqualsAndHashCode.Exclude
	private Set<Fee> fees = new HashSet<>();
}


