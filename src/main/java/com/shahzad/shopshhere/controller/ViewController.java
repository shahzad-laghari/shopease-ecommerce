package com.shahzad.shopshhere.controller;

import com.shahzad.shopshhere.service.CartService;
import com.shahzad.shopshhere.service.CategoryService;
import com.shahzad.shopshhere.service.ProductService;

import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.PathVariable;

@Controller
@RequiredArgsConstructor
public class ViewController {

    private final ProductService productService;
    private final CategoryService categoryService;

    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("latestProducts", productService.getLatestProducts());
        model.addAttribute("categories", categoryService.getAllCategories());
        return "home";
    }

    @GetMapping("/products")
    public String products(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(required = false) String keyword,
            @RequestParam(required = false) Long categoryId,
            Model model) {

        Pageable pageable = PageRequest.of(page, 12);
        var productPage = (keyword != null && !keyword.isBlank())
                ? productService.searchProducts(keyword, pageable)
                : (categoryId != null
                    ? new org.springframework.data.domain.PageImpl<>(productService.getProductsByCategory(categoryId))
                    : productService.getAllProducts(pageable));

        model.addAttribute("productPage", productPage);
        model.addAttribute("categories", categoryService.getAllCategories());
        model.addAttribute("keyword", keyword);
        model.addAttribute("selectedCategoryId", categoryId);
        return "products";
    }
    
    @GetMapping("/products/{id}")
    public String productDetail(@PathVariable Long id, Model model) {
        model.addAttribute("product", productService.getProductById(id));
        return "product-detail";
    }
    private final CartService cartService;
    
    @GetMapping("/cart")
    public String cartPage(Model model, HttpSession session) {
        model.addAttribute("cartItems", cartService.getCartItems(session));
        model.addAttribute("cartTotal", cartService.getCartTotal(session));
        return "cart";
    }
    
    @GetMapping("/admin")
    public String adminDashboard(Model model) {
        model.addAttribute("products", productService.getAllProducts(PageRequest.of(0, 100)).getContent());
        model.addAttribute("categories", categoryService.getAllCategories());
        return "admin";
    }

    @GetMapping("/admin/product/new")
    public String newProductForm(Model model) {
        model.addAttribute("categories", categoryService.getAllCategories());
        return "admin-product-form";
    }

    @GetMapping("/admin/product/edit/{id}")
    public String editProductForm(@PathVariable Long id, Model model) {
        model.addAttribute("product", productService.getProductById(id));
        model.addAttribute("categories", categoryService.getAllCategories());
        return "admin-product-form";
    }
    
    @GetMapping("/contact")
    public String contactPage() {
        return "contact";
    }
    @GetMapping("/categories")
    public String categoriesPage() {
        return "redirect:/products";
    }
}