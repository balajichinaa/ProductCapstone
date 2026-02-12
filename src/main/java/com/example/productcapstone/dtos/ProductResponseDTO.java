package com.example.productcapstone.dtos;

import com.example.productcapstone.models.Category;
import com.example.productcapstone.models.Product;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ProductResponseDTO {

    private long id;
    private String name;
    private double price;
    private String description;
    private String category;

    public static ProductResponseDTO from(Product product){
        ProductResponseDTO productResponseDTO = new ProductResponseDTO();
        productResponseDTO.setId(product.getId());
        productResponseDTO.setName(product.getName());
        productResponseDTO.setPrice(product.getPrice());
        productResponseDTO.setDescription(product.getDescription());
        productResponseDTO.setCategory(product.getCategory().getName());
        productResponseDTO.setPrice(productResponseDTO.price);
        return productResponseDTO;
    }
}
