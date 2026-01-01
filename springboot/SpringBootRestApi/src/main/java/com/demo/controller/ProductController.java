package com.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.demo.dto.ProductDto;
import com.demo.service.ProductService;

@RestController

public class ProductController {
	
	@Autowired
	
	private ProductService pservice;
	
	@GetMapping("/product")
	
	public ResponseEntity <List<ProductDto>> getAllProducts(){
		List<ProductDto> plist=pservice.getAllProducts();
		return ResponseEntity.ok(plist);
		
	}
	
	@GetMapping("/product/{pid}")
	public ResponseEntity<ProductDto> getById(@PathVariable int pid){
		ProductDto p=pservice.getById(pid);
		if(p!=null) {
			return ResponseEntity.ok(p);
			
		}else {
			return (ResponseEntity<ProductDto>) ResponseEntity.notFound();
		}
		
	}
	
	@PostMapping("/product/{pid}")
	public ResponseEntity<String> addProduct(@RequestBody ProductDto p){
		
		boolean status=pservice.addProduct(p);
		if(status) {
			return ResponseEntity.ok("data added successfully");
		}else {
			return ResponseEntity.ok("error occure");
		}
		
	}
	@PutMapping("/product/{pid}")
	public ResponseEntity<String> updateProduct(@RequestBody ProductDto p){
		boolean status=pservice.updateProduct(p);
		if(status) {
			return ResponseEntity.ok("Updated successfully");
		}else {
			return ResponseEntity.ok("Error Occured");
		}
	}
	
	@DeleteMapping("/product/{pid}")
	public ResponseEntity<String> deleteProduct(@PathVariable int pid){
		boolean status=pservice.deleteByProduct(pid);
		if(status) {
			return ResponseEntity.ok("Dleted Successfuly");
		}else {
			return ResponseEntity.ok("Error Occured");

		}
	}

}
