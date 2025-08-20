package com.rt.Dto;

import java.time.LocalDate;

import org.springframework.data.domain.Example;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ProductReqDto {
	private int id;
	private String productName;
    private String category;
    private int quantity;
    private double price;
    private LocalDate purchaseDate;
    private int supplierId;
    private String description;

	
	
	
}
