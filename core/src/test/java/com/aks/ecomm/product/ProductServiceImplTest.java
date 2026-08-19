package com.aks.ecomm.product;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

import com.aks.ecomm.ResourceNotFoundException;
import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class ProductServiceImplTest {

    @Mock
    private ProductRepository productRepository;

    @InjectMocks
    private ProductServiceImpl productService;

    private Product product;

    @BeforeEach
    void setUp() {
        product = new Product();
        product.setId(1L);
        product.setName("Laptop");
        product.setDescription("Gaming laptop");
        product.setPrice(1299.99);
    }

    @Test
    void shouldGetAllProducts() {
        Product product2 = new Product();
        product2.setId(2L);
        product2.setName("Mouse");
        product2.setPrice(29.99);

        when(productRepository.findAll()).thenReturn(List.of(product, product2));

        Iterable<Product> result = productService.getAllProducts();

        assertNotNull(result);
        assertEquals(2, ((List<?>) result).size());
        verify(productRepository, times(1)).findAll();
    }

    @Test
    void shouldReturnEmptyListWhenNoProductsExist() {
        when(productRepository.findAll()).thenReturn(List.of());

        Iterable<Product> result = productService.getAllProducts();

        assertNotNull(result);
        assertTrue(((List<?>) result).isEmpty());
        verify(productRepository, times(1)).findAll();
    }

    @Test
    void shouldGetProductById() {
        when(productRepository.findById(1L)).thenReturn(Optional.of(product));

        Product result = productService.getProductById(1L);

        assertNotNull(result);
        assertEquals(1L, result.getId());
        assertEquals("Laptop", result.getName());
        assertEquals(1299.99, result.getPrice());
        verify(productRepository, times(1)).findById(1L);
    }

    @Test
    void shouldThrowExceptionWhenProductNotFoundById() {
        when(productRepository.findById(99L)).thenReturn(Optional.empty());

        ResourceNotFoundException exception = assertThrows(ResourceNotFoundException.class,
                () -> productService.getProductById(99L));

        assertEquals("Product not found with id 99", exception.getMessage());
        verify(productRepository, times(1)).findById(99L);
    }

    @Test
    void shouldCreateProduct() {
        Product newProduct = new Product();
        newProduct.setName("Keyboard");
        newProduct.setPrice(79.99);

        Product savedProduct = new Product();
        savedProduct.setId(3L);
        savedProduct.setName("Keyboard");
        savedProduct.setPrice(79.99);

        when(productRepository.save(any(Product.class))).thenReturn(savedProduct);

        Product result = productService.createProduct(newProduct);

        assertNotNull(result);
        assertEquals(3L, result.getId());
        assertEquals("Keyboard", result.getName());
        verify(productRepository, times(1)).save(newProduct);
    }

    @Test
    void shouldUpdateProduct() {
        Product updatedProduct = new Product();
        updatedProduct.setName("Laptop Pro");
        updatedProduct.setPrice(1999.99);

        Product savedProduct = new Product();
        savedProduct.setId(1L);
        savedProduct.setName("Laptop Pro");
        savedProduct.setPrice(1999.99);

        when(productRepository.save(any(Product.class))).thenReturn(savedProduct);

        Product result = productService.updateProduct(1L, updatedProduct);

        assertNotNull(result);
        assertEquals(1L, result.getId());
        assertEquals("Laptop Pro", result.getName());
        verify(productRepository, times(1)).save(updatedProduct);
    }

    @Test
    void shouldDeleteProduct() {
        when(productRepository.findById(1L)).thenReturn(Optional.of(product));

        Product result = productService.deleteProduct(1L);

        assertNotNull(result);
        assertEquals(1L, result.getId());
        assertEquals("Laptop", result.getName());
        verify(productRepository, times(1)).findById(1L);
        verify(productRepository, times(1)).deleteById(1L);
    }

    @Test
    void shouldThrowExceptionWhenDeletingNonExistentProduct() {
        when(productRepository.findById(99L)).thenReturn(Optional.empty());

        ResourceNotFoundException exception = assertThrows(ResourceNotFoundException.class,
                () -> productService.deleteProduct(99L));

        assertEquals("No product found with this id 99", exception.getMessage());
        verify(productRepository, times(1)).findById(99L);
        verify(productRepository, never()).deleteById(anyLong());
    }
}
