package com.shahzad.shopshhere.controller;


import com.shahzad.shopshhere.dto.CartItemDTO;
import com.shahzad.shopshhere.service.CartService;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/cart")
@RequiredArgsConstructor
public class CartController {

    private final CartService cartService;

    @PostMapping("/add")
    public Map<String, Object> addToCart(@RequestParam Long productId,
                                          @RequestParam(defaultValue = "1") int quantity,
                                          HttpSession session) {
        List<CartItemDTO> items = cartService.addToCart(session, productId, quantity);
        return buildResponse(items, session);
    }

    @PostMapping("/update")
    public Map<String, Object> updateQuantity(@RequestParam Long productId,
                                               @RequestParam int quantity,
                                               HttpSession session) {
        List<CartItemDTO> items = cartService.updateQuantity(session, productId, quantity);
        return buildResponse(items, session);
    }

    @PostMapping("/remove")
    public Map<String, Object> removeFromCart(@RequestParam Long productId, HttpSession session) {
        List<CartItemDTO> items = cartService.removeFromCart(session, productId);
        return buildResponse(items, session);
    }

    @GetMapping
    public Map<String, Object> getCart(HttpSession session) {
        return buildResponse(cartService.getCartItems(session), session);
    }

    private Map<String, Object> buildResponse(List<CartItemDTO> items, HttpSession session) {
        Map<String, Object> response = new HashMap<>();
        response.put("items", items);
        response.put("total", cartService.getCartTotal(session));
        response.put("count", cartService.getCartCount(session));
        return response;
    }
}