package com.example.demo.model;

import jakarta.persistence.*;

@Entity
public class Viewing {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String date;

    @ManyToOne
    @JoinColumn(name = "property_id")
    private Property property;

    public Viewing() {}

    public Long getId() { return id; }
    public String getDate() { return date; }
    public Property getProperty() { return property; }

    public void setId(Long id) { this.id = id; }
    public void setDate(String date) { this.date = date; }
    public void setProperty(Property property) { this.property = property; }
}