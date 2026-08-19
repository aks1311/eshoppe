package com.aks.ecomm.category;

import java.util.ArrayList;
import java.util.List;

import com.aks.ecomm.product.Product;
import com.fasterxml.jackson.annotation.JsonManagedReference;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import lombok.ToString.Exclude;

@Data
@Entity
public class Category {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private long id;

    @NotBlank(message = "Category name is required")
    @Column(nullable = false)
    private String name;

    @OneToMany(mappedBy = "category")
    @Exclude
    @JsonManagedReference
    private List<Product> products = new ArrayList<>();
}
