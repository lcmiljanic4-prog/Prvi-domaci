package com.example.demo.model;

import jakarta.persistence.*;
import java.util.List;

@Entity
public class Property {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;
    private double price;

    @OneToOne
    @JoinColumn(name = "owner_id")
    private Owner owner;

    @ManyToOne
    @JoinColumn(name = "agent_id")
    private Agent agent;

    @OneToMany(mappedBy = "property", cascade = CascadeType.ALL)
    private List<Viewing> viewings;

    @ManyToMany
    @JoinTable(
            name = "property_amenity",
            joinColumns = @JoinColumn(name = "property_id"),
            inverseJoinColumns = @JoinColumn(name = "amenity_id")
    )
    private List<Amenity> amenities;

    @ManyToMany
    @JoinTable(
            name = "client_property",
            joinColumns = @JoinColumn(name = "property_id"),
            inverseJoinColumns = @JoinColumn(name = "client_id")
    )
    private List<Client> clients;

    public Long getId() { return id; }
    public String getTitle() { return title; }
    public double getPrice() { return price; }
    public Owner getOwner() { return owner; }
    public Agent getAgent() { return agent; }
    public List<Viewing> getViewings() { return viewings; }
    public List<Amenity> getAmenities() { return amenities; }
    public List<Client> getClients() { return clients; }

    public void setId(Long id) { this.id = id; }
    public void setTitle(String title) { this.title = title; }
    public void setPrice(double price) { this.price = price; }
    public void setOwner(Owner owner) { this.owner = owner; }
    public void setAgent(Agent agent) { this.agent = agent; }
    public void setViewings(List<Viewing> viewings) { this.viewings = viewings; }
    public void setAmenities(List<Amenity> amenities) { this.amenities = amenities; }
    public void setClients(List<Client> clients) { this.clients = clients; }
}