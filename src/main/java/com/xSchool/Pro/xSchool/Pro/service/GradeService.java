package com.xSchool.Pro.xSchool.Pro.service;

import com.xSchool.Pro.xSchool.Pro.domain.entity.Grade;
import com.xSchool.Pro.xSchool.Pro.domain.repository.GradeRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class GradeService {

	private final GradeRepository gradeRepository;

	public GradeService(GradeRepository gradeRepository) {
		this.gradeRepository = gradeRepository;
	}

	public List<Grade> findAll() {
		return gradeRepository.findAll();
	}

	public Grade saveAndCalculateLetter(Grade grade) {
		grade.setLetter(calculateLetter(grade.getScore()));
		return gradeRepository.save(grade);
	}

	private String calculateLetter(Integer score) {
		if (score == null) {
			return null;
		}
		// Example formula: A: 80+, B: 70-79, C: 60-69, D: 50-59, F: <50
		if (score >= 80) return "A";
		if (score >= 70) return "B";
		if (score >= 60) return "C";
		if (score >= 50) return "D";
		return "F";
	}
}


