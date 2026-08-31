package com.aks.ecomm.health;

import com.aks.ecomm.category.CategoryService;
import org.springframework.boot.actuate.health.AbstractHealthIndicator;
import org.springframework.boot.actuate.health.Health.Builder;
import org.springframework.stereotype.Component;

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
