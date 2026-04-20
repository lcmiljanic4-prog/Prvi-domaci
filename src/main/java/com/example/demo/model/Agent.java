package com.example.demo.model;

import jakarta.persistence.*;

@Entity
public class Agent {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    @ManyToOne
    @JoinColumn(name = "agency_id")
    private Agency agency;

    public Agent() {}

    public Long getId() { return id; }
    public String getName() { return name; }
    public Agency getAgency() { return agency; }

    public void setId(Long id) { this.id = id; }
    public void setName(String name) { this.name = name; }
    public void setAgency(Agency agency) { this.agency = agency; }
}