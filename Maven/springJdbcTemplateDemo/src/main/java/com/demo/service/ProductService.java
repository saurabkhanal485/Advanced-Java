package com.demo.service;

import java.util.List;

import com.demo.beans.Product;

public interface ProductService {

	boolean addNewProduct();

	List<Product> getByCatId(int cid);

	List<Product> getAllProduct();

	Product getBypid(int pid);

	boolean getDeleteById(int pid);

	boolean modifyId(int pid, int qty, double price);

	List<Product> SortByPrice();

}
