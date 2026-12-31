package com.upgrad.UpgradBatch13Springboot.exception;

import com.upgrad.UpgradBatch13Springboot.dto.ProductDTO;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class APIError {

	private  String field;
	private Object rejectedValue;
	private String defaultMessage;
}
