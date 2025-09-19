package com.example.wishlist.service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

import com.example.wishlist.entity.Customer;
import com.example.wishlist.entity.Product;
import com.example.wishlist.entity.Wishlist;
import com.example.wishlist.entity.Wlist;
import com.example.wishlist.repository.CustomerRepository;
import com.example.wishlist.repository.ProductRepository;
import com.example.wishlist.repository.WishlistRepository;

@Service
public class WishlistService {
	
	@Autowired
	CustomerRepository cusrepo;
	@Autowired
	ProductRepository prorepo;
	@Autowired
	WishlistRepository wlrepo;
	public Map<String,Object> addWishlist(Wlist wl){
		HashMap<String,Object> res= new HashMap<>();
		if(wl.getCname()==null||wl.getPname()==null) {
			res.put("status", "failed");
			res.put("message", "customer name or product name is null value");
			return res;
		}
		List<Customer> dbcus = cusrepo.findByName(wl.getCname());
		if(dbcus.isEmpty()) {
			res.put("status", "failed");
			res.put("message", "customer name not in db");
			return res;
		}
		List<Product> dbpro = prorepo.findByName(wl.getPname());
		if(dbpro.isEmpty()) {
			res.put("status", "failed");
			res.put("message", "product name not in db");
			return res;
		}
		Wishlist w = new Wishlist();
		w.setCustid(dbcus.get(0));
		w.setProdid(dbpro.get(0));
		wlrepo.save(w);
		res.put("status", "success");
		res.put("report", "added in wishlist");
		return res;
	}

}
