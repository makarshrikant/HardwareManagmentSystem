package com.rt.Entity;

import java.time.LocalDate;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "products") // Change the table name if needed

public class ProductEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private String productName;
    private String category;
    private int quantity;
    private double price;
    private LocalDate purchaseDate;
    @ManyToOne
    @JoinColumn(name = "supplier_id", nullable = false) // Foreign key
    private SupplierEntity supplier;
    private String description;
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getProductName() {
		return productName;
	}
	public void setProductName(String productName) {
		this.productName = productName;
	}
	public String getCategory() {
		return category;
	}
	public void setCategory(String category) {
		this.category = category;
	}
	public int getQuantity() {
		return quantity;
	}
	public void setQuantity(int quantity) {
		this.quantity = quantity;
	}
	public double getPrice() {
		return price;
	}
	public void setPrice(double price) {
		this.price = price;
	}
	public LocalDate getPurchaseDate() {
		return purchaseDate;
	}
	public void setPurchaseDate(LocalDate purchaseDate) {
		this.purchaseDate = purchaseDate;
	}
	public SupplierEntity getSupplier() {
		return supplier; 
	}
	public void setSupplier(SupplierEntity supplier) {
		this.supplier = supplier;
	}
	public String getDescription() {
		return description;
	}
	public void setDescription(String description) {
		this.description = description;
	}
	
    public ProductEntity(int id, String productName, String category, int quantity, double price, LocalDate purchaseDate,
			SupplierEntity supplier, String description) {
		super();
		this.id = id;
		this.productName = productName;
		this.category = category;
		this.quantity = quantity;
		this.price = price;
		this.purchaseDate = purchaseDate;
		this.supplier = supplier;
		this.description = description;
	}
	public ProductEntity() {
		
	}
	
}
