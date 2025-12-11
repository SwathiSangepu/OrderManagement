package com.example.controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.dto.ProductRequestDto;
import com.example.dto.ProductResponseDto;
import com.example.service.ProductService;

@RestController
@RequestMapping("/products")
public class ProductController {
	
	private final ProductService productService;
	
	public ProductController(ProductService productService) {
		this.productService=productService;
	}
	
	
	@PostMapping("/save")
	public ProductResponseDto save(@RequestBody ProductRequestDto productRequestDto) {
		return  productService.saveProduct(productRequestDto);
	}
	
	@PostMapping("/save-all")
	public List<ProductResponseDto> saveAll(@RequestBody List<ProductRequestDto> productRequestDto) {
		return  productService.saveAllProduct(productRequestDto);
	}
	
	
	@GetMapping("/allProducts")
	public List<ProductResponseDto> getProducts(){
		return productService.getProducts();	
	}
	
	@GetMapping("/{id}")
	public ProductResponseDto getProductById(@PathVariable long id ) {
		return productService.getProductById(id);
	}
	
//	@GetMapping("/productName/{ProductName}")
//	public List<ProductResponseDto> getProductByName(@PathVariable(name="ProductName") String name) {
//		return productService.getProductByName(name);
//	}
	
	@GetMapping()
	public List<ProductResponseDto> getProductByName(@RequestParam(name="productName") String name) {
		return productService.getProductByName(name);
	}
	
	
	@PutMapping("/update/{id}")
	public ProductResponseDto updateProductRating(@PathVariable long id,@RequestParam double rating) {
		return productService.updateProductRatingById(id,rating);
	}
	
	@DeleteMapping("/delete/{id}")
	public String deleteProduct(@PathVariable long id) {
		return productService.deleteProduct(id);
	}
	

}
