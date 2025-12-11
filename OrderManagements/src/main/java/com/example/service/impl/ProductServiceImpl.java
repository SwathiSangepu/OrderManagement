package com.example.service.impl;


import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import com.example.dao.ProductRepository;
import com.example.dto.ProductRequestDto;
import com.example.dto.ProductResponseDto;
import com.example.model.Product;
import com.example.service.ProductService;

@Service
public class ProductServiceImpl implements ProductService{
	
	
	private final ProductRepository productRepo;
	
	public ProductServiceImpl(ProductRepository productRepo) {
		this.productRepo=productRepo;
	}

	
	@Override
	public ProductResponseDto saveProduct(ProductRequestDto productRequestDto) {
		Product product=new Product();
		product.setProductName(productRequestDto.getProductName());
		product.setPrice(productRequestDto.getPrice());
		product.setDiscount(productRequestDto.getDiscount());
		product.setStock(productRequestDto.getStock());
		if(productRequestDto.getStock()>0) {
			product.setAvailable(true);
		}
		Product savedProduct = productRepo.save(product);
		ProductResponseDto productResponseDto=new ProductResponseDto();
		BeanUtils.copyProperties(savedProduct, productResponseDto);
		return productResponseDto;
	}
	
	
	@Override
	public List<ProductResponseDto> saveAllProduct(List<ProductRequestDto> productRequestDto) {
		List<Product> product = buildProductsList(productRequestDto);
		List<Product> allProducts = productRepo.saveAll(product);
		List<ProductResponseDto> productResponseList = buildProductResponseList(allProducts);
		return productResponseList;
	}


	

	@Override
	public List<ProductResponseDto> getProducts() {
		List<Product> products = productRepo.findAll();
		List<ProductResponseDto> responseList = buildProductResponseList(products);
		return responseList;
	}

	@Override
	public ProductResponseDto getProductById(long id) {
		Product product=productRepo.findById(id).get();
		ProductResponseDto productResponseDto=new ProductResponseDto();
		BeanUtils.copyProperties(product, productResponseDto);
		return productResponseDto;
	}


	@Override
	public List<ProductResponseDto> getProductByName(String name) {
		List<Product> products = productRepo.findByProductNameContaining(name);
		List<ProductResponseDto> productList = buildProductResponseList(products);
		return productList;
	}
	
	
	@Override
	public ProductResponseDto updateProductRatingById(long id, double rating) {
		 Optional<Product> optionalProduct = productRepo.findById(id);
		 if(optionalProduct.isPresent()) {
			 Product product = optionalProduct.get();
			 product.setRating(rating);
			 Product updatedProduct = productRepo.save(product);
			 ProductResponseDto productResponseDto=new ProductResponseDto();
			 BeanUtils.copyProperties(updatedProduct, productResponseDto);
			return productResponseDto;
		 }
		 
		 return new ProductResponseDto();
	}

	
	@Override
	public String deleteProduct(long id) {
		Optional<Product> optionalProduct = productRepo.findById(id);
		if(optionalProduct.isPresent()) {
			Product product = optionalProduct.get();
			productRepo.delete(product);
			return product.getProductName();
		}
		return null;
	}

	private List<ProductResponseDto> buildProductResponseList(List<Product> products) {
		List<ProductResponseDto> productList=new ArrayList<>();
		for(Product p:products) {
			ProductResponseDto productResponseDto=new ProductResponseDto();
			BeanUtils.copyProperties(p, productResponseDto);
			productList.add(productResponseDto);
		}
		return productList;
	}
	
	
	private List<Product> buildProductsList(List<ProductRequestDto> productRequestDto) {
		List<Product> product=new ArrayList<>();
		for(ProductRequestDto prd: productRequestDto) {
			Product p=new Product();
			BeanUtils.copyProperties(prd,p);
			p.setAvailable(true);
			product.add(p);
		}
		return product;
	}


	


	


	

}
