package com.example.demo.model;

import jakarta.persistence.*;
import java.util.List;

@Entity
public class Amenity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    @ManyToMany
    private List<Property> properties;

    public Long getId() { return id; }
    public String getName() { return name; }
    public List<Property> getProperties() { return properties; }

    public void setId(Long id) { this.id = id; }
    public void setName(String name) { this.name = name; }
    public void setProperties(List<Property> properties) { this.properties = properties; }
}