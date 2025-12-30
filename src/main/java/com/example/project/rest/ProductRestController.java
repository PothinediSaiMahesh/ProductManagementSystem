package com.example.project.rest;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.project.entity.Product;
import com.example.project.service.ProductService;
import com.example.project.servicimpl.ProductNotFoundException1;

@RestController
@RequestMapping("/product")
public class ProductRestController {
	
	@Autowired
	private ProductService service;
	
	//post Mapping  save Product
	@PostMapping("/save")
	public ResponseEntity<String> createProduct(@RequestBody Product p){
		Integer id  = service.saveProduct(p);
		String body = "product"+id+"created";
		
		return new ResponseEntity<>(body,HttpStatus.CREATED);
		
	}
	//get Mapping GetAllProducts
	@GetMapping("/all")
	public ResponseEntity<List<Product>> getAllProducts(){
		
		List<Product> list = service.getAllProducts();
		return new ResponseEntity<List<Product>>(list,HttpStatus.OK);
		
	}
	//getOneProduct   
	@GetMapping("/one/{id}")
	public ResponseEntity<?> getOneProduct(@PathVariable Integer id){
		
		ResponseEntity<?> response = null;
		
		try {
			Product product = service.getOneProduct(id);
			response = new ResponseEntity<Product>(HttpStatus.OK);
		}catch(ProductNotFoundException1 e) {
			e.printStackTrace();
		response = new ResponseEntity<String>(e.getMessage(),HttpStatus.INTERNAL_SERVER_ERROR);
		}
		
		
		return response;
		
	}
	
	//Delete Product
	@DeleteMapping("/remove/{id}")
	public ResponseEntity<String> deleteProduct(@PathVariable Integer id){
		
		ResponseEntity<String> response = null;
		try {
		service.deleteProduct(id);
		response = new ResponseEntity<String>(id+" not exists",HttpStatus.OK);
		}catch(ProductNotFoundException1 e) {
			e.printStackTrace();
			response = new ResponseEntity<String>(e.getMessage(),HttpStatus.INTERNAL_SERVER_ERROR);
		}
		
		
		
		return response;
		
	}
	//update Product
	@PutMapping("/update")
	public ResponseEntity<String> updateProduct(@RequestBody Product product){
		
		ResponseEntity<String> response = null;
		try {
		service.updateProduct(product);
		response = new ResponseEntity<String>("Product'"+product.getProdId()+"'updates Successfully",HttpStatus.OK);
		}catch(ProductNotFoundException1 e) {
			e.printStackTrace();
			response = new ResponseEntity<String> (e.getMessage(),HttpStatus.NOT_FOUND);
		}
		return response;
		
	}
	
	
	

}
