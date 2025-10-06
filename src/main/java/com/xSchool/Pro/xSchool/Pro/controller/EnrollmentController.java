package com.xSchool.Pro.xSchool.Pro.controller;

import com.xSchool.Pro.xSchool.Pro.domain.entity.SchoolClass;
import com.xSchool.Pro.xSchool.Pro.domain.entity.Student;
import com.xSchool.Pro.xSchool.Pro.domain.entity.Subject;
import com.xSchool.Pro.xSchool.Pro.service.EnrollmentService;
import com.xSchool.Pro.xSchool.Pro.service.SchoolClassService;
import com.xSchool.Pro.xSchool.Pro.service.StudentService;
import com.xSchool.Pro.xSchool.Pro.service.SubjectService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.HashSet;
import java.util.Set;

@Controller
@RequestMapping("/enrollment")
public class EnrollmentController {

	private final StudentService studentService;
	private final SchoolClassService schoolClassService;
	private final SubjectService subjectService;
	private final EnrollmentService enrollmentService;

	public EnrollmentController(StudentService studentService,
			SchoolClassService schoolClassService,
			SubjectService subjectService,
			EnrollmentService enrollmentService) {
		this.studentService = studentService;
		this.schoolClassService = schoolClassService;
		this.subjectService = subjectService;
		this.enrollmentService = enrollmentService;
	}

	@GetMapping
	public String enrollment(Model model) {
		model.addAttribute("students", studentService.findAll());
		model.addAttribute("classes", schoolClassService.findAll());
		model.addAttribute("subjects", subjectService.findAll());
		return "enrollment/index";
	}

	@PostMapping("/assign-classes")
	public String assignClasses(@RequestParam Long studentId, @RequestParam(name = "classIds") Long[] classIds) {
		Set<Long> ids = new HashSet<>();
		for (Long id : classIds) ids.add(id);
		enrollmentService.assignStudentToClasses(studentId, ids);
		return "redirect:/enrollment";
	}

	@PostMapping("/assign-subjects")
	public String assignSubjects(@RequestParam Long studentId, @RequestParam(name = "subjectIds") Long[] subjectIds) {
		Set<Long> ids = new HashSet<>();
		for (Long id : subjectIds) ids.add(id);
		enrollmentService.assignStudentToSubjects(studentId, ids);
		return "redirect:/enrollment";
	}
}


