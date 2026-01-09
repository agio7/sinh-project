package com.ecommerce.service;

import com.ecommerce.model.CartItem;
import org.springframework.stereotype.Service;
import org.springframework.web.context.annotation.SessionScope;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
@SessionScope
public class CartService {
    
    private final List<CartItem> cartItems = new ArrayList<>();
    
    public List<CartItem> getCartItems() {
        return cartItems;
    }
    
    public void addToCart(CartItem item) {
        Optional<CartItem> existingItem = cartItems.stream()
                .filter(ci -> ci.getProductId().equals(item.getProductId()))
                .findFirst();
        
        if (existingItem.isPresent()) {
            CartItem existing = existingItem.get();
            existing.setQuantity(existing.getQuantity() + item.getQuantity());
        } else {
            cartItems.add(item);
        }
    }
    
    public void updateQuantity(Long productId, Integer quantity) {
        cartItems.stream()
                .filter(ci -> ci.getProductId().equals(productId))
                .findFirst()
                .ifPresent(ci -> ci.setQuantity(quantity));
    }
    
    public void removeFromCart(Long productId) {
        cartItems.removeIf(ci -> ci.getProductId().equals(productId));
    }
    
    public void clearCart() {
        cartItems.clear();
    }
    
    public BigDecimal getCartTotal() {
        return cartItems.stream()
                .map(CartItem::getSubtotal)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }
    
    public int getCartItemCount() {
        return cartItems.stream()
                .mapToInt(CartItem::getQuantity)
                .sum();
    }
}
