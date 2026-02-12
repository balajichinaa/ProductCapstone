package com.example.productcapstone.controller;

import com.example.productcapstone.dtos.ProductResponseDTO;
import com.example.productcapstone.models.Product;
import com.example.productcapstone.services.FakeStoreProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ProductController {

    FakeStoreProductService fakeStoreProductService;

    public ProductController(FakeStoreProductService fakeStoreProductService) {
        this.fakeStoreProductService = fakeStoreProductService;
    }

    @GetMapping("/productsDummy/{id}")
    public ProductResponseDTO getProductByIdDummy(@PathVariable Long id){
        ProductResponseDTO productResponseDTO = new ProductResponseDTO();
        productResponseDTO.setId(id);
        productResponseDTO.setName("Product " + id);
        productResponseDTO.setDescription("Product description");
        productResponseDTO.setPrice(11.23);

        return productResponseDTO;
    }

    @GetMapping("/products/{id}")
    public ResponseEntity<ProductResponseDTO> getProductById(@PathVariable Long id){
    Product product = fakeStoreProductService.getProductById(id);
        ProductResponseDTO productResponseDTO = ProductResponseDTO.from(product);
        ResponseEntity responseEntity = new ResponseEntity<>(productResponseDTO, HttpStatus.FORBIDDEN);

        return responseEntity;
    }
}
