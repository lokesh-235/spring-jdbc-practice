package com.example.springJdbcPrc.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Customer1 {
	
	@Id
	private Integer id;
	
	private String name;
	
	public Customer1() {}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	@Override
	public String toString() {
		return "Customer [id=" + id + ", name=" + name + "]";
	}
	
	
}
