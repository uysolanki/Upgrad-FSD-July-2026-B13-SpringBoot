package com.upgrad.UpgradBatch13Springboot.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.upgrad.UpgradBatch13Springboot.entity.Product;

@Repository
public interface ProductRepository extends JpaRepository<Product, Integer> {

}
