package com.aks.ecomm.category;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class CategoryServiceImplTest {

    @Mock
    private CategoryRepository categoryRepository;

    @InjectMocks
    private CategoryServiceImpl categoryService;

    private Category category;

    @BeforeEach
    void setUp() {
        category = new Category();
        category.setId(1L);
        category.setName("Electronics");
    }

    @Test
    void shouldGetAllCategories() {
        Category category2 = new Category();
        category2.setId(2L);
        category2.setName("Books");

        when(categoryRepository.findAll()).thenReturn(List.of(category, category2));

        Iterable<Category> result = categoryService.getAllCategories();

        assertNotNull(result);
        assertEquals(2, ((List<?>) result).size());
        verify(categoryRepository, times(1)).findAll();
    }

    @Test
    void shouldReturnEmptyListWhenNoCategoriesExist() {
        when(categoryRepository.findAll()).thenReturn(List.of());

        Iterable<Category> result = categoryService.getAllCategories();

        assertNotNull(result);
        assertTrue(((List<?>) result).isEmpty());
        verify(categoryRepository, times(1)).findAll();
    }

    @Test
    void shouldGetCategoryById() {
        when(categoryRepository.findById(1L)).thenReturn(Optional.of(category));

        Category result = categoryService.getCategoryById(1L);

        assertNotNull(result);
        assertEquals(1L, result.getId());
        assertEquals("Electronics", result.getName());
        verify(categoryRepository, times(1)).findById(1L);
    }

    @Test
    void shouldThrowExceptionWhenCategoryNotFoundById() {
        when(categoryRepository.findById(99L)).thenReturn(Optional.empty());

        RuntimeException exception = assertThrows(RuntimeException.class,
                () -> categoryService.getCategoryById(99L));

        assertEquals("Category not found with id 99", exception.getMessage());
        verify(categoryRepository, times(1)).findById(99L);
    }

    @Test
    void shouldCreateCategory() {
        Category newCategory = new Category();
        newCategory.setName("Toys");

        Category savedCategory = new Category();
        savedCategory.setId(3L);
        savedCategory.setName("Toys");

        when(categoryRepository.save(any(Category.class))).thenReturn(savedCategory);

        Category result = categoryService.createCategory(newCategory);

        assertNotNull(result);
        assertEquals(3L, result.getId());
        assertEquals("Toys", result.getName());
        verify(categoryRepository, times(1)).save(newCategory);
    }

    @Test
    void shouldUpdateCategory() {
        Category updatedCategory = new Category();
        updatedCategory.setName("Home & Garden");

        Category savedCategory = new Category();
        savedCategory.setId(1L);
        savedCategory.setName("Home & Garden");

        when(categoryRepository.save(any(Category.class))).thenReturn(savedCategory);

        Category result = categoryService.updateCategory(1L, updatedCategory);

        assertNotNull(result);
        assertEquals(1L, result.getId());
        assertEquals("Home & Garden", result.getName());
        verify(categoryRepository, times(1)).save(updatedCategory);
    }

    @Test
    void shouldDeleteCategory() {
        when(categoryRepository.findById(1L)).thenReturn(Optional.of(category));

        Category result = categoryService.deleteCategory(1L);

        assertNotNull(result);
        assertEquals(1L, result.getId());
        assertEquals("Electronics", result.getName());
        verify(categoryRepository, times(1)).findById(1L);
        verify(categoryRepository, times(1)).deleteById(1L);
    }

    @Test
    void shouldThrowExceptionWhenDeletingNonExistentCategory() {
        when(categoryRepository.findById(99L)).thenReturn(Optional.empty());

        RuntimeException exception = assertThrows(RuntimeException.class,
                () -> categoryService.deleteCategory(99L));

        assertEquals("No category found with this id 99", exception.getMessage());
        verify(categoryRepository, times(1)).findById(99L);
        verify(categoryRepository, never()).deleteById(anyLong());
    }
}
