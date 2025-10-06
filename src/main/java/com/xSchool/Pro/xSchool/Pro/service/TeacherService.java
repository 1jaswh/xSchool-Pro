package com.xSchool.Pro.xSchool.Pro.service;

import com.xSchool.Pro.xSchool.Pro.domain.entity.Teacher;
import com.xSchool.Pro.xSchool.Pro.domain.repository.TeacherRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class TeacherService {

	private static final Logger logger = LoggerFactory.getLogger(TeacherService.class);

	private final TeacherRepository teacherRepository;

	public TeacherService(TeacherRepository teacherRepository) {
		this.teacherRepository = teacherRepository;
	}

	public List<Teacher> findAll() {
		logger.info("Fetching all teachers");
		List<Teacher> teachers = teacherRepository.findAll();
		logger.info("Fetched {} teachers", teachers.size());
		return teachers;
	}

	public Optional<Teacher> findById(Long id) {
		logger.info("Fetching teacher with id: {}", id);
		Optional<Teacher> teacher = teacherRepository.findById(id);
		logger.info("Fetched teacher: {}", teacher.isPresent() ? "found" : "not found");
		return teacher;
	}

	public Teacher save(Teacher teacher) {
		return teacherRepository.save(teacher);
	}

	public void deleteById(Long id) {
		teacherRepository.deleteById(id);
	}
}


