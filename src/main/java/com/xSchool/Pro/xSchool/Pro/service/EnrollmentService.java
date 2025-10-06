package com.xSchool.Pro.xSchool.Pro.service;

import com.xSchool.Pro.xSchool.Pro.domain.entity.SchoolClass;
import com.xSchool.Pro.xSchool.Pro.domain.entity.Student;
import com.xSchool.Pro.xSchool.Pro.domain.entity.Subject;
import com.xSchool.Pro.xSchool.Pro.domain.repository.SchoolClassRepository;
import com.xSchool.Pro.xSchool.Pro.domain.repository.StudentRepository;
import com.xSchool.Pro.xSchool.Pro.domain.repository.SubjectRepository;
import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.Set;

@Service
public class EnrollmentService {

	private final StudentRepository studentRepository;
	private final SchoolClassRepository schoolClassRepository;
	private final SubjectRepository subjectRepository;

	public EnrollmentService(StudentRepository studentRepository,
			SchoolClassRepository schoolClassRepository,
			SubjectRepository subjectRepository) {
		this.studentRepository = studentRepository;
		this.schoolClassRepository = schoolClassRepository;
		this.subjectRepository = subjectRepository;
	}

	public Student assignStudentToClasses(Long studentId, Set<Long> classIds) {
		Student student = studentRepository.findById(studentId).orElseThrow();
		Set<SchoolClass> classes = new HashSet<>(schoolClassRepository.findAllById(classIds));
		student.setClasses(classes);
		return studentRepository.save(student);
	}

	public Student assignStudentToSubjects(Long studentId, Set<Long> subjectIds) {
		Student student = studentRepository.findById(studentId).orElseThrow();
		Set<Subject> subjects = new HashSet<>(subjectRepository.findAllById(subjectIds));
		student.setSubjects(subjects);
		return studentRepository.save(student);
	}
}


