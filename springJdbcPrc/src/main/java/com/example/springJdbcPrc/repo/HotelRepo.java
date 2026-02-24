package com.example.springJdbcPrc.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.springJdbcPrc.entity.Hotel;

@Repository
public interface HotelRepo extends JpaRepository<Hotel,Integer>{
	
}
