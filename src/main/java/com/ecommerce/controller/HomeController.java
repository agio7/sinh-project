package com.ecommerce.controller;

import com.ecommerce.model.Product;
import com.ecommerce.service.CartService;
import com.ecommerce.service.CategoryService;
import com.ecommerce.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller
@RequiredArgsConstructor
public class HomeController {
    
    private final ProductService productService;
    private final CategoryService categoryService;
    private final CartService cartService;
    
    @GetMapping("/")
    public String home(@RequestParam(required = false) Long categoryId,
                      @RequestParam(required = false) String sort,
                      Model model) {
        List<Product> products = productService.filterAndSortProducts(categoryId, sort);
        model.addAttribute("products", products);
        model.addAttribute("categories", categoryService.getAllCategories());
        model.addAttribute("cartItemCount", cartService.getCartItemCount());
        model.addAttribute("selectedCategoryId", categoryId);
        model.addAttribute("currentSort", sort);
        return "index";
    }
    
    @GetMapping("/search")
    public String search(@RequestParam("keyword") String keyword, Model model) {
        List<Product> products = productService.searchProducts(keyword);
        model.addAttribute("products", products);
        model.addAttribute("categories", categoryService.getAllCategories());
        model.addAttribute("cartItemCount", cartService.getCartItemCount());
        model.addAttribute("keyword", keyword);
        return "index";
    }
}
