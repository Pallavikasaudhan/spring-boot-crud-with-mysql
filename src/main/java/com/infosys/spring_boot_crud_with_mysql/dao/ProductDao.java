package com.infosys.spring_boot_crud_with_mysql.dao;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.data.domain.Sort.Direction;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.infosys.spring_boot_crud_with_mysql.entity.Product;
import com.infosys.spring_boot_crud_with_mysql.exception.ProductPriceNotFoundException;
import com.infosys.spring_boot_crud_with_mysql.repository.ProductRepository;

@Repository
public class ProductDao {

	@Autowired
	private ProductRepository productRepository;

	public Product saveProductDao(Product product) {

		return productRepository.saveAndFlush(product);

		// return product;
	}

	public Product getProductByIdDao(Integer id) {

//		Optional<Product> optional = productRepository.findById(id);
//
//		if (optional.isPresent()) {
//			return optional.get();
//		}
//
//		return null;
		
		return productRepository.findById(id).orElseThrow(()->new RuntimeException("product id not found") );
	}

	public List<Product> saveMultipleProductDao(List<Product> products) {

		return productRepository.saveAllAndFlush(products);

		// return product;
	}

	public List<Product> getAllProductDao() {

		return productRepository.findAll();

		// return product;
	}

	public List<Product> findByPriceDao(double price) {

//		List<Product> products = productRepository.findByPrice(price);
//
//		if (products.isEmpty()) {
//
//			throw new ProductPriceNotFoundException("given product price not available");
//
//		}

//		return products;
		
		
		return Optional.ofNullable(productRepository.findByPrice(price))
		.filter(p->!p.isEmpty())
		.orElseThrow(()->new ProductPriceNotFoundException("product price not available"));
		
	}

	public List<Product> getProductByNameDao(String name) {
		return productRepository.getProductByName(name);
	}

	public void deleteProductByDao(int id) {
		productRepository.deleteProductById(id);
	}

	public List<Product> sortProductDesc(String attributerName) {

		return productRepository.findAll(Sort.by(Direction.DESC, attributerName));
	}
	
	public Page<Product> getAllProductWithPageSizeDao(int pageNumber){
		
		PageRequest pageRequest=PageRequest.of(pageNumber, 3);
		
		
		return productRepository.findAll(pageRequest);
		
	}
}
