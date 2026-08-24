package com.aks.ecomm.api;

import com.aks.ecomm.product.Product;
import com.aks.ecomm.product.ProductService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @GetMapping("/api/public/product")
    public Iterable<Product> getProducts() {
        return productService.getAllProducts();
    }

    @GetMapping("/api/public/product/{id}")
    public Product getProduct(@PathVariable long id) {
        return productService.getProductById(id);
    }

    @PostMapping("/api/admin/product")
    public Product createProduct(@Valid @RequestBody Product product) {
        return productService.createProduct(product);
    }

    @PutMapping("/api/admin/product/{id}")
    public Product updateProduct(@PathVariable long id, @Valid @RequestBody Product product) {
        return productService.updateProduct(id, product);
    }

    @DeleteMapping("/api/admin/product/{id}")
    public Product deleteProduct(@PathVariable long id) {
        return productService.deleteProduct(id);
    }
}
