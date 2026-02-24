package com.example.springJdbcPrc.service;

import java.util.List;

import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.example.springJdbcPrc.entity.Hotel;
import com.example.springJdbcPrc.repo.HotelRepo;

@Service
public class HotelService {
	
	private HotelRepo hotelRepo;
	
	public HotelService(HotelRepo hotelRepo) {
		// TODO Auto-generated constructor stub
		this.hotelRepo = hotelRepo;
		
	}
	
	public List<Hotel> getHotels(int pageNo,int pageSize,String sortBy){
		
		Sort sort = Sort.by(sortBy).ascending();
		
		Pageable pageable = PageRequest.of(pageNo, pageSize , sort);
		
		List<Hotel> hotels = hotelRepo.findAll(pageable).getContent();
		
		
		
		return hotels;
		
	}
}
