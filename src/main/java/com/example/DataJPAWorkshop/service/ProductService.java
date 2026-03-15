package com.example.DataJPAWorkshop.service;

import java.util.List;

import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.example.DataJPAWorkshop.DTO.ProductDTO;
import com.example.DataJPAWorkshop.entity.Category;
//import com.example.DataJPAWorkshop.entity.Category;
import com.example.DataJPAWorkshop.entity.Product;
import com.example.DataJPAWorkshop.projection.ProductView;
import com.example.DataJPAWorkshop.repository.CategoryRepository;
//import com.example.DataJPAWorkshop.repository.CategoryRepository;
import com.example.DataJPAWorkshop.repository.ProductRepository;

@Service
public class ProductService {

	private final ProductRepository repo;
	private final CategoryRepository catRepo;

	public ProductService(ProductRepository repo , CategoryRepository catRepo) {
		this.repo = repo;
		this.catRepo = catRepo;
	}

	public String createProduct(Product product) {
		
		  System.out.println("Creating product: " + product.getName());
		  System.out.println("Category: " + product.getCategory().getName());
		  
		  Category category = new Category();
		  category.setName(product.getCategory().getName());
		  
		  product.setCategory(category);
		  //category.addProduct(product);
		  category.getProducts().add(product);
		  
		  catRepo.save(category); 
		  //repo.save(product); 
		  return "Category & Product is created successfully";
		 
		  //repo.save(product);
	      //  return "Product added successfully";

	}

	public List<Product> getAllProducts() {
		return repo.findAll();
	}
	// select * from products order by name asc limit page size offset page*size

	public List<Product> getProductsWithPagination(int page, int size) {
		Pageable pageable = PageRequest.of(page, size, Sort.by("name").ascending());
		return repo.findAll(pageable).getContent();
	}

	public List<ProductView> getProductsWithProjection(double price) {
		return repo.findByPriceGreaterThan(price);
	}

	public List<ProductDTO> getProductsByName(String name) {
		return repo.findByNameContaining(name);
	}

}
