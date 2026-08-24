package com.aks.ecomm.health;

import org.springframework.boot.health.contributor.AbstractHealthIndicator;
import org.springframework.boot.health.contributor.Health.Builder;
import org.springframework.stereotype.Component;

import com.aks.ecomm.category.CategoryService;

@Component
public class ApiHealthIndicator extends AbstractHealthIndicator {

    private final CategoryService categoryService;

    public ApiHealthIndicator(CategoryService categoryService) {
        this.categoryService = categoryService;
    }

    @Override
    protected void doHealthCheck(Builder builder) throws Exception {
        try {
            categoryService.getAllCategories();
            builder.up().withDetail("Database", "Available").build();
        } catch (Exception exception) {
            builder.down().withDetail("Database", "Not Available").build();
        }
    }

}
