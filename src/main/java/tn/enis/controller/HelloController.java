package tn.enis.controller;

import java.time.LocalDate;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;

@Controller
@RequestMapping("/hello") // localhost:8080/hello --> accès au controlleur
public class HelloController {

	@GetMapping("/v1") // localhost:8080/hello/v1 --> accès à cette méthode
	public String goToHello(Model model) {
		model.addAttribute("user", "Salma");
		model.addAttribute("date", LocalDate.now());
		return "hello"; // va à la page hello.html dans templates
	}

	@GetMapping("/v2") // localhost:8080/hello/v1 --> accès à cette méthode
	public ModelAndView goToHello2() {
		ModelAndView modelAndView = new ModelAndView();
		modelAndView.addObject("user", "Salma");
		modelAndView.addObject("date", LocalDate.now());
		modelAndView.setViewName("hello");// va à la page hello.html dans templates
		return modelAndView;
	}
}
