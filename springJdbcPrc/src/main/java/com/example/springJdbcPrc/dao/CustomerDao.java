package com.example.springJdbcPrc.dao;


import java.sql.ResultSet;

import java.sql.SQLException;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

//import com.example.springJdbcPrc.entity.Customer;
import com.example.springJdbcPrc.entity.Customer1;

@Repository
public class CustomerDao {
	
	private JdbcTemplate jdbcTemplate;
	public CustomerDao(JdbcTemplate jdbcTemplate) {
		// TODO Auto-generated constructor stub
		this.jdbcTemplate = jdbcTemplate;
	}
	
	public Customer1 getCustomerById(int id) {
		String selectQuery = "SELECT * FROM customer WHERE id=?";
		
		Customer1 customer = jdbcTemplate.queryForObject(selectQuery, new CustomerMapper(),id);
		
		
		
		return customer;
	}
	
	private static class CustomerMapper implements RowMapper<Customer1>{

		@Override
		public Customer1 mapRow(ResultSet rs, int rowNum) throws SQLException {
			// TODO Auto-generated method stub
			Customer1 customer = new Customer1();
			
			customer.setId(rs.getInt("id"));
			customer.setName(rs.getString("name"));
			
			return customer;
		}

		
		
	}
}
