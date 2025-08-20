package com.rt.repostory;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.yaml.snakeyaml.events.Event.ID;

import com.rt.Entity.ProductEntity;

public interface ProductRepository extends JpaRepository<ProductEntity, ID> {

	ProductEntity findByProductName(String productName);

	Optional<ProductEntity> findById(int id);

	
}
