package com.example.demo.service;

import com.example.demo.model.Property;
import com.example.demo.repository.PropertyRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PropertyService {

    private final PropertyRepository propertyRepository;

    public PropertyService(PropertyRepository propertyRepository) {
        this.propertyRepository = propertyRepository;
    }

    public Property save(Property property) {
        return propertyRepository.save(property);
    }

    public List<Property> findAll() {
        return propertyRepository.findAll();
    }

    public List<Property> findByTitle(String title) {
        return propertyRepository.findByTitle(title);
    }

    public List<Property> findByLocation(String location) {
        return propertyRepository.findByLocation(location);
    }

    public Property findById(Long id) {
        return propertyRepository.findById(id).orElse(null);
    }
}