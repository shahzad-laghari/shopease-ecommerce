package com.shahzad.shopshhere.service;


import com.shahzad.shopshhere.dto.CartItemDTO;
import com.shahzad.shopshhere.dto.ProductDTO;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.*;


@Service
@RequiredArgsConstructor
public class CartService {

    private static final String CART_SESSION_KEY = "CART";

    private final ProductService productService;

    @SuppressWarnings("unchecked")
    private Map<Long, Integer> getCartMap(HttpSession session) {
        Map<Long, Integer> cart = (Map<Long, Integer>) session.getAttribute(CART_SESSION_KEY);
        if (cart == null) {
            cart = new LinkedHashMap<>();
            session.setAttribute(CART_SESSION_KEY, cart);
        }
        return cart;
    }

    public List<CartItemDTO> addToCart(HttpSession session, Long productId, int quantity) {
        Map<Long, Integer> cart = getCartMap(session);
        cart.merge(productId, quantity, Integer::sum);
        return getCartItems(session);
    }

    public List<CartItemDTO> updateQuantity(HttpSession session, Long productId, int quantity) {
        Map<Long, Integer> cart = getCartMap(session);
        if (quantity <= 0) {
            cart.remove(productId);
        } else {
            cart.put(productId, quantity);
        }
        return getCartItems(session);
    }

    public List<CartItemDTO> removeFromCart(HttpSession session, Long productId) {
        Map<Long, Integer> cart = getCartMap(session);
        cart.remove(productId);
        return getCartItems(session);
    }

    public List<CartItemDTO> getCartItems(HttpSession session) {
        Map<Long, Integer> cart = getCartMap(session);
        List<CartItemDTO> items = new ArrayList<>();

        for (Map.Entry<Long, Integer> entry : cart.entrySet()) {
            try {
                ProductDTO product = productService.getProductById(entry.getKey());
                double subtotal = product.getPrice() * entry.getValue();
                items.add(new CartItemDTO(
                        product.getId(),
                        product.getName(),
                        product.getImage(),
                        product.getPrice(),
                        entry.getValue(),
                        subtotal
                ));
            } catch (Exception ignored) {
                // product might have been deleted; skip it
            }
        }
        return items;
    }

    public double getCartTotal(HttpSession session) {
        return getCartItems(session).stream().mapToDouble(CartItemDTO::getSubtotal).sum();
    }

    public int getCartCount(HttpSession session) {
        return getCartMap(session).values().stream().mapToInt(Integer::intValue).sum();
    }

    public void clearCart(HttpSession session) {
        session.removeAttribute(CART_SESSION_KEY);
    }
}