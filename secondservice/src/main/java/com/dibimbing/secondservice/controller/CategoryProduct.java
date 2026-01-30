package com.dibimbing.secondservice.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/v1/category")
public class CategoryProduct {
    @GetMapping()
    public String getProducts() {
        return "List of category products";
    }
}
