package org.sivaproject.product.service;

import java.util.List;

import org.sivaproject.product.custom.exception.ProductException;
import org.sivaproject.product.entity.Product;

public interface ProductService {

	String saveAllProducts(List<Product> listProduct);
	
	String updateAllProducts(List<Product> listProduct) throws ProductException;
	
	List<Product> getAllProducts();
	
	Product getProductById(Integer productId) throws ProductException;
	
	
	
}
