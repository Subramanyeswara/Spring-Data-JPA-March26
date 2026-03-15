package com.example.DataJPAWorkshop.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.DataJPAWorkshop.DTO.ProductDTO;
import com.example.DataJPAWorkshop.entity.Product;
import com.example.DataJPAWorkshop.projection.ProductView;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {

	//select name,price from product where price > price
	List<ProductView> findByPriceGreaterThan(double price);
	List<ProductDTO> findByNameContaining(String name);
	
	//select name , price from product where name like '%name%'

}
