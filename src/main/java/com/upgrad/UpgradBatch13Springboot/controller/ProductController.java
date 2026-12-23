package com.upgrad.UpgradBatch13Springboot.controller;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.upgrad.UpgradBatch13Springboot.entity.Product;
import com.upgrad.UpgradBatch13Springboot.service.ProductService;

@RestController
@RequestMapping("/product")
public class ProductController {
	
	@Autowired
	ProductService productService;
	
//	public ProductController() {}
//	public ProductController(ProductService productService)
//	{
//		this.productService=productService;
//	}
	
	@GetMapping("/test")
	public String test()
	{
		return "Welcome to Upgrad";
	}
	
	@GetMapping("/showProduct")
	public Product showProduct()
	{
		Product p1=new Product();
		p1.setId(1);
		p1.setCategory("electronics");
		p1.setDescription("Dell Inspiron 15 inch monitor 256GB RAM 1TB SSD");
		p1.setImage("https://fakestoreapi.com/img/81QpkIctqPL._AC_SX679_t.png");
		p1.setPrice(200.0);
		p1.setTitle("laptop");
		return p1;
	}
	
	@GetMapping("/showProducts")
	public List<Product> showProducts()
	{
		Product p1=new Product();
		p1.setId(1);
		p1.setCategory("electronics");
		p1.setDescription("Dell Inspiron 15 inch monitor 256GB RAM 1TB SSD");
		p1.setImage("https://fakestoreapi.com/img/81QpkIctqPL._AC_SX679_t.png");
		p1.setPrice(200.0);
		p1.setTitle("laptop");
		
		Product p2=new Product();
		p2.setId(1);
		p2.setCategory("electronics");
		p2.setDescription("Dell Inspiron 15 inch monitor 256GB RAM 1TB SSD");
		p2.setImage("https://fakestoreapi.com/img/81QpkIctqPL._AC_SX679_t.png");
		p2.setPrice(200.0);
		p2.setTitle("laptop");
		
		Product p3=new Product();
		p3.setId(1);
		p3.setCategory("electronics");
		p3.setDescription("Dell Inspiron 15 inch monitor 256GB RAM 1TB SSD");
		p3.setImage("https://fakestoreapi.com/img/81QpkIctqPL._AC_SX679_t.png");
		p3.setPrice(200.0);
		p3.setTitle("laptop");
		
		List<Product> products=new ArrayList(Arrays.asList(p1,p2,p3));
		return products;
	}
	
	
	@PostMapping("/saveProduct")
	public String saveProduct()
	{
		Product p1=new Product();
		p1.setCategory("electronics");
		p1.setDescription("Dell Inspiron 15 inch monitor 256GB RAM 1TB SSD");
		p1.setImage("https://fakestoreapi.com/img/81QpkIctqPL._AC_SX679_t.png");
		p1.setPrice(200.0);
		p1.setTitle("laptop");
		
		productService.saveProduct(p1);
		return "Record Inserted";
	}
	
	@PostMapping("/saveProduct1")
	public ResponseEntity<String> saveProduct1()
	{
		Product p1=new Product();
		p1.setCategory("electronics");
		p1.setDescription("Dell Inspiron 15 inch monitor 256GB RAM 1TB SSD");
		p1.setImage("https://fakestoreapi.com/img/81QpkIctqPL._AC_SX679_t.png");
		p1.setPrice(200.0);
		p1.setTitle("laptop");
		
		productService.saveProduct(p1);
		return new ResponseEntity<String>("Record Inserted",HttpStatus.CREATED);
	}
}
