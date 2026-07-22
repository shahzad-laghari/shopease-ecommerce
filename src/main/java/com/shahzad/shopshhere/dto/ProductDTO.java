package com.shahzad.shopshhere.dto;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ProductDTO {

    private Long id;
    private String name;
    private String description;
    private Double price;
    private Double discount;
    private Integer stock;
    private String image;
    private Long categoryId;
    private String categoryName;
}