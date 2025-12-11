package com.example.dto;

import lombok.Data;

@Data
public class ProductResponseDto {
	
	private long productId;
	
	private String productName;
	
	private double price;
	
	private double discount;
	
	private double rating;
	
	private int stock;
	
	private boolean isAvailable;

}
