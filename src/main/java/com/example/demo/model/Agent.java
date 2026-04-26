package com.example.demo.model;

import jakarta.persistence.*;
import java.util.List;

@Entity
public class Agent {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String email;
    private String phone;

    @ManyToOne
    private Agency agency;

    @OneToMany(mappedBy = "agent", fetch = FetchType.LAZY)
    private List<Property> properties;

    @OneToOne(mappedBy = "agent", cascade = CascadeType.ALL)
    private License license;

    public Long getId() { return id; }
    public String getName() { return name; }
    public String getEmail() { return email; }
    public String getPhone() { return phone; }
    public Agency getAgency() { return agency; }
    public List<Property> getProperties() { return properties; }
    public License getLicense() { return license; }

    public void setId(Long id) { this.id = id; }
    public void setName(String name) { this.name = name; }
    public void setEmail(String email) { this.email = email; }
    public void setPhone(String phone) { this.phone = phone; }
    public void setAgency(Agency agency) { this.agency = agency; }
    public void setProperties(List<Property> properties) { this.properties = properties; }
    public void setLicense(License license) { this.license = license; }
}