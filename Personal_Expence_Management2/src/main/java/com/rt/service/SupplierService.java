package com.rt.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.rt.Dto.SupplierDto;
import com.rt.Dto.SupplierResDto;

@Service
public interface SupplierService {

	String addsupplier(SupplierDto supplierdto);

	List<SupplierDto> getallsupplier();

	SupplierResDto getSupplierById(Long id);

	SupplierResDto updatesupplier(SupplierResDto dto);

	

}
