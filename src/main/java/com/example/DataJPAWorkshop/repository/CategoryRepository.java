/*
 * package com.example.DataJPAWorkshop.repository;
 * 
 * import org.springframework.data.jpa.repository.JpaRepository;
 * 
 * import com.example.DataJPAWorkshop.entity.Product;
 * 
 * public interface CategoryRepository extends JpaRepository<Product, Long> {
 * 
 * }
 */

package com.example.DataJPAWorkshop.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.DataJPAWorkshop.entity.Category;

@Repository
public interface CategoryRepository extends JpaRepository<Category, Long> {

	Category findByName(String name);

}
