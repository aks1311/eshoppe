package com.aks.ecomm.api;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import com.aks.ecomm.category.CategoryDto;
import com.aks.ecomm.category.CategoryService;
import com.aks.ecomm.security.SecurityConfig;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

@WebMvcTest(CategoryController.class)
@Import(SecurityConfig.class)
public class CategoryControllerTest {
  @Autowired private MockMvc mockMvc;
  @MockitoBean CategoryService categoryService;

  @Test
  void createCategoryAsNonAdmin_shouldFailUnauthorized() throws Exception {
    mockMvc
        .perform(post("/api/admin/category").contentType(MediaType.APPLICATION_JSON).content("{}"))
        .andExpect(status().isUnauthorized());
  }

  @Test
  @WithMockUser(roles = "ADMIN")
  void createCategoryAsAdmin_shouldSucceed() throws Exception {
    mockMvc
        .perform(
            post("/api/admin/category")
                .contentType(MediaType.APPLICATION_JSON)
                .content(
                    """
                      {"name": "Dummy Cat 4"}
                    """))
        .andExpect(status().isOk());
  }

  @Test
  @WithMockUser(roles = "USER")
  void createCategoryAsUser_shouldFailWithProhibited() throws Exception {
    mockMvc
        .perform(post("/api/admin/category").contentType(MediaType.APPLICATION_JSON).content("{}"))
        .andExpect(status().isForbidden());
  }

  @Test
  void updateCategoryAsNonAdmin_shouldFailUnauthorized() throws Exception {
    mockMvc
        .perform(put("/api/admin/category/1").contentType(MediaType.APPLICATION_JSON).content("{}"))
        .andExpect(status().isUnauthorized());
  }

  @Test
  @WithMockUser(roles = "ADMIN")
  void updateCategoryAsAdmin_shouldSucceed() throws Exception {
    mockMvc
        .perform(
            put("/api/admin/category/1")
                .contentType(MediaType.APPLICATION_JSON)
                .content(
                    """
                      {"name": "Dummy Cat 4"}
                    """))
        .andExpect(status().isOk());
  }

  @Test
  @WithMockUser(roles = "USER")
  void updateCategoryAsUser_shouldFailWithProhibited() throws Exception {
    mockMvc
        .perform(put("/api/admin/category/1").contentType(MediaType.APPLICATION_JSON).content("{}"))
        .andExpect(status().isForbidden());
  }

  @Test
  void deleteCategoryAsNonAdmin_shouldFailUnauthorized() throws Exception {
    mockMvc.perform(delete("/api/admin/category/1")).andExpect(status().isUnauthorized());
  }

  @Test
  @WithMockUser(roles = "ADMIN")
  void deleteCategoryAsAdmin_shouldSucceed() throws Exception {
    mockMvc.perform(delete("/api/admin/category/1")).andExpect(status().isOk());
  }

  @Test
  @WithMockUser(roles = "USER")
  void deleteCategoryAsUser_shouldFailWithProhibited() throws Exception {
    mockMvc.perform(delete("/api/admin/category")).andExpect(status().isForbidden());
  }

  @Test
  void getCategories_shouldReturnList() throws Exception {
    var categories = List.of(new CategoryDto(1L, "Electronics"), new CategoryDto(2L, "Books"));
    when(categoryService.getAllCategories()).thenReturn(categories);

    mockMvc
        .perform(get("/api/public/category"))
        .andExpect(status().isOk())
        .andExpect(jsonPath("$[0].id").value(1))
        .andExpect(jsonPath("$[0].name").value("Electronics"))
        .andExpect(jsonPath("$[1].id").value(2))
        .andExpect(jsonPath("$[1].name").value("Books"));
  }

  @Test
  void getCategory_shouldReturnCategory() throws Exception {
    var category = new CategoryDto(1L, "Electronics");
    when(categoryService.getCategoryById(1L)).thenReturn(category);

    mockMvc
        .perform(get("/api/public/category/1"))
        .andExpect(status().isOk())
        .andExpect(jsonPath("$.id").value(1))
        .andExpect(jsonPath("$.name").value("Electronics"));
  }
}
