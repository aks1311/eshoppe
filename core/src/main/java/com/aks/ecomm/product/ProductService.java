package com.aks.ecomm.product;

public interface ProductService {

    Iterable<Product> getAllProducts();

    Product getProductById(long id);

    Product createProduct(Product product);

    Product updateProduct(long id, Product product);

    Product deleteProduct(long id);
}
