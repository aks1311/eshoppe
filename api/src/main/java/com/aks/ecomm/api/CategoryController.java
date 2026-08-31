package com.aks.ecomm.api;

import com.aks.ecomm.category.CategoryDto;
import com.aks.ecomm.category.CategoryService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class CategoryController {

  private final CategoryService categoryService;

  public CategoryController(CategoryService categoryService) {
    this.categoryService = categoryService;
  }

  @GetMapping("/public/category")
  public Iterable<CategoryDto> getCategories() {
    return categoryService.getAllCategories();
  }

  @GetMapping("/public/category/{id}")
  public CategoryDto getCategory(@PathVariable long id) {
    return categoryService.getCategoryById(id);
  }

  @PostMapping("/admin/category")
  public CategoryDto createCategory(@Valid @RequestBody CategoryDto category) {
    return categoryService.createCategory(category);
  }

  @PutMapping("/admin/category/{id}")
  public CategoryDto updateCategory(
      @PathVariable long id, @Valid @RequestBody CategoryDto category) {
    return categoryService.updateCategory(id, category);
  }

  @DeleteMapping("/admin/category/{id}")
  public CategoryDto deleteCategory(@PathVariable long id) {
    return categoryService.deleteCategory(id);
  }
}
