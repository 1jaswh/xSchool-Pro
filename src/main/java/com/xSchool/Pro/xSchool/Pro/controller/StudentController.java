package com.xSchool.Pro.xSchool.Pro.controller;

import com.xSchool.Pro.xSchool.Pro.domain.entity.Student;
import com.xSchool.Pro.xSchool.Pro.service.StudentService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/students")
public class StudentController {

	private final StudentService studentService;

	public StudentController(StudentService studentService) {
		this.studentService = studentService;
	}


	@GetMapping
	public String list(@RequestParam(value = "q", required = false) String q, Model model) {
		model.addAttribute("students", studentService.searchByName(q));
		model.addAttribute("q", q);
		return "students/list";
	}

	@GetMapping("/create")
	public String createForm(Model model) {
		model.addAttribute("student", new Student());
		return "students/form";
	}

	@PostMapping
	public String create(@Valid @ModelAttribute("student") Student student, BindingResult result) {
		if (result.hasErrors()) {
			return "students/form";
		}
		studentService.save(student);
		return "redirect:/students";
	}

	@GetMapping("/{id}/edit")
	public String editForm(@PathVariable Long id, Model model) {
		Student student = studentService.findById(id).orElseThrow();
		model.addAttribute("student", student);
		return "students/form";
	}

	@PostMapping("/{id}")
	public String update(@PathVariable Long id, @Valid @ModelAttribute("student") Student student, BindingResult result) {
		if (result.hasErrors()) {
			return "students/form";
		}
		student.setId(id);
		studentService.save(student);
		return "redirect:/students";
	}

	@PostMapping("/{id}/delete")
	public String delete(@PathVariable Long id) {
		studentService.deleteById(id);
		return "redirect:/students";
	}

	@GetMapping("/{id}")
	public String view(@PathVariable Long id, Model model) {
		Student student = studentService.findById(id).orElseThrow();
		model.addAttribute("student", student);
		return "students/view";
	}
}


