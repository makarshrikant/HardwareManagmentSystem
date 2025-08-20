package com.rt.mapper;

import org.springframework.stereotype.Component;
import com.rt.Dto.SupplierDto;
import com.rt.Dto.SupplierResDto;
import com.rt.Entity.SupplierEntity;

@Component
public class SupplierMapper {

    // DTO to Entity
    public SupplierEntity toEntity(SupplierResDto dto) {
        SupplierEntity entity = new SupplierEntity();
        entity.setId(dto.getId());
        entity.setName(dto.getName());
        entity.setContact(dto.getContact());
        entity.setDateOfJoining(dto.getDateOfJoining());
        entity.setBankName(dto.getBankName());
        entity.setBranchName(dto.getBranchName());
        entity.setAccountNumber(dto.getAccountNumber());
        entity.setIfscCode(dto.getIfscCode());
        entity.setUpiCode(dto.getUpiCode());
        entity.setAddress(dto.getAddress());
        entity.setRemark(dto.getRemark());
        return entity;
    }

    // Entity to DTO
    public SupplierResDto toDto(SupplierEntity entity) {
        SupplierResDto dto = new SupplierResDto();
        entity.setId(dto.getId());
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
}
