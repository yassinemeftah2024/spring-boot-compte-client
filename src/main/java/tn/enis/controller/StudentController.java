package tn.enis.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import tn.enis.dto.StudentDto;
import tn.enis.service.StudentService;

@Controller
@RequestMapping("/students")
public class StudentController {

	private final StudentService studentService;

	public StudentController(StudentService studentService) {
		this.studentService = studentService;
	}

	@GetMapping("/all")
	public String findAll() {
		return "students";
	}

	@PostMapping("/save")
	public String saveStudent(@ModelAttribute StudentDto student) {
		studentService.save(student);
		return "students";
	}
}
