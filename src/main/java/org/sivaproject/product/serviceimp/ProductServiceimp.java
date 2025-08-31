package org.sivaproject.product.serviceimp;

import java.util.List;
import java.util.Optional;

import org.modelmapper.ModelMapper;
import org.sivaproject.product.custom.exception.ProductException;
import org.sivaproject.product.entity.Product;
import org.sivaproject.product.repo.ProductJpaRepo;
import org.sivaproject.product.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import jakarta.transaction.Transactional;

@Service
public class ProductServiceimp implements ProductService {

	@Autowired
	ProductJpaRepo productJpaRepo;
	
	@Override
	@Transactional
	public String saveAllProducts(List<Product> listProduct) {
		
		if(!listProduct.isEmpty()) {
			productJpaRepo.saveAll(listProduct);
			return "Succesfully Created Records";
		}
		else
		return "Something Went Wrong";
		
	}

	

	@Override
	public List<Product> getAllProducts() {
		return productJpaRepo.findAll();
	}
	
	
	@Autowired
	private ModelMapper modelMapper;

	@Override
	@Transactional
	public String updateAllProducts(List<Product> listProduct) throws ProductException{
	    if (listProduct == null || listProduct.isEmpty()) {
	        return "Product list is empty.";
	    }

		listProduct.forEach(updatedProduct -> {
			Product existingOpt = null;
			try {
				existingOpt = productJpaRepo.findById(updatedProduct.getId()).orElseThrow(() -> new ProductException("PRODUCT NOT WITH THIS ID " +updatedProduct.getId() +"", HttpStatus.NOT_FOUND.toString()));
			} catch (ProductException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}

				Product existingProduct = existingOpt;

				// Copy all fields from updatedProduct to existingProduct
				modelMapper.map(updatedProduct, existingProduct);

				// Save the updated entity
				productJpaRepo.save(existingProduct);
			
		});

	    return "Products updated using ModelMapper.";
	}
	@Override
	public Product getProductById(Integer productId) throws ProductException {
		return productJpaRepo.findById(productId).orElseThrow(() -> new ProductException("PRODUCT NOT WITH THIS ID " +productId +"", HttpStatus.NOT_FOUND.toString()));
	}

	
}
