package com.programmingmahtab.product_service.service;

//this is service we need to add spring boot annotation

import  com.programmingmahtab.product_service.dto.ProductRequest;
import com.programmingmahtab.product_service.dto.ProductResponse;
import com.programmingmahtab.product_service.model.Product;
import com.programmingmahtab.product_service.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
// adding some logs
@Slf4j

public class ProductService {
    // new method to create product
    private final ProductRepository productRepository; // this is for injecting the repository to service class
    // now we need a constructor after line above

   /** public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }  instead of these we add lombok which is @RequiredArgsConstructor**/
    public void createProduct(ProductRequest productRequest){
        // logic to create product
        Product product = Product.builder()
                .name(productRequest.getName())
                .description(productRequest.getDescription())
                .price(productRequest.getPrice())
                .build(); // it will create the object of call product.
        // save product to database
        // we will use repository to save product to database

        productRepository.save(product);//product saved successfully
        log.info("Product {} is saved", product.getId());// which product is saved
    }
    
    public List<ProductResponse> getAllProducts() {
       //productRepository.findAll(); to find all products inside the data base
        // but we write like:
        List<Product> products = productRepository.findAll(); // mapping them

        return products.stream()
                .map(this::mapToProductResponse)
                .toList();
    }
    
    private ProductResponse mapToProductResponse(Product product){
        return ProductResponse.builder()
                .id(product.getId())
                .name(product.getName())
                .description(product.getDescription())
                .price(product.getPrice())
                .build();
    }

}
// now lets call this product method from controller
