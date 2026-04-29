package com.example.demo.controller;

import com.example.demo.model.TimeZoneInfo;
import com.example.demo.service.PropertyService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TimeZoneController {

    private final PropertyService propertyService;

    public TimeZoneController(PropertyService propertyService) {
        this.propertyService = propertyService;
    }

    @GetMapping("/properties/getTimezoneByIP")
    public TimeZoneInfo getTimezoneByIP(@RequestParam Long userId) {
        return propertyService.getTimezoneByIP(userId);
    }
}