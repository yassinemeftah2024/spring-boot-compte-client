package tn.enis.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import tn.enis.dto.ProductDto;
import tn.enis.service.ProductService;

@Controller
@RequestMapping("/products")
public class ProductController {

	private final ProductService productService;

	public ProductController(ProductService productService) {
		this.productService = productService;
	}

	@GetMapping
	public String findAll(Model model) {
		model.addAttribute("products", productService.findAll());
		model.addAttribute("product", new ProductDto());
		return "products";
	}

	@PostMapping("/save")
	public String save(@ModelAttribute ProductDto product) {
		productService.save(product);
		return "redirect:/products";
	}
}
