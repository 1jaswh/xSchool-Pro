package com.xSchool.Pro.xSchool.Pro.service;

import com.xSchool.Pro.xSchool.Pro.domain.entity.Student;
import com.xSchool.Pro.xSchool.Pro.domain.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class StudentService {

	private final StudentRepository studentRepository;

	public StudentService(StudentRepository studentRepository) {
		this.studentRepository = studentRepository;
	}

	public List<Student> findAll() {
		return studentRepository.findAll();
	}

	public List<Student> searchByName(String term) {
		if (term == null || term.isBlank()) {
			return findAll();
		}
		return studentRepository.findByFirstNameContainingIgnoreCaseOrLastNameContainingIgnoreCase(term, term);
	}

	public Optional<Student> findById(Long id) {
		return studentRepository.findById(id);
	}

	public Student save(Student student) {
		return studentRepository.save(student);
	}

	public void deleteById(Long id) {
		studentRepository.deleteById(id);
	}
}


