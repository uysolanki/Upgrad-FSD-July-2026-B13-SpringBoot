package com.upgrad.UpgradBatch13Springboot.exception;

public class ProductNotFoundException extends RuntimeException
{
	public ProductNotFoundException(String errorMessage)
	{
		super(errorMessage);
	}
}
