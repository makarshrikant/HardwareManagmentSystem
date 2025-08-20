package com.rt.Dto;

import java.time.LocalDate;
import java.util.Optional;

import com.rt.Entity.ProductEntity;
import com.rt.Entity.SupplierEntity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ProductResDto {
    private int id;
    private String productName;
    private String category;
    private int quantity;
    private double price;
    private LocalDate purchaseDate;
    private int supplierId;
    private String description;
	
}