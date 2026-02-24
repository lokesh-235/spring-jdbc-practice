package com.example.springJdbcPrc.service;

//import java.awt.print.Pageable;

import java.util.List;

import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.example.springJdbcPrc.entity.Customer1;
import com.example.springJdbcPrc.repo.CustomerRepo;

@Service
public class CustomerService {
	
	private CustomerRepo customerRepo;
	
	public CustomerService(CustomerRepo customerRepo) {
		// TODO Auto-generated constructor stub
		this.customerRepo = customerRepo;
	}
	
	public List<Customer1> getCustomers(int pageNo,int pageSize,String sortBy) {
		
		Sort sort = Sort.by(sortBy).descending();
		
		Pageable pageable = (Pageable) PageRequest.of(pageNo -1 , pageSize ,sort);
		
		
		
		List<Customer1> customers =  customerRepo.findAll(pageable).getContent();
		
		
		return customers;
	}
}
