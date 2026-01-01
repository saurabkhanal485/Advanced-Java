package com.demo.service;

import java.util.List;

import com.demo.dto.ProductDto;

public interface ProductService {

	List<ProductDto> getAllProducts();

	ProductDto getById(int pid);

	boolean addProduct(ProductDto p);

	boolean deleteById(ProductDto pid);

}
