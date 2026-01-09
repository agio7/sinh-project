package com.ecommerce.controller;

import com.ecommerce.model.CartItem;
import com.ecommerce.model.Order;
import com.ecommerce.model.OrderItem;
import com.ecommerce.model.Product;
import com.ecommerce.service.CartService;
import com.ecommerce.service.CategoryService;
import com.ecommerce.service.OrderService;
import com.ecommerce.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Controller
@RequestMapping("/orders")
@RequiredArgsConstructor
public class OrderController {
    
    private final OrderService orderService;
    private final CartService cartService;
    private final ProductService productService;
    private final CategoryService categoryService;
    
    @GetMapping("/checkout")
    public String checkout(Model model) {
        if (cartService.getCartItems().isEmpty()) {
            return "redirect:/cart";
        }
        
        model.addAttribute("cartItems", cartService.getCartItems());
        model.addAttribute("cartTotal", cartService.getCartTotal());
        model.addAttribute("categories", categoryService.getAllCategories());
        model.addAttribute("cartItemCount", cartService.getCartItemCount());
        model.addAttribute("order", new Order());
        return "checkout";
    }
    
    @PostMapping("/create")
    public String createOrder(@ModelAttribute Order order) {
        if (cartService.getCartItems().isEmpty()) {
            return "redirect:/cart";
        }
        
        // Set order details
        order.setTotalAmount(cartService.getCartTotal());
        
        // Create order items from cart
        List<OrderItem> orderItems = new ArrayList<>();
        for (CartItem cartItem : cartService.getCartItems()) {
            Product product = productService.getProductById(cartItem.getProductId());
            if (product != null) {
                OrderItem orderItem = new OrderItem();
                orderItem.setProduct(product);
                orderItem.setQuantity(cartItem.getQuantity());
                orderItem.setPrice(cartItem.getPrice());
                orderItem.setSubtotal(cartItem.getSubtotal());
                orderItems.add(orderItem);
            }
        }
        order.setOrderItems(orderItems);
        
        // Save order
        Order savedOrder = orderService.createOrder(order);
        
        // Clear cart
        cartService.clearCart();
        
        return "redirect:/orders/confirmation/" + savedOrder.getId();
    }
    
    @GetMapping("/confirmation/{orderId}")
    public String orderConfirmation(@PathVariable Long orderId, Model model) {
        Order order = orderService.getOrderById(orderId);
        model.addAttribute("order", order);
        model.addAttribute("categories", categoryService.getAllCategories());
        model.addAttribute("cartItemCount", cartService.getCartItemCount());
        return "order-confirmation";
    }
}
