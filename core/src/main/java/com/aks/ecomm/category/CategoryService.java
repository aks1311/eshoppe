package com.aks.ecomm.category;

public interface CategoryService {

  CategoryDto getCategoryById(long id);

  CategoryDto createCategory(CategoryDto category);

  CategoryDto updateCategory(long id, CategoryDto category);

  CategoryDto deleteCategory(long id);

  // This library was added in spring 7.x. before this SpringRetry module had to
  // be used.
  // @Retryable(maxRetries = 5, delay = 1, jitter = 2, multiplier = 2, timeUnit =
  // TimeUnit.SECONDS, maxDelay = 10)
  Iterable<CategoryDto> getAllCategories();
}
