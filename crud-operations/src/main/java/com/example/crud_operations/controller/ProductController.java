package com.example.crud_operations.controller;

import com.example.crud_operations.entity.Product;
import com.example.crud_operations.service.ProductService;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/api")
public class ProductController {
    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @PostMapping("/saveProduct")
    public Product saveProduct(@RequestBody Product product){
        return productService.saveProduct(product);
    }

    @GetMapping("/getProductList")
    public List<Product> getProductList(){
        return productService.getProductList();
    }

    @PutMapping("/updateProductById/{id}")
    public Product updateProductById(@RequestBody Product product, @PathVariable Long id){
        return productService.updateProductById(product, id);
    }

    @DeleteMapping("/deleteById/{id}")
    public String deleteById(@PathVariable Long id){
        return productService.deleteProductById(id);
    }
}