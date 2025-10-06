package com.xSchool.Pro.xSchool.Pro.service;

import com.xSchool.Pro.xSchool.Pro.domain.entity.Subject;
import com.xSchool.Pro.xSchool.Pro.domain.repository.SubjectRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class SubjectService {

	private final SubjectRepository subjectRepository;

	public SubjectService(SubjectRepository subjectRepository) {
		this.subjectRepository = subjectRepository;
	}

	public List<Subject> findAll() { return subjectRepository.findAll(); }

	public Optional<Subject> findById(Long id) { return subjectRepository.findById(id); }

	public Subject save(Subject subject) { return subjectRepository.save(subject); }

	public void deleteById(Long id) { subjectRepository.deleteById(id); }
}


