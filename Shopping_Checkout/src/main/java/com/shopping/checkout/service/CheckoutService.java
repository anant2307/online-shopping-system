package com.shopping.checkout.service;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.shopping.checkout.client.CartClient;
import com.shopping.checkout.dto.CartItemDTO;
import com.shopping.checkout.entity.Order;
import com.shopping.checkout.repository.OrderRepository;

@Service
public class CheckoutService {

    @Autowired
    private CartClient cartClient;

    @Autowired
    private OrderRepository repo;

    public Order checkout(Long userId, String paymentMethod) {

        List<CartItemDTO> cart = cartClient.getUserCart(userId);

        double total = cart.stream()
                .mapToDouble(i -> i.getPrice() * i.getQuantity())
                .sum();

        Order order = new Order();
        order.setUserId(userId);
        order.setPaymentMethod(paymentMethod);
        order.setTotal(total);
        order.setDeliveryDate(LocalDate.now().plusDays(3));

        Order saved = repo.save(order);

        cartClient.clearCart(userId);

        return saved;
    }
}

