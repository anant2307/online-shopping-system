package com.shopping.checkout.client;

import java.util.List;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.shopping.checkout.dto.CartItemDTO;

@FeignClient(name = "cart-service")
public interface CartClient {

    @GetMapping("/cart/{userId}")
    List<CartItemDTO> getUserCart(@PathVariable Long userId);

    @DeleteMapping("/cart/clear/{userId}")
    void clearCart(@PathVariable Long userId);
}
