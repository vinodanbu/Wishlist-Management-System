package com.example.wishlist.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.wishlist.entity.Wishlist;
@Repository 

public interface WishlistRepository extends JpaRepository<Wishlist, Integer> {

}
