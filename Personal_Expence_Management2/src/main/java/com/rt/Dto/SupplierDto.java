package com.rt.Dto;

import java.time.LocalDate;

import org.springframework.format.annotation.DateTimeFormat;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class SupplierDto {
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
	    private String address;
	    private String remark;
	
	}
	

