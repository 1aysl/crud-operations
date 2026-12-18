package com.example.crud_operations.service;

import com.example.crud_operations.entity.Product;
import com.example.crud_operations.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {
    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    // create
    public Product saveProduct(Product product) {
        return productRepository.save(product);
    }

    // read
    public List<Product> getProductList(){
        return productRepository.findAll();
    }

    // update
    public Product updateProductById(Product product, Long id){
        Product updateProduct=productRepository.findById(id).orElse(null);

        assert updateProduct != null;
        updateProduct.setPrice(product.getPrice());

        productRepository.save(updateProduct);

        return updateProduct;
    }

    // delete
    public String deleteProductById(Long id){
        Product product=productRepository.findById(id).orElse(null);

        assert product != null;
        productRepository.delete(product);

        return "successfully deleted";
    }
}