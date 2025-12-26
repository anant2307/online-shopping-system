package com.shopping.checkout.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.shopping.checkout.entity.Order;
import com.shopping.checkout.service.CheckoutService;

@RestController
@RequestMapping("/checkout")
public class CheckoutController {

    @Autowired
    private CheckoutService service;

    @PostMapping("/{userId}")
    public Order checkout(
            @PathVariable Long userId,
            @RequestParam String paymentMethod) {

        return service.checkout(userId, paymentMethod);
    }
}

