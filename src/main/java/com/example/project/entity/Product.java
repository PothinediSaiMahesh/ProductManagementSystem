package com.example.project.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Data	
@Table(name="Product")
public class Product {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name ="pid")
	private Integer prodId;
	@Column(name ="pcode")
	private String prodCode;
	@Column(name ="pcost")
	private Double prodCost;
	@Column(name ="pgst")
	private Double prodGst;
	@Column(name ="pdisc")
	private Double prodDisc;
	

}
