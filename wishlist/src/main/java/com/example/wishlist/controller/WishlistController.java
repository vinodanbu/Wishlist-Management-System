package com.example.wishlist.controller;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.wishlist.entity.Wlist;
import com.example.wishlist.service.WishlistService;

@RestController
@RequestMapping("/service")
public class WishlistController {
	@Autowired
	WishlistService service; 
	@PostMapping("/add")
	public ResponseEntity<Map<String,Object>> addWishlist(@RequestBody Wlist wl){
		Map<String,Object> res=service.addWishlist(wl);
		if(res.containsKey("message"))
			return new ResponseEntity(res,HttpStatus.BAD_REQUEST);
		return new ResponseEntity(res,HttpStatus.ACCEPTED);
		
	}
	 

}
