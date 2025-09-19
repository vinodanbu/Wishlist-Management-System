package com.example.wishlist.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;

@Entity
public class Wishlist {
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private int id;
	@OneToOne(fetch=FetchType.EAGER)
	@JoinColumn(name="custid",referencedColumnName="id")
	private Customer custid;
	@OneToOne(fetch=FetchType.EAGER)
	@JoinColumn(name="prodid",referencedColumnName="id")
	private Product prodid;
	public int getId() {
		return id; 
	}
	public void setId(int id) {
		this.id = id;
	}
	public Customer getCustid() {
		return custid;
	}
	public void setCustid(Customer custid) {
		this.custid = custid;
	}
	public Product getProdid() {
		return prodid;
	}
	public void setProdid(Product prodid) {
		this.prodid = prodid;
	}

}
