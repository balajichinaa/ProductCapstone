package com.example.productcapstone.dtos;

import com.example.productcapstone.models.Category;
import com.example.productcapstone.models.Product;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class FakeStoreProductDto
{
    private Long id;
    private String title;
    private String description;
    private String category;
    private String image ;
    private double price;

    public Product toProduct()
    {
        Product product = new Product();
        product.setId(id);
        product.setName(title);
        product.setDescription(description);
        Category category = new Category();
        category.setId(1);
        category.setName("Fake Store Category");
        product.setCategory(category);
        product.setPrice(price);
        return product;
    }

}

