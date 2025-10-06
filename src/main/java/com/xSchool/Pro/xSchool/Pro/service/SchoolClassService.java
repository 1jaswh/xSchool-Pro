package com.xSchool.Pro.xSchool.Pro.service;

import com.xSchool.Pro.xSchool.Pro.domain.entity.SchoolClass;
import com.xSchool.Pro.xSchool.Pro.domain.repository.SchoolClassRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class SchoolClassService {

	private final SchoolClassRepository schoolClassRepository;

	public SchoolClassService(SchoolClassRepository schoolClassRepository) {
		this.schoolClassRepository = schoolClassRepository;
	}

	public List<SchoolClass> findAll() { return schoolClassRepository.findAll(); }

	public Optional<SchoolClass> findById(Long id) { return schoolClassRepository.findById(id); }

	public SchoolClass save(SchoolClass schoolClass) { return schoolClassRepository.save(schoolClass); }

	public void deleteById(Long id) { schoolClassRepository.deleteById(id); }
}


