package com.example.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.dto.OrderRequestDto;
import com.example.dto.OrderResponseDto;
import com.example.service.OrderService;

@RestController
@RequestMapping("/orders")
public class OrderController {
	
	private final OrderService orderService;
	
	public OrderController(OrderService orderService) {
		this.orderService=orderService;
	}
	
	
	
	@PostMapping("/buy")
	public OrderResponseDto placeOrder(@RequestBody List<OrderRequestDto> orderRequestDto) {
		return orderService.placeOrder(orderRequestDto);
	}

	@GetMapping("/{orderId}")
	public ResponseEntity<OrderResponseDto> getOrderInfo(@PathVariable(name="orderId") long orderId) {
		return orderService.getOrderInfoById(orderId);
	}
	
	@DeleteMapping("/cancel")
	public ResponseEntity<Void> cancelItem(@RequestParam(name="orderItemId") long orderItemId) {
		return orderService.cancelItem(orderItemId);
		
	}
}
