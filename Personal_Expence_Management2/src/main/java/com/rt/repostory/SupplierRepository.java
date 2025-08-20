package com.rt.repostory;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import com.rt.Entity.SupplierEntity;

public interface SupplierRepository extends JpaRepository<SupplierEntity, Long> {

	List<SupplierEntity> findByContact(String contact);


}
