package tn.enis.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import tn.enis.dto.ProductDto;

@Service
public class ProductService {

	private List<ProductDto> products = new ArrayList<>();

	public ProductService() {
		products.add(new ProductDto("Laptop", 5, 3500.0));
		products.add(new ProductDto("Mouse", 20, 25.0));
	}

	public void save(ProductDto product) {
		products.add(product);
	}

	public List<ProductDto> findAll() {
		return products;
	}
}
