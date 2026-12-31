package com.upgrad.UpgradBatch13Springboot.controller;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.NoSuchElementException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.upgrad.UpgradBatch13Springboot.dto.ProductDTO;
import com.upgrad.UpgradBatch13Springboot.entity.Product;
import com.upgrad.UpgradBatch13Springboot.exception.ProductNotFoundException;
import com.upgrad.UpgradBatch13Springboot.service.ProductService;

import jakarta.validation.Valid;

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
	
	@PostMapping("/saveProductUsingRequestParam")
	public ResponseEntity<String> saveProductUsingRequestParam(
			@RequestParam("a") String cat,
			@RequestParam("b") String des,
			@RequestParam("c") String img,
			@RequestParam("d") double pr,
			@RequestParam("e") String tit
			
			)
	{
		Product p1=new Product();
		p1.setCategory(cat);
		p1.setDescription(des);
		p1.setImage(img);
		p1.setPrice(pr);
		p1.setTitle(tit);
		
		productService.saveProduct(p1);
		return new ResponseEntity<String>("Record Inserted",HttpStatus.CREATED);
	}
	
	@PostMapping("/saveProductUsingRequestParam1")
	public ResponseEntity<String> saveProductUsingRequestParam1(
			@RequestParam String category1,
			@RequestParam String description1,
			@RequestParam String image1,
			@RequestParam double price1,
			@RequestParam String title1
			)
	{
		Product p1=new Product();
		p1.setCategory(category1);
		p1.setDescription(description1);
		p1.setImage(image1);
		p1.setPrice(price1);
		p1.setTitle(title1);
		
		productService.saveProduct(p1);
		return new ResponseEntity<String>("Record Inserted",HttpStatus.CREATED);
	}
	
	@PostMapping("/saveProductUsingPathVariable/{a}/{b}/{c}/{d}/{e}")
	public ResponseEntity<String> saveProductUsingPathVariable(
			@PathVariable("a") String cat,
			@PathVariable("b") String des,
			@PathVariable("c") String img,
			@PathVariable("d") double pr,
			@PathVariable("e") String tit
			
			)
	{
		Product p1=new Product();
		p1.setCategory(cat);
		p1.setDescription(des);
		p1.setImage(img);
		p1.setPrice(pr);
		p1.setTitle(tit);
		
		productService.saveProduct(p1);
		return new ResponseEntity<String>("Record Inserted",HttpStatus.CREATED);
	}
	
	@PostMapping("/saveProductUsingPathVariable1/{cat}/{des}/{img}/{pr}/{tit}")
	public ResponseEntity<Product> saveProductUsingPathVariable1(
			@PathVariable String cat,
			@PathVariable String des,
			@PathVariable String img,
			@PathVariable double pr,
			@PathVariable String tit
			
			)
	{
		Product p1=new Product();
		p1.setCategory(cat);
		p1.setDescription(des);
		p1.setImage(img);
		p1.setPrice(pr);
		p1.setTitle(tit);
		
		Product prod=productService.saveProduct1(p1);
		return new ResponseEntity<Product>(prod,HttpStatus.CREATED);
	}
	
	
	@PostMapping("/saveProductUsinRequestBody")
	public ResponseEntity<Product> saveProductUsinRequestBody(@RequestBody Product p1)
	{
		Product prod=productService.saveProduct1(p1);
		return new ResponseEntity<Product>(prod,HttpStatus.CREATED);
	}
	
	

	@PostMapping("/saveProductUsingDTO")
	public ResponseEntity<ProductDTO> saveProductUsingDTO(@RequestBody ProductDTO productDto)
	{
		 ProductDTO prodDto=productService.saveProductUsingDTO(productDto);
		return new ResponseEntity<ProductDTO>(prodDto,HttpStatus.CREATED);
	}
	
	
	@PostMapping("/saveMultipleProductUsinRequestBody")
	public ResponseEntity<List<Product>> saveMultipleProductUsinRequestBody(@RequestBody List<Product> products)
	{
		List<Product> prod=productService.saveMultipleProduct(products);
		return new ResponseEntity<List<Product>>(prod,HttpStatus.CREATED);
	}
	
	
	@PostMapping("/saveMultipleProductUsinDTO")
	public ResponseEntity<List<ProductDTO>> saveMultipleProductUsinDTO(@RequestBody List<ProductDTO> productDtos)
	{
		List<ProductDTO> proddtos=productService.saveMultipleProductUsinDTO(productDtos);
		return new ResponseEntity<List<ProductDTO>>(proddtos,HttpStatus.CREATED);
	}
	
	@GetMapping("/readProducts")
	public ResponseEntity<List<Product>> readProducts()
	{
		List<Product> prod=productService.readProducts();
		return new ResponseEntity<List<Product>>(prod,HttpStatus.OK);
	}
	
	@GetMapping("/readProduct/{prodId}")
	public ResponseEntity<Product> readProduct(@PathVariable int prodId)
	{
		Product prod=productService.readProduct(prodId);
		return new ResponseEntity<Product>(prod,HttpStatus.OK);
	}
	
	@GetMapping("/readProductWithPredefinedEH/{prodId}")
	public ResponseEntity<?> readProductWithPredefinedEH(@PathVariable int prodId)
	{
		try
		{
		Product prod=productService.readProductWithPredefinedEH(prodId);
		return new ResponseEntity<Product>(prod,HttpStatus.OK);
		}
		catch(NoSuchElementException ex1)
		{
//			return new ResponseEntity<String>(ex1.getMessage(),HttpStatus.BAD_REQUEST);
			return new ResponseEntity<String>("The Product with ID "+prodId+ " does not exist",HttpStatus.BAD_REQUEST);
			 
		}
	}
	
	
	@GetMapping("/readProductWithUserdefinedEH/{prodId}")
	public ResponseEntity<?> readProductWithEH(@PathVariable int prodId)
	{
		try
		{
		Product prod=productService.readProductWithUserdefinedEH(prodId);
		return new ResponseEntity<Product>(prod,HttpStatus.OK);
		}
		catch(ProductNotFoundException ex1)
		{
			return new ResponseEntity<String>(ex1.getMessage(),HttpStatus.BAD_REQUEST);
		}
	}
	
	
	@GetMapping("/readProductWithPredefinedEH1/{prodId}")
	public ResponseEntity<?> readProductWithPredefinedEH1(@PathVariable int prodId)
	{
		Product prod=productService.readProductWithPredefinedEH(prodId);
		return new ResponseEntity<Product>(prod,HttpStatus.OK);
	}
	
	
	@GetMapping("/readProductWithUserdefinedEH1/{prodId}")
	public ResponseEntity<?> readProductWithEH1(@PathVariable int prodId)
	{
		
		Product prod=productService.readProductWithUserdefinedEH(prodId);
		return new ResponseEntity<Product>(prod,HttpStatus.OK);
		
	}
	
	@GetMapping("/readProductGreaterThanPrice/{basePrice}")
	public ResponseEntity<List<Product>> readProductGreaterThanPrice(@PathVariable double basePrice)
	{
		List<Product> products=productService.readProductGreaterThanPrice(basePrice);
		return new ResponseEntity<List<Product>>(products,HttpStatus.OK);
		
	}
	
	@GetMapping("/filterProductsByCategory/{category}")
	public ResponseEntity<List<Product>> filterProductsByCategory(@PathVariable String category)
	{
		List<Product> products=productService.filterProductsByCategory(category);
		return new ResponseEntity<List<Product>>(products,HttpStatus.OK);
		
	}
	
	
	@DeleteMapping("/deleteProductsByID/{prodId}")
	public ResponseEntity<String> deleteProductsByID(@PathVariable int prodId)
	{
		productService.deleteProductsByID(prodId);
		return new ResponseEntity<String>("product Deleted with ID" + prodId,HttpStatus.OK);
		
	}
	
	@PutMapping("/updateProduct/{prodId}")
	public ResponseEntity<String> updateProduct(@PathVariable int prodId, @RequestBody Product newValus)
	{
		productService.updateProduct(prodId,newValus);
		return new ResponseEntity<String>("product Updated with ID" + prodId,HttpStatus.OK);
		
	}
	
	
	@PostMapping("/saveProductUsingDTOAndValidation")
	public ResponseEntity<ProductDTO> saveProductUsingDTOAndValidation(@Valid @RequestBody ProductDTO productDto)
	{
		 ProductDTO prodDto=productService.saveProductUsingDTO(productDto);
		return new ResponseEntity<ProductDTO>(prodDto,HttpStatus.CREATED);
	}
}


/*
{
    "id": 11,
    "title": "made from pure cotton",
    "price": 300.0,
    "description": "denim jacket",
    "category": "clothes",
    "image": "image1"
}
*/


//https://github.com/sania248/InterviewVault
