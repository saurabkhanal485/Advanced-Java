package com.demo.dao;

import java.util.List;

import com.demo.beans.Product;
import com.demo.dto.ProductDto;

public interface ProductDao {

	List<Product> findAllProducts();

	Product findById(int pid);

	boolean save(Product prod);

	boolean removeById(ProductDto pid);

}
