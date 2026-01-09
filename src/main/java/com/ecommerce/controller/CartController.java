package com.ecommerce.controller;

import com.ecommerce.model.CartItem;
import com.ecommerce.model.Product;
import com.ecommerce.service.CartService;
import com.ecommerce.service.CategoryService;
import com.ecommerce.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/cart")
@RequiredArgsConstructor
public class CartController {
    
    private final CartService cartService;
    private final ProductService productService;
    private final CategoryService categoryService;
    
    @GetMapping
    public String viewCart(Model model) {
        model.addAttribute("cartItems", cartService.getCartItems());
        model.addAttribute("cartTotal", cartService.getCartTotal());
        model.addAttribute("categories", categoryService.getAllCategories());
        model.addAttribute("cartItemCount", cartService.getCartItemCount());
        return "cart";
    }
    
    @PostMapping("/add")
    public String addToCart(@RequestParam Long productId, 
                           @RequestParam(defaultValue = "1") Integer quantity) {
        Product product = productService.getProductById(productId);
        if (product != null && product.getStockQuantity() >= quantity) {
            CartItem cartItem = new CartItem();
            cartItem.setProductId(product.getId());
            cartItem.setProductName(product.getName());
            cartItem.setPrice(product.getPrice());
            cartItem.setQuantity(quantity);
            cartItem.setImageUrl(product.getImageUrl());
            
            cartService.addToCart(cartItem);
        }
        return "redirect:/cart";
    }
    
    @PostMapping("/update")
    public String updateCart(@RequestParam Long productId, 
                            @RequestParam Integer quantity) {
        if (quantity > 0) {
            cartService.updateQuantity(productId, quantity);
        } else {
            cartService.removeFromCart(productId);
        }
        return "redirect:/cart";
    }
    
    @PostMapping("/remove")
    public String removeFromCart(@RequestParam Long productId) {
        cartService.removeFromCart(productId);
        return "redirect:/cart";
    }
}
