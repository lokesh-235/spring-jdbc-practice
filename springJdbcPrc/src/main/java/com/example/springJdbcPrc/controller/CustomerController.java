package com.example.springJdbcPrc.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.springJdbcPrc.entity.Customer1;
import com.example.springJdbcPrc.service.CustomerService;

@RestController
@RequestMapping("/api/customers")
public class CustomerController {
	
	private CustomerService customerService;
	public CustomerController(CustomerService customerService) {
		// TODO Auto-generated constructor stub
		this.customerService = customerService;
	}
	
	@GetMapping
	public ResponseEntity<List<Customer1>> getCustomers(@RequestParam(required = false,defaultValue = "1") Integer pageNo
			,@RequestParam(required = false,defaultValue = "3") Integer pageSize 
			,@RequestParam(required = false,defaultValue = "id") String sortBy){
		
		return ResponseEntity.ok(customerService.getCustomers(pageNo, pageSize,sortBy ));
	}
}
