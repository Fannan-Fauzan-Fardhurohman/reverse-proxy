package com.dibimbing.thirdservice.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/v1/prices")
public class PriceController {

    @GetMapping
    public String getPrices() {
        return "List of prices";
    }
}