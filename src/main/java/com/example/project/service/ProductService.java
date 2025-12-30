package com.example.project.service;

import java.util.List;

import com.example.project.entity.Product;

public interface ProductService {
	
	Integer saveProduct(Product p);
	List<Product> getAllProducts();
	Product getOneProduct(Integer id);
	void updateProduct(Product p);
	void deleteProduct(Integer id);
	 
	

}
