package com.aks.ecomm;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.aks.ecomm.address.AddressService;
import com.aks.ecomm.address.AddressServiceImpl;
import com.aks.ecomm.cart.CartService;
import com.aks.ecomm.cart.CartServiceImpl;
import com.aks.ecomm.category.CategoryService;
import com.aks.ecomm.category.CategoryServiceImpl;
import com.aks.ecomm.order.OrderService;
import com.aks.ecomm.order.OrderServiceImpl;
import com.aks.ecomm.product.ProductService;
import com.aks.ecomm.product.ProductServiceImpl;
import com.aks.ecomm.role.RoleService;
import com.aks.ecomm.role.RoleServiceImpl;
import com.aks.ecomm.user.UserService;
import com.aks.ecomm.user.UserServiceImpl;

@Configuration
public class AppConfig {

    @Bean
    public CategoryService categoryService() {
        return new CategoryServiceImpl();
    }

    @Bean
    public UserService userService() {
        return new UserServiceImpl();
    }

    @Bean
    public RoleService roleService() {
        return new RoleServiceImpl();
    }

    @Bean
    public AddressService addressService() {
        return new AddressServiceImpl();
    }

    @Bean
    public ProductService productService() {
        return new ProductServiceImpl();
    }

    @Bean
    public OrderService orderService() {
        return new OrderServiceImpl();
    }

    @Bean
    public CartService cartService() {
        return new CartServiceImpl();
    }
}
