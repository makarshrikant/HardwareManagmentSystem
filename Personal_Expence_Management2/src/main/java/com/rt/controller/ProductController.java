package com.rt.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.rt.Dto.ProductReqDto;
import com.rt.Dto.ProductResDto;
import com.rt.Entity.ProductEntity;
import com.rt.service.ProductAddService;

@RestController
@RequestMapping("/api")
public class ProductController {

    @Autowired
    private ProductAddService addProductService;

    // ✅ POST mapping for adding product
    @PostMapping("/add")
    public String addData(@RequestBody ProductReqDto reqdto) {
        return addProductService.addData(reqdto);
    }

    @GetMapping("/all")
    public List<ProductReqDto> getAllProducts() {
    	System.out.println("hello");
        return addProductService.getAllProducts();
    }
    
    @GetMapping("/getProduct/{id}")
    public ResponseEntity<ProductResDto> getProductById(@PathVariable int id) {
        try {
            ProductResDto product = addProductService.getProductById(id);
            return ResponseEntity.ok(product);
        } catch (RuntimeException ex) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }
    @PostMapping("/update")
    public ProductResDto updateform(@RequestBody ProductReqDto reqdto) {
    	ProductResDto data=addProductService.updateform(reqdto);
    	System.out.println("datadfghbjvhbjn **********************"+data);
		return data;
    }
        
    }
    
