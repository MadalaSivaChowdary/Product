package org.sivaproject.product.controller;

import java.util.List;

import org.sivaproject.product.custom.exception.ProductException;
import org.sivaproject.product.entity.Product;
import org.sivaproject.product.serviceimp.ProductServiceimp;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.annotation.Secured;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/product")
public class ProductController {

	@Autowired
	ProductServiceimp productServiceimp;
	
	@PostMapping("/save")
//	@Secured("ROLE_ADMIN")
	public String  saveAllProducts(@RequestBody List<Product> products) {
		return productServiceimp.saveAllProducts(products);
	}
	@PostMapping("/saveAll")
//	@Secured("ROLE_ADMIN")
	public String  saveAll() {
		return "nulll";
	}
	
	@GetMapping("/create")
	public ResponseEntity<?>  sayHello() {
		return ResponseEntity.ok("hello");
	}
	
	@GetMapping("/getall")
	@Secured("ROLE_ADMIN")
	public List<Product>  getAllProducts() {
		return productServiceimp.getAllProducts();
	}
	
	@GetMapping("/update/product")
	@Secured("ROLE_ADMIN")
	public String  updateAllProduct(@RequestBody List<Product> products) throws ProductException  {
		return productServiceimp.updateAllProducts(products);
	}
	
	@GetMapping("/{id}")
	@Secured({ "ROLE_ADMIN", "ROLE_USER" })
	public Product  getProductById(@PathVariable Integer id) throws ProductException {
		return productServiceimp.getProductById(id);
	}
	
	
}
