package com.example.dto;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class OrderResponseDto {
	
	private long orderId;
	
	private String status;
	
	private double totalPrice;
	
	private List<OrderItemResponseDto> orderItemResponseDto;

}
