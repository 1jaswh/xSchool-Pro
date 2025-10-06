package com.xSchool.Pro.xSchool.Pro.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class ManagementPlaceholderController {

	@GetMapping("/fees")
	public String fees() { return "fees/index"; }

	@GetMapping("/attendance")
	public String attendance() { return "attendance/index"; }

	@GetMapping("/timetable")
	public String timetable() { return "timetable/index"; }

	@GetMapping("/grades")
	public String grades() { return "grades/index"; }
}


