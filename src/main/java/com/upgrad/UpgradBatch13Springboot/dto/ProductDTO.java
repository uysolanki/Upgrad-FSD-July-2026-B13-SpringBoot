package com.upgrad.UpgradBatch13Springboot.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@AllArgsConstructor
@NoArgsConstructor
public class ProductDTO {
	
	private Integer id;
	
	@NotBlank
    private String title;
	
	@Min(value = 1, message = "Product Price must be at least 1")
	@Max(value = 50000, message = "Product Price  be less than 50000")
    private double price;
	
	@Size(min = 5, max = 100, message = "Product Description must be between 5 and 100 characters")
    private String description;
    
	@NotBlank
	private String category;
	
	@NotBlank
    private String image;
}
