package com.upgrad.UpgradBatch13Springboot.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.upgrad.UpgradBatch13Springboot.entity.Product;

@Repository
public interface ProductRepository extends JpaRepository<Product, Integer> 
{

	List<Product> findByPriceGreaterThanEqual(double d);   //1000.0
	
	List<Product> findByCategory(String s);   //Electronics
}
