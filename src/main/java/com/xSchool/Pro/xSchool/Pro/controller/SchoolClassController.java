package com.xSchool.Pro.xSchool.Pro.controller;

import com.xSchool.Pro.xSchool.Pro.domain.entity.SchoolClass;
import com.xSchool.Pro.xSchool.Pro.service.SchoolClassService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/classes")
public class SchoolClassController {

	private final SchoolClassService schoolClassService;

	public SchoolClassController(SchoolClassService schoolClassService) { this.schoolClassService = schoolClassService; }

	@GetMapping
	public String list(Model model) {
		model.addAttribute("classes", schoolClassService.findAll());
		return "classes/list";
	}

	@GetMapping("/create")
	public String createForm(Model model) {
		model.addAttribute("schoolClass", new SchoolClass());
		return "classes/form";
	}

	@PostMapping
	public String create(@Valid @ModelAttribute("schoolClass") SchoolClass schoolClass, BindingResult result) {
		if (result.hasErrors()) return "classes/form";
		schoolClassService.save(schoolClass);
		return "redirect:/classes";
	}

	@GetMapping("/{id}/edit")
	public String editForm(@PathVariable Long id, Model model) {
		SchoolClass schoolClass = schoolClassService.findById(id).orElseThrow();
		model.addAttribute("schoolClass", schoolClass);
		return "classes/form";
	}

	@GetMapping("/{id}/roster")
	public String roster(@PathVariable Long id, Model model) {
		SchoolClass schoolClass = schoolClassService.findById(id).orElseThrow();
		model.addAttribute("schoolClass", schoolClass);
		model.addAttribute("students", schoolClass.getStudents());
		return "classes/roster";
	}

	@PostMapping("/{id}")
	public String update(@PathVariable Long id, @Valid @ModelAttribute("schoolClass") SchoolClass schoolClass, BindingResult result) {
		if (result.hasErrors()) return "classes/form";
		schoolClass.setId(id);
		schoolClassService.save(schoolClass);
		return "redirect:/classes";
	}

	@PostMapping("/{id}/delete")
	public String delete(@PathVariable Long id) {
		schoolClassService.deleteById(id);
		return "redirect:/classes";
	}
}


