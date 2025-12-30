package com.example.project.servicimpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.project.entity.Product;
import com.example.project.repo.ProductRepository;
import com.example.project.service.ProductService;
import com.example.project.util.ProductUtil;
@Service
public class ProductServiceImpl implements ProductService {
	
    @Autowired	
    private ProductRepository repo;
     

	@Override
	public Integer saveProduct(Product p) {
		
	    ProductUtil.calculate(p);
		
		return repo.save(p).getProdId();
	}

	@Override
	public List<Product> getAllProducts() {
		
		return repo.findAll();
	}

	@Override
	public Product getOneProduct(Integer id) {
		
		return repo.findById(id).orElseThrow(() -> new ProductNotFoundException1(id+"not exist"));
		
	}

	@Override
	public void updateProduct(Product p) {
	
		if(p.getProdId()!= null && repo.existsById(p.getProdId())) {
			
			ProductUtil.calculate(p);
			repo.save(p);
			
		}else {
			throw new ProductNotFoundException1(p.getProdId()+"not exist");
		}
		
	}

	@Override
	public void deleteProduct(Integer id) {
		repo.deleteById(id);
		
		
	}

}
