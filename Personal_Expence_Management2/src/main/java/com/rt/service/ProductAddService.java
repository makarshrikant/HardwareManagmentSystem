package com.rt.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.rt.Dto.ProductReqDto;
import com.rt.Dto.ProductResDto;
import com.rt.Entity.ProductEntity;
@Service  
public interface ProductAddService {

	

	List<ProductReqDto> getAllProducts();

	String addData(ProductReqDto reqdto);

	static List<ProductEntity> findAll() {
	
		return null;
	}

	ProductResDto getProductById(int id);

	ProductResDto updateform(ProductReqDto reqdto);
	
	}


	
