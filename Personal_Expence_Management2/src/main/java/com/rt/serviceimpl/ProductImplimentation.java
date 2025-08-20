package com.rt.serviceimpl;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.rt.Dto.ProductReqDto;
import com.rt.Dto.ProductResDto;
import com.rt.Entity.ProductEntity;
import com.rt.Entity.SupplierEntity;
import com.rt.mapper.ProductMapper;
import com.rt.repostory.ProductRepository;
import com.rt.service.ProductAddService;

@Service
public class ProductImplimentation implements ProductAddService {
	@Autowired
	private ProductRepository productrepository;
	@Autowired
	private ProductMapper productMapper;

	@Override
	public List<ProductReqDto> getAllProducts() {
		List<ProductEntity> allProducts = productrepository.findAll(); // assuming you're using repository
		List<ProductReqDto> reqList = new ArrayList<>();

		for (ProductEntity product : allProducts) {
			ProductReqDto reqdto = new ProductReqDto();
			reqdto.setId(product.getId());
			reqdto.setProductName(product.getProductName());
			reqdto.setCategory(product.getCategory());
			reqdto.setQuantity(product.getQuantity());
			reqdto.setPrice(product.getPrice());
			reqdto.setDescription(product.getDescription());
			reqdto.setPurchaseDate(product.getPurchaseDate());
			// reqdto.setSupplier(product.getSupplier());

			reqList.add(reqdto); // ✅ Correctly adding to the list
		}

		return reqList;
	}

	@Override
	public String addData(ProductReqDto reqdto) {
	   
	    ProductEntity entity = productMapper.mapToEntity(reqdto);
	
	    productrepository.save(entity);

	    return "Data added successfully";}

	@Override
	public ProductResDto getProductById(int id) {
		ProductEntity entity = productrepository.findById(id)
				.orElseThrow(() -> new RuntimeException("Product not found"));
		//ProductResDto data 
		/*
		 * return new ProductResDto(entity.getId(), entity.getProductName(),
		 * entity.getCategory(), entity.getQuantity(), entity.getPrice(),
		 * entity.getPurchaseDate(), entity.getSupplier(), entity.getDescription());
		 */
		ProductResDto data  =new ProductResDto();
		data.setCategory(entity.getCategory());
		return null;
	}

	@Override
	public ProductResDto updateform(ProductReqDto reqdto) {
		ProductEntity entity = productMapper.mapToEntity(reqdto);
		ProductEntity savedEntity = productrepository.save(entity);
		ProductResDto data = productMapper.toDto(savedEntity);
		return data;
	}

//	@Override
//	public ProductResDto getProductById(int id) {
//		// TODO Auto-generated method stub
//		return null;
//	}

}
