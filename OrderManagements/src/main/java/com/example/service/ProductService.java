package com.example.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.dto.ProductRequestDto;
import com.example.dto.ProductResponseDto;

@Service
public interface ProductService {
	
	public ProductResponseDto saveProduct(ProductRequestDto productRequestDto);

	public List<ProductResponseDto> getProducts();

	public ProductResponseDto getProductById(long id);

	public List<ProductResponseDto> getProductByName(String name);

	public List<ProductResponseDto> saveAllProduct(List<ProductRequestDto> productRequestDto);

	public ProductResponseDto updateProductRatingById(long id, double rating);

	public String deleteProduct(long id);
	

}
