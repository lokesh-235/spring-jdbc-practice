package com.example.springJdbcPrc.repo;

//import java.awt.print.Pageable;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.springJdbcPrc.entity.Customer1;

@Repository
public interface CustomerRepo extends JpaRepository<Customer1, Integer>{

	Page findAll(Pageable pageable);
	
}
