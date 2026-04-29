package com.example.demo.model;

import jakarta.persistence.*;
import java.util.List;

@Entity
public class Client {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    @ManyToMany
    private List<Property> properties;

    @OneToMany(mappedBy = "client", cascade = CascadeType.ALL)
    private List<TimeZoneInfo> timeZones;

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public List<Property> getProperties() {
        return properties;
    }

    public List<TimeZoneInfo> getTimeZones() {
        return timeZones;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setProperties(List<Property> properties) {
        this.properties = properties;
    }

    public void setTimeZones(List<TimeZoneInfo> timeZones) {
        this.timeZones = timeZones;
    }
}