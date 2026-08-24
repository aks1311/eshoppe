package com.aks.ecomm.category;

import java.util.concurrent.TimeUnit;

import org.springframework.resilience.annotation.Retryable;

public interface CategoryService {

    Category getCategoryById(long id);

    Category createCategory(Category category);

    Category updateCategory(long id, Category category);

    Category deleteCategory(long id);

    // This library was added in spring 7.x. before this SpringRetry module had to
    // be used.
    @Retryable(maxRetries = 5, delay = 1, jitter = 2, multiplier = 2, timeUnit = TimeUnit.SECONDS, maxDelay = 10)
    Iterable<Category> getAllCategories();
}
