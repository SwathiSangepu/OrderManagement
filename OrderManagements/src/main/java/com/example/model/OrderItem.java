package com.example.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name="order_items")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class OrderItem {
	
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private long orderItemId;
	
	private int quantity;
	
	@ManyToOne
	@JoinColumn(name="order_Id")
	private Order order;
	
	private double totalAmount;
	
	@ManyToOne
	@JoinColumn(name="product_id")
	private Product product;

	public OrderItem(int quantity, Order order, double totalAmount, Product product) {
		super();
		this.quantity = quantity;
		this.order = order;
		this.totalAmount = totalAmount;
		this.product = product;
	}
	
	

}
