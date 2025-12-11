package com.example.service;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.example.dto.OrderRequestDto;
import com.example.dto.OrderResponseDto;

@Service
public interface OrderService {
	
	public OrderResponseDto placeOrder(List<OrderRequestDto> orderRequestDto);

	public ResponseEntity<OrderResponseDto> getOrderInfoById(long orderId);

	public ResponseEntity<Void> cancelItem(long orderItemId);

}
