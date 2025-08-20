package com.rt.mapper;



import org.springframework.stereotype.Component;

import com.rt.Dto.ProductReqDto;
import com.rt.Dto.ProductResDto;
import com.rt.Entity.ProductEntity;
import com.rt.Entity.SupplierEntity;

@Component
public class ProductMapper {

	public ProductEntity mapToEntity(ProductReqDto reqdto) {
		 SupplierEntity supplier = new SupplierEntity();
		 supplier.setId((long) reqdto.getSupplierId());

	        ProductEntity entity = new ProductEntity();
	        entity.setProductName(reqdto.getProductName());
	        entity.setCategory(reqdto.getCategory());
	        entity.setSupplier(supplier); 
	        entity.setDescription(reqdto.getDescription());
	        entity.setPrice(reqdto.getPrice());
	        entity.setQuantity(reqdto.getQuantity());
	        entity.setPurchaseDate(reqdto.getPurchaseDate());

	        return entity;
	}

	public ProductResDto toDto(ProductEntity entity) {
		ProductResDto dto = new ProductResDto();
		dto.setId(entity.getId());
		dto.setProductName(entity.getProductName());
		dto.setCategory(entity.getCategory());
		dto.setQuantity(entity.getQuantity());
		dto.setPrice(entity.getPrice());
		dto.setPurchaseDate(entity.getPurchaseDate());
		
		dto.setDescription(entity.getDescription());
		return dto;
	}


}
