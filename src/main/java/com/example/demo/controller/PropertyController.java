package com.example.demo.controller;

import com.example.demo.model.Amenity;
import com.example.demo.model.Client;
import com.example.demo.model.Property;
import com.example.demo.model.TimeZoneInfo;
import com.example.demo.model.Viewing;
import com.example.demo.service.PropertyService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/properties")
public class PropertyController {

    private final PropertyService propertyService;

    public PropertyController(PropertyService propertyService) {
        this.propertyService = propertyService;
    }

    @PostMapping
    public Property create(@RequestBody Property property) {
        return propertyService.save(property);
    }

    @GetMapping
    public List<Property> getAll() {
        return propertyService.findAll();
    }

    @GetMapping("/title/{title}")
    public List<Property> findByTitle(@PathVariable String title) {
        return propertyService.findByTitle(title);
    }

    @GetMapping("/search")
    public List<Property> findByLocation(@RequestParam String location) {
        return propertyService.findByLocation(location);
    }

    @GetMapping("/{id}/viewings")
    public List<Viewing> getViewings(@PathVariable Long id) {
        return propertyService.findById(id).getViewings();
    }

    @GetMapping("/{id}/amenities")
    public List<Amenity> getAmenities(@PathVariable Long id) {
        return propertyService.findById(id).getAmenities();
    }

    @GetMapping("/{id}/clients")
    public List<Client> getClients(@PathVariable Long id) {
        return propertyService.findById(id).getClients();
    }

    @GetMapping("/timezone")
    public TimeZoneInfo getTimezoneByIP(@RequestParam Long userId) {
        return propertyService.getTimezoneByIP(userId);
    }
}



