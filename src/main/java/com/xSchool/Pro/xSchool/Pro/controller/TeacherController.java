package com.xSchool.Pro.xSchool.Pro.controller;

import com.xSchool.Pro.xSchool.Pro.domain.entity.Teacher;
import com.xSchool.Pro.xSchool.Pro.service.TeacherService;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/teachers")
public class TeacherController {

	private static final Logger logger = LoggerFactory.getLogger(TeacherController.class);

	private final TeacherService teacherService;

	public TeacherController(TeacherService teacherService) {
		this.teacherService = teacherService;
	}

	@GetMapping
	public String list(Model model) {
		logger.info("Handling GET /teachers");
		model.addAttribute("teachers", teacherService.findAll());
		logger.info("Returning teachers/list view");
		return "teachers/list";
	}

	@GetMapping("/create")
	public String createForm(Model model) {
		model.addAttribute("teacher", new Teacher());
		return "teachers/form";
	}

	@PostMapping
	public String create(@Valid @ModelAttribute("teacher") Teacher teacher, BindingResult result) {
		if (result.hasErrors()) {
			return "teachers/form";
		}
		teacherService.save(teacher);
		return "redirect:/teachers";
	}

	@GetMapping("/{id}/edit")
	public String editForm(@PathVariable Long id, Model model) {
		Teacher teacher = teacherService.findById(id).orElseThrow();
		model.addAttribute("teacher", teacher);
		return "teachers/form";
	}

	@PostMapping("/{id}")
	public String update(@PathVariable Long id, @Valid @ModelAttribute("teacher") Teacher teacher, BindingResult result) {
		if (result.hasErrors()) {
			return "teachers/form";
		}
		teacher.setId(id);
		teacherService.save(teacher);
		return "redirect:/teachers";
	}

	@PostMapping("/{id}/delete")
	public String delete(@PathVariable Long id) {
		teacherService.deleteById(id);
		return "redirect:/teachers";
	}

	@GetMapping("/{id}")
	public String view(@PathVariable Long id, Model model) {
		logger.info("Handling GET /teachers/{}", id);
		Teacher teacher = teacherService.findById(id).orElseThrow();
		model.addAttribute("teacher", teacher);
		logger.info("Returning teachers/view for teacher id {}", id);
		return "teachers/view";
	}
}


