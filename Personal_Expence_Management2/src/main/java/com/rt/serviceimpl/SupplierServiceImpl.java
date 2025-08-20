package com.rt.serviceimpl;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.rt.Dto.SupplierDto;
import com.rt.Dto.SupplierResDto;
import com.rt.Entity.SupplierEntity;
import com.rt.mapper.SupplierMapper;
import com.rt.repostory.SupplierRepository;
import com.rt.service.SupplierService;



@Service
public  class SupplierServiceImpl implements SupplierService {
@Autowired
private SupplierService supplierservice;
@Autowired
private SupplierRepository supplierrepository; 
@Autowired
private SupplierMapper suppliermapper;

@Override
public String addsupplier(SupplierDto supplierdto) {

	SupplierEntity entity=new SupplierEntity();
	 entity.setName(supplierdto.getName());
     entity.setContact(supplierdto.getContact());
     entity.setDateOfJoining(supplierdto.getDateOfJoining());
     entity.setBankName(supplierdto.getBankName());
     entity.setBranchName(supplierdto.getBranchName());
     entity.setAccountNumber(supplierdto.getAccountNumber());
     entity.setIfscCode(supplierdto.getIfscCode());
     entity.setUpiCode(supplierdto.getUpiCode());
     entity.setAddress(supplierdto.getAddress());
     entity.setRemark(supplierdto.getRemark());
     supplierrepository.save(entity);
	return "supplier added successfully";
}

@Override
public List<SupplierDto> getallsupplier() {
	List<SupplierEntity> entityList = supplierrepository.findAll();
  List<SupplierDto> dtoList = new ArrayList<>();

  for (SupplierEntity entity : entityList) {
      SupplierDto dto = new SupplierDto();
     dto.setId(entity.getId());
      dto.setName(entity.getName());
      dto.setContact(entity.getContact());
      dto.setDateOfJoining(entity.getDateOfJoining());
      dto.setBankName(entity.getBankName());
      dto.setBranchName(entity.getBranchName());
      dto.setAccountNumber(entity.getAccountNumber());
      dto.setIfscCode(entity.getIfscCode());
      dto.setUpiCode(entity.getUpiCode());
      dto.setAddress(entity.getAddress());
      dto.setRemark(entity.getRemark());

      dtoList.add(dto);
  }

  return dtoList;

}
  @Override
  public SupplierResDto getSupplierById(Long id) {
      SupplierEntity entity = supplierrepository.findById(id)
          .orElseThrow(() -> new RuntimeException("Supplier not found with id: " + id));

      SupplierResDto dto = new SupplierResDto();
      dto.setId(entity.getId());
      dto.setName(entity.getName());
      dto.setContact(entity.getContact());
      dto.setDateOfJoining(entity.getDateOfJoining());
      dto.setBankName(entity.getBankName());
      dto.setBranchName(entity.getBranchName());
      dto.setAccountNumber(entity.getAccountNumber());
      dto.setIfscCode(entity.getIfscCode());
      dto.setUpiCode(entity.getUpiCode());
      dto.setAddress(entity.getAddress());
      dto.setRemark(entity.getRemark());

      return dto;
  }

@Override
public SupplierResDto updatesupplier(SupplierResDto dto) {
SupplierEntity entity=suppliermapper.toEntity(dto);
SupplierEntity respons=supplierrepository.save(entity);
SupplierResDto dto1=suppliermapper.toDto(respons);	

return dto1;
}



}
