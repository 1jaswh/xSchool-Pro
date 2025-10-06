package com.xSchool.Pro.xSchool.Pro.controller;

import com.xSchool.Pro.xSchool.Pro.domain.entity.Subject;
import com.xSchool.Pro.xSchool.Pro.service.SubjectService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/subjects")
public class SubjectController {

	private final SubjectService subjectService;

	public SubjectController(SubjectService subjectService) { this.subjectService = subjectService; }

	@GetMapping
	public String list(Model model) {
		model.addAttribute("subjects", subjectService.findAll());
		return "subjects/list";
	}

	@GetMapping("/create")
	public String createForm(Model model) {
		model.addAttribute("subject", new Subject());
		return "subjects/form";
	}

	@PostMapping
	public String create(@Valid @ModelAttribute("subject") Subject subject, BindingResult result) {
		if (result.hasErrors()) return "subjects/form";
		subjectService.save(subject);
		return "redirect:/subjects";
	}

	@GetMapping("/{id}/edit")
	public String editForm(@PathVariable Long id, Model model) {
		Subject subject = subjectService.findById(id).orElseThrow();
		model.addAttribute("subject", subject);
		return "subjects/form";
	}

	@PostMapping("/{id}")
	public String update(@PathVariable Long id, @Valid @ModelAttribute("subject") Subject subject, BindingResult result) {
		if (result.hasErrors()) return "subjects/form";
		subject.setId(id);
		subjectService.save(subject);
		return "redirect:/subjects";
	}

	@PostMapping("/{id}/delete")
	public String delete(@PathVariable Long id) {
		subjectService.deleteById(id);
		return "redirect:/subjects";
	}
}


