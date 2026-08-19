package com.aks.ecomm.category;

public interface CategoryService {

    Category getCategoryById(long id);

    Category createCategory(Category category);

    Category updateCategory(long id, Category category);

    Category deleteCategory(long id);

    Iterable<Category> getAllCategories();

}
