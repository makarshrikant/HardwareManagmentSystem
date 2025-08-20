package com.rt.Entity;

import jakarta.persistence.*;
import java.time.LocalDate;

import org.springframework.format.annotation.DateTimeFormat;

import lombok.Data;

@Entity
@Table(name = "suppliers")
@Data
public class SupplierEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String contact;

    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate dateOfJoining;

    private String bankName;
    private String branchName;
    private String accountNumber;
    private String ifscCode;
    private String upiCode;
    
    @Column(length = 500)
    private String address;

    @Column(length = 255)
    private String remark;
}
