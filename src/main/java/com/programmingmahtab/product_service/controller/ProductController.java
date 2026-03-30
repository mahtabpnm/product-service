package com.programmingmahtab.product_service.controller;
import com.programmingmahtab.product_service.dto.ProductRequest;
import com.programmingmahtab.product_service.dto.ProductResponse;
import com.programmingmahtab.product_service.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequiredArgsConstructor// this is for injecting
@RequestMapping("/api/products")
public class ProductController {

    // inject product service here
    private final ProductService productService;


    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public void createProduct(@RequestBody ProductRequest productRequest){
        productService.createProduct(productRequest); // calling productservice which endpoint to create product
    }

    // in the end we are going to create another endpoint which is responsse
    // to create end point and get all product endpoint
    @GetMapping
    @ResponseStatus(HttpStatus.OK)
    public List<ProductResponse> getAllProducts() {
      return  productService.getAllProducts();
    }

}
