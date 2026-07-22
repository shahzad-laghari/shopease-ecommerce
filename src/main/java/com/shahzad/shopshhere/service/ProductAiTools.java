package com.shahzad.shopshhere.service;

import com.shahzad.shopshhere.dto.ProductDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ProductAiTools {

    private final ProductService productService;
    private final CategoryService categoryService;

    @Tool(description = "Search for products by name or keyword. Use this when the customer describes what they're looking for.")
    public String searchProducts(String keyword) {
        var results = productService.searchProducts(keyword, org.springframework.data.domain.PageRequest.of(0, 5));

        if (results.isEmpty()) {
            return "No products found matching: " + keyword;
        }

        return results.getContent().stream()
                .map(p -> String.format("- %s (Rs. %.0f) in %s category [id:%d]",
                        p.getName(), p.getPrice(), p.getCategoryName(), p.getId()))
                .collect(Collectors.joining("\n"));
    }

    @Tool(description = "Get all available product categories in the store.")
    public String getAllCategories() {
        List<String> names = categoryService.getAllCategories()
                .stream()
                .map(c -> c.getName())
                .collect(Collectors.toList());
        return String.join(", ", names);
    }

    @Tool(description = "Get products belonging to a specific category by category id.")
    public String getProductsByCategory(Long categoryId) {
        List<ProductDTO> products = productService.getProductsByCategory(categoryId);
        if (products.isEmpty()) {
            return "No products found in this category.";
        }
        return products.stream()
                .map(p -> String.format("- %s (Rs. %.0f) [id:%d]", p.getName(), p.getPrice(), p.getId()))
                .collect(Collectors.joining("\n"));
    }
}