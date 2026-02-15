package com.example.springdilab.controller;

import com.example.springdilab.service.StoreInfoService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class StoreController {

    private final StoreInfoService storeInfoService;

    public StoreController(StoreInfoService storeInfoService) {
        this.storeInfoService = storeInfoService;
    }

    @GetMapping("/store")
    public String getStoreInfo() {
        return storeInfoService.getStoreInfo();
    }
}