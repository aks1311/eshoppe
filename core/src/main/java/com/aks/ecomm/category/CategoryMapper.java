package com.aks.ecomm.category;

import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface CategoryMapper {
  CategoryDto toDto(Category category);

  Category toEntity(CategoryDto category);
}
