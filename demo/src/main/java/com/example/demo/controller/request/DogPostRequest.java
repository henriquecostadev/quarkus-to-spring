package com.example.demo.controller.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class DogPostRequest {

    @Size(max = 20, message = "Name is too long. Must be <= 20 characters.")
    @NotBlank(message = "Name must be present.")
    private String name;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
