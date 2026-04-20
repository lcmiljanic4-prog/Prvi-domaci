package com.example.demo.service;

import com.example.demo.model.Property;
import com.example.demo.repository.PropertyRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PropertyService {

    private final PropertyRepository repository;

    public PropertyService(PropertyRepository repository) {
        this.repository = repository;
    }

    public Property save(Property property) {
        return repository.save(property);
    }

    public List<Property> getAll() {
        return repository.findAll();
    }
}