package com.shopping.cart.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.shopping.cart.model.CartItem;
import com.shopping.cart.repository.CartRepository;

@Service
public class CartService {

    @Autowired
    private CartRepository repo;

    public List<CartItem> getActiveCart(Long userId) {
        return repo.findByUserIdAndSavedForLaterFalse(userId);
    }

    public CartItem addItem(CartItem item) {
        return repo.save(item);
    }

    public void clearCart(Long userId) {
        repo.deleteAll(getActiveCart(userId));
    }
}

