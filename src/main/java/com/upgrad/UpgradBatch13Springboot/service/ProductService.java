package com.upgrad.UpgradBatch13Springboot.service;

import java.util.List;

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


	public List<Product> saveMultipleProduct(List<Product> products) {
		return productRepository.saveAll(products);
	}


	public List<Product> readProducts() {
		return productRepository.findAll();
	}

}
