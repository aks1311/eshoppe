package com.aks.ecomm.category;

import com.aks.ecomm.ResourceNotFoundException;
import java.util.stream.StreamSupport;
import lombok.extern.slf4j.Slf4j;
import org.springframework.retry.annotation.Backoff;
import org.springframework.retry.annotation.Retryable;
import org.springframework.stereotype.Service;

@Slf4j
@Service
public class CategoryServiceImpl implements CategoryService {

  private final CategoryMapper categoryMapper;
  private final CategoryRepository categoryRepository;

  public CategoryServiceImpl(CategoryRepository categoryRepository, CategoryMapper categoryMapper) {
    this.categoryMapper = categoryMapper;
    this.categoryRepository = categoryRepository;
  }

  @Override
  @Retryable(
      retryFor = {Exception.class},
      maxAttempts = 3,
      backoff = @Backoff(delay = 2000, multiplier = 2))
  public Iterable<CategoryDto> getAllCategories() {
    return StreamSupport.stream(categoryRepository.findAll().spliterator(), false)
        .map(categoryMapper::toDto)
        .toList();
  }

  @Override
  public CategoryDto getCategoryById(long id) {
    return categoryMapper.toDto(
        categoryRepository
            .findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Category not found with id " + id)));
  }

  @Override
  public CategoryDto createCategory(CategoryDto category) {
    return categoryMapper.toDto(categoryRepository.save(categoryMapper.toEntity(category)));
  }

  @Override
  public CategoryDto updateCategory(long id, CategoryDto category) {
    Category oldCategory =
        categoryRepository
            .findById(id)
            .orElseThrow(
                () -> new ResourceNotFoundException("No category found with this id " + id));
    oldCategory.setName(category.name());
    return categoryMapper.toDto(categoryRepository.save(oldCategory));
  }

  @Override
  public CategoryDto deleteCategory(long id) {
    Category category =
        categoryRepository
            .findById(id)
            .orElseThrow(
                () -> new ResourceNotFoundException("No category found with this id " + id));
    categoryRepository.deleteById(id);
    return categoryMapper.toDto(category);
  }
}
