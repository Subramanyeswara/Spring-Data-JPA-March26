package com.example.DataJPAWorkshop.controller;

import com.example.DataJPAWorkshop.DTO.ProductDTO;
import com.example.DataJPAWorkshop.entity.Product;
import com.example.DataJPAWorkshop.projection.ProductView;
import com.example.DataJPAWorkshop.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class ProductController {

	@Autowired
	private ProductService productService;

	@GetMapping("/products")
	public List<Product> getAllProducts() {
		return productService.getAllProducts();
	}

	@PostMapping("/products")
	public String createProduct(@RequestBody Product product) {
		return productService.createProduct(product);
	}
	
	//select * from 
	@GetMapping("/products/page/{page}/size/{size}")
	public List<Product> getByPagination(@PathVariable int page, @PathVariable int size) {
		return productService.getProductsWithPagination(page, size);
	}
	
	@GetMapping("/products/price/{price}")
	public List<ProductView> getByProjection(@PathVariable double price) {
		return productService.getProductsWithProjection(price);
	}

	@GetMapping("/products/name/{name}")
	public List<ProductDTO> getByProjection(@PathVariable String name) {
		return productService.getProductsByName(name);
	}

}
