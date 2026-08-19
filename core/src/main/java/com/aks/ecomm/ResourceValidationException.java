package com.aks.ecomm;

import java.util.List;

import lombok.Getter;

@Getter
public class ResourceValidationException extends RuntimeException {
    private final List<String> errors;

    public ResourceValidationException(String message, List<String> errors) {
        super(message);
        this.errors = errors;
    }
}
