package com.example.springJdbcPrc.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.springJdbcPrc.entity.Hotel;
import com.example.springJdbcPrc.service.HotelService;

@RestController
@RequestMapping("/api/hotels")
public class HotelController {
	private HotelService hotelService;
	
	public HotelController(HotelService hotelService) {
		// TODO Auto-generated constructor stub
		this.hotelService = hotelService;
	}
	
	@GetMapping
	public ResponseEntity<List<Hotel>> getHotels(@RequestParam Integer pageNo,@RequestParam Integer pageSize,@RequestParam String sortBy) throws Exception{
//		return ResponseEntity.ok(hotelService.getHotels(pageNo, pageSize, sortBy));
		throw new Exception("Hotels Not Found");
	}
	
	
	@ExceptionHandler(value = Exception.class)
	public ResponseEntity<String> HandleException(Exception e) {
		return new ResponseEntity<String>(e.getMessage(),HttpStatus.NOT_FOUND);
	}
}
