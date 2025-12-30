package com.example.project.util;

import com.example.project.entity.Product;

public class ProductUtil {
	
	public static void calculate(Product p) {
		
		double cost = p.getProdCost();
		double gst = cost * 20/100.0;
		double disc = cost * 12/100.0;
		
		p.setProdGst(gst);
		p.setProdDisc(disc);
		
	}

}
