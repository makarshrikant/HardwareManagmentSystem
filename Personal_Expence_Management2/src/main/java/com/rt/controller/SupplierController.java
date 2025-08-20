	package com.rt.controller;
	
	import java.util.List;
	
	import org.springframework.beans.factory.annotation.Autowired;
	import org.springframework.http.HttpStatus;
	import org.springframework.http.ResponseEntity;
	import org.springframework.web.bind.annotation.CrossOrigin;
	import org.springframework.web.bind.annotation.GetMapping;
	import org.springframework.web.bind.annotation.PathVariable;
	import org.springframework.web.bind.annotation.PostMapping;
	import org.springframework.web.bind.annotation.RequestBody;
	import org.springframework.web.bind.annotation.RequestMapping;
	import org.springframework.web.bind.annotation.RestController;
	
	import com.rt.Dto.SupplierDto;
	import com.rt.Dto.SupplierResDto;
	import com.rt.service.SupplierService;
	
	
	
	
	@RestController
	@RequestMapping("/api")
	@CrossOrigin("*")
	
	public class SupplierController {	
		
		@Autowired
		private SupplierService supplierservice;
	
		@PostMapping("/addsupplier")
		public String addsupplier(@RequestBody SupplierDto supplierdto) {
			return supplierservice.addsupplier(supplierdto);
	
		}
	
		@GetMapping("/getall")
		public List<SupplierDto> getallsupplier() {
			
		    return supplierservice.getallsupplier(); 
		}
		
		@GetMapping("/getsupplier/{id}")
		public ResponseEntity<SupplierResDto> getSupplierById(@PathVariable Long id) {
		    try {
		        SupplierResDto supplier = supplierservice.getSupplierById(id);
		        return ResponseEntity.ok(supplier);
		    } catch (RuntimeException ex) {
		        return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
		    }
		}
		// Controller
		 @PostMapping("/supplierupdate")
		    public SupplierResDto updatesupplier(@RequestBody SupplierResDto resdto) {
		        SupplierResDto dtodata = supplierservice.updatesupplier(resdto);
		        return dtodata;
		    }
	
	}