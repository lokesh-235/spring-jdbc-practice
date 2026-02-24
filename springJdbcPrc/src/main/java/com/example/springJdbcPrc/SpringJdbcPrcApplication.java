package com.example.springJdbcPrc;

import org.springframework.beans.factory.annotation.Autowired
;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.jdbc.core.JdbcTemplate;

import com.example.springJdbcPrc.dao.CustomerDao;
//import com.example.springJdbcPrc.entity.Customer;

@SpringBootApplication
public class SpringJdbcPrcApplication implements CommandLineRunner  {
	
//	private static JdbcTemplate jdbcTemplate;
	
	@Autowired
	private CustomerDao customerDao;
	
	@Autowired
	private static JdbcTemplate jdbcTemplate;
	
	public static void main(String[] args) {
		ApplicationContext context =  SpringApplication.run(SpringJdbcPrcApplication.class, args);
		
//		jdbcTemplate = context.getBean(JdbcTemplate.class);
//		
//		String query = "INSERT INTO customer (id,name) VALUES (3,'thor')";
//		
//		int c = jdbcTemplate.update(query);
//		
//		if(c>=1)
//			System.out.println(c+"new records are added");
//		else
//			System.out.println("No records are added");
	}

	@Override
	public void run(String... args) throws Exception {
		// TODO Auto-generated method stub
		//=======SELECT Opeartion=========
		
//		Customer customer = customerDao.getCustomerById(2);
//		
//		System.out.println(customer);
		
	}
	
	

}
