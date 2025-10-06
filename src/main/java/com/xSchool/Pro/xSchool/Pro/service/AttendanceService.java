package com.xSchool.Pro.xSchool.Pro.service;

import com.xSchool.Pro.xSchool.Pro.domain.entity.Attendance;
import com.xSchool.Pro.xSchool.Pro.domain.repository.AttendanceRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AttendanceService {

	private final AttendanceRepository attendanceRepository;

	public AttendanceService(AttendanceRepository attendanceRepository) {
		this.attendanceRepository = attendanceRepository;
	}

	public List<Attendance> findAll() {
		return attendanceRepository.findAll();
	}

	public Attendance save(Attendance attendance) {
		return attendanceRepository.save(attendance);
	}
}


