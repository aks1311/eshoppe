package com.aks.ecomm.category;

import jakarta.validation.constraints.NotBlank;

public record CategoryDto(Long id, @NotBlank String name) {

  public CategoryDto(@NotBlank String name) {
    this(null, name);
  }
}
