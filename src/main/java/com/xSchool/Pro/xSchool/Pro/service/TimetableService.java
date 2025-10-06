package com.xSchool.Pro.xSchool.Pro.service;

import com.xSchool.Pro.xSchool.Pro.domain.entity.Timetable;
import com.xSchool.Pro.xSchool.Pro.domain.repository.TimetableRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TimetableService {

	private final TimetableRepository timetableRepository;

	public TimetableService(TimetableRepository timetableRepository) {
		this.timetableRepository = timetableRepository;
	}

	public List<Timetable> findAll() {
		return timetableRepository.findAll();
	}

	public Timetable save(Timetable timetable) {
		return timetableRepository.save(timetable);
	}
}


