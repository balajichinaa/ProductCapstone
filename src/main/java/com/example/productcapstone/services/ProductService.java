package com.example.productcapstone.services;

import com.example.productcapstone.models.Product;
import org.springframework.web.bind.annotation.PathVariable;

public interface ProductService {

    Product getProductById(@PathVariable Long id);
}
