package com.xSchool.Pro.xSchool.Pro.service;

import com.xSchool.Pro.xSchool.Pro.domain.entity.Fee;
import com.xSchool.Pro.xSchool.Pro.domain.repository.FeeRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FeeService {

	private final FeeRepository feeRepository;

	public FeeService(FeeRepository feeRepository) {
		this.feeRepository = feeRepository;
	}

	public List<Fee> findAll() {
		return feeRepository.findAll();
	}

	public Fee save(Fee fee) {
		return feeRepository.save(fee);
	}
}


