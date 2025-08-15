package com.infosys.spring_boot_crud_with_mysql.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.transaction.annotation.Transactional;

import com.infosys.spring_boot_crud_with_mysql.entity.Product;

public interface ProductRepository  extends JpaRepository<Product, Integer>{

	
	List<Product> findByPrice(double price);
	
	@Query(value = "Select p From Product p where p.name=?1")
	List<Product> getProductByName(String name);
	
	
	@Query(value = "DELETE From Product p where p.id=?1")
	@Transactional
	@Modifying
	void deleteProductById(int id);
}
 