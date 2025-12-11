package com.example.service.impl;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.example.dao.OrderItemRepository;
import com.example.dao.OrderRepository;
import com.example.dao.ProductRepository;
import com.example.dto.OrderItemResponseDto;
import com.example.dto.OrderRequestDto;
import com.example.dto.OrderResponseDto;
import com.example.exceptions.OrderItemNotFoundException;
import com.example.exceptions.OrderNotFoundException;
import com.example.model.Order;
import com.example.model.OrderItem;
import com.example.model.Product;
import com.example.service.OrderService;

@Service
public class OrderServiceImpl implements OrderService{
	
	@Autowired
	ProductRepository productRepo;
	
	@Autowired
	OrderRepository orderRepo;
	
	@Autowired
	OrderItemRepository orderItemRepo;

	@Override
	public OrderResponseDto placeOrder(List<OrderRequestDto> orderRequestDtos) {
		
		Order order=new Order();
		List<OrderItem> orderItemsList=new ArrayList<>();
		order.setStatus("Ordered");
		for(OrderRequestDto orderRequestDto: orderRequestDtos) {
			OrderItem orderItem=new OrderItem();
			Product product = productRepo.findById(orderRequestDto.getProductId()).get();
			if(product.getStock()>=orderRequestDto.getQuantity()) {
				orderItem.setQuantity(orderRequestDto.getQuantity());;
				orderItem.setProduct(product);
				orderItem.setOrder(order);
				orderItemsList.add(orderItem);
				productRepo.updateStock(product.getProductId(), product.getStock()-orderRequestDto.getQuantity());
			}
		}	
		order.setOrderItems(orderItemsList);
		Order savedOrder = orderRepo.save(order);
		return buildOrderResponseDtoFromOrder(savedOrder);
	}
	
	
	@Override
	public ResponseEntity<OrderResponseDto> getOrderInfoById(long orderId) {
		Order order = orderRepo.findById(orderId).orElseThrow(()->new OrderNotFoundException("No order found with id:"+orderId));
		OrderResponseDto orderResponseDto = buildOrderResponseDtoFromOrder(order);
		return ResponseEntity.status(HttpStatus.OK).body(orderResponseDto);
	}

	
	@Override
	public ResponseEntity<Void> cancelItem(long orderItemId) {
	OrderItem  orderItem= orderItemRepo.findById(orderItemId).orElseThrow(()->new OrderItemNotFoundException("No Order Item found with id:"+orderItemId));
	orderItemRepo.delete(orderItem);
	long productId = orderItem.getProduct().getProductId();
	int stock = orderItem.getProduct().getStock();
	productRepo.updateStock(productId, stock+orderItem.getQuantity());
	return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
	}

	private OrderResponseDto buildOrderResponseDtoFromOrder(Order savedOrder) {
		OrderResponseDto orderResponseDto=new OrderResponseDto();
		
		orderResponseDto.setOrderId(savedOrder.getOrderId());
		orderResponseDto.setStatus(savedOrder.getStatus());
		double totalOrderAmount=0;
		List<OrderItemResponseDto> orderItemResponseDtoList=new ArrayList<>();
		for(OrderItem orderItem: savedOrder.getOrderItems()) {
			OrderItemResponseDto orderItemResponse=new OrderItemResponseDto();
			orderItemResponse.setProductId(orderItem.getProduct().getProductId());
			orderItemResponse.setProductName(orderItem.getProduct().getProductName());
			orderItemResponse.setQuantity(orderItem.getQuantity());
			orderItemResponse.setEachProductPrice(orderItem.getProduct().getPrice());
			double totalProductPrice=orderItem.getProduct().getPrice()*orderItem.getQuantity();
			orderItemResponse.setTotalProductPrice(totalProductPrice);
			totalOrderAmount+=totalProductPrice;
			orderItemResponseDtoList.add(orderItemResponse);
		}
		
		orderResponseDto.setTotalPrice(totalOrderAmount);
		orderResponseDto.setOrderItemResponseDto(orderItemResponseDtoList);
		return orderResponseDto;
	}


	




	
}
