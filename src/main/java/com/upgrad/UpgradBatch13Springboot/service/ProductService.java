package com.upgrad.UpgradBatch13Springboot.service;

import java.util.List;
import java.util.NoSuchElementException;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.upgrad.UpgradBatch13Springboot.dto.ProductDTO;
import com.upgrad.UpgradBatch13Springboot.entity.Product;
import com.upgrad.UpgradBatch13Springboot.exception.ProductNotFoundException;
import com.upgrad.UpgradBatch13Springboot.repository.ProductRepository;

@Service
public class ProductService {
	
	@Autowired
	ProductRepository productRepository;
	
	@Autowired
	ModelMapper modelMapper;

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


	public Product readProduct(int prodId) {
		return productRepository.findById(prodId).get();
	}


	public Product readProductWithPredefinedEH(int prodId) throws NoSuchElementException
	{
		return productRepository.findById(prodId).get();
	}


	public Product readProductWithUserdefinedEH(int prodId) throws ProductNotFoundException {
		if(!productRepository.existsById(prodId))
			throw new ProductNotFoundException("The Product with ID "+prodId+ " does not exist" );
		return productRepository.findById(prodId).get();
	}


	public List<Product> readProductGreaterThanPrice(double basePrice) {
		return productRepository.findByPriceGreaterThanEqual(basePrice);
	}


	public List<Product> filterProductsByCategory(String category) {
		return productRepository.findByCategory(category);
	}


	public void deleteProductsByID(int prodId) throws ProductNotFoundException {
		if(!productRepository.existsById(prodId))
			throw new ProductNotFoundException("The Product with ID "+prodId+ " does not exist" );
		productRepository.deleteById(prodId);
		
	}


	public void updateProduct(int prodId, Product newValues) {
		
		Product prodFromDB=readProduct(prodId);
		prodFromDB.setCategory(newValues.getCategory());
		prodFromDB.setDescription(newValues.getDescription());
		prodFromDB.setImage(newValues.getImage());
		prodFromDB.setPrice(newValues.getPrice());
		prodFromDB.setTitle(newValues.getTitle());
		
		productRepository.save(prodFromDB);
		
	}


	public ProductDTO saveProductUsingDTO(ProductDTO productDto) {
		Product product=modelMapper.map(productDto, Product.class);
		
		Product productSavedInDB=productRepository.save(product);
		
		return modelMapper.map(productSavedInDB, ProductDTO.class);
	}


	public List<ProductDTO> saveMultipleProductUsinDTO(List<ProductDTO> productDtos) {
		
		List<Product> products =productDtos.stream().map(
				dto->modelMapper.map(dto, Product.class)
				).toList();
		
		List<Product> productsStoredInDB=productRepository.saveAll(products);
		
		return productsStoredInDB.stream().map(
				prod->modelMapper.map(prod, ProductDTO.class)
				).toList();
	}

}
