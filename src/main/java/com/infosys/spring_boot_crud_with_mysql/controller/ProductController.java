package com.infosys.spring_boot_crud_with_mysql.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.data.domain.Sort.Direction;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.infosys.spring_boot_crud_with_mysql.dao.ProductDao;
import com.infosys.spring_boot_crud_with_mysql.entity.Product;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;

@Tag(name = "USER-CONTROLLER", description = "this is user-controller class where we have created multiple rest api")
@RestController
@RequestMapping(value = "/product")
public class ProductController {

	@Autowired
	ProductDao productDao;

	@Operation(summary = "GET-DATA", description = "this method will return one name")
	@ApiResponses(value = { @ApiResponse(responseCode = "200", description = "if request is success it will return ok"),
			@ApiResponse(responseCode = "404", description = "if url not-found")

	})
	@GetMapping(value = "/get")
	public String getData() {
		return "Noida QSPIDER";
	}

	@GetMapping(value = "/getAddition")
	public Integer getAdditionOfTwoNumber(@RequestParam("a") Integer a, @RequestParam("b") Integer b) {

		return a + b;
	}

	@PostMapping(value = "/saveProduct")
	public Product saveProductController(@RequestBody @Valid Product product) {

		System.out.println(product);

		return productDao.saveProductDao(product);
	}

	@GetMapping(value = "/getProductById/{id}")
	public ResponseEntity<?> getProductByIdController(@PathVariable(name = "id") Integer id) {

		System.out.println("id = " + id);

		Product product = productDao.getProductByIdDao(id);

		if (product != null) {

			return ResponseEntity.ok(product);
		} else {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body("given id is not found in tables");
		}
	}

	@PostMapping(value = "/saveMultipleProduct")
	public ResponseEntity<?> saveProductController(@RequestBody List<Product> products) {

		List<Product> products2 = productDao.saveMultipleProductDao(products);

		if (!products2.isEmpty()) {
			return ResponseEntity.ok(products2);
		} else {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Given Data not Saved in Table");
		}

	}

	@GetMapping(value = "/getAllProduct")
	public List<Product> getAllProductController() {

		return productDao.getAllProductDao();

		// return product;
	}

	@GetMapping(value = "/findByPrice/{price}")
	public List<Product> findByPriceController(@PathVariable(name = "price") double price) {
		return productDao.findByPriceDao(price);
		// return product;
	}

	@GetMapping(value = "/getProductByName/{name}")
	public List<Product> getProductByNameController(@PathVariable(value = "name") String name) {
		return productDao.getProductByNameDao(name);
	}

	@DeleteMapping(value = "/deleteById/{id}")
	public void deleteProductByController(@PathVariable(value = "id") int id) {
		productDao.deleteProductByDao(id);
	}

	@GetMapping(value = "/sortProductByPriceDesc/{attributerName}")
	public List<Product> sortProductDesc(@PathVariable(name = "attributerName") String attributerName) {

		return productDao.sortProductDesc(attributerName);
	}

	@GetMapping(value = "/getAllProductWithPageSize/{pageNumber}")
	public Page<Product> getAllProductWithPageSizeController(@PathVariable(name = "pageNumber") int pageNumber) {

		return productDao.getAllProductWithPageSizeDao(pageNumber);
	}
}
