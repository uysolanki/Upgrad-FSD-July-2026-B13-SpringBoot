package com.upgrad.UpgradBatch13Springboot.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.upgrad.UpgradBatch13Springboot.entity.Product;
import com.upgrad.UpgradBatch13Springboot.repository.ProductRepository;

@Service
public class ProductService {
	
	@Autowired
	ProductRepository productRepository;

	public void saveProduct(Product p1) {
		productRepository.save(p1);
		
	}
	
	
	public Product saveProduct1(Product p1) {
		return productRepository.save(p1);
		
	}

}
