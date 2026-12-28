package com.shopcart.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name = "product")
public class Product {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "pid")
	private Integer pId;

	@Column(name = "p_name", nullable = false)
	private String pName;

	@Column(name = "price", nullable = false)
	private BigDecimal pPrice;

	@Column(name = "quantity", nullable = false)
	private Integer pQuantity;

	@Column(name = "image")
	private String pImage;

	public Product() {
	}

	public Integer getPId() {
		return pId;
	}

	public void setPId(Integer pId) {
		this.pId = pId;
	}

	public String getPName() {
		return pName;
	}

	public void setPName(String pName) {
		this.pName = pName;
	}

	public BigDecimal getPPrice() {
		return pPrice;
	}

	public void setPPrice(BigDecimal pPrice) {
		this.pPrice = pPrice;
	}

	public Integer getPQuantity() {
		return pQuantity;
	}

	public void setPQuantity(Integer pQuantity) {
		this.pQuantity = pQuantity;
	}

	public String getPImage() {
		return pImage;
	}

	public void setPImage(String pImage) {
		this.pImage = pImage;
	}
}