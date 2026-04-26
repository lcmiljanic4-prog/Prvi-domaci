package com.example.demo.model;

import jakarta.persistence.*;

@Entity
public class License {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String number;

    @OneToOne
    @JoinColumn(name = "agent_id")
    private Agent agent;

    public Long getId() {
        return id;
    }

    public String getNumber() {
        return number;
    }

    public Agent getAgent() {
        return agent;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setNumber(String number) {
        this.number = number;
    }

    public void setAgent(Agent agent) {
        this.agent = agent;
    }
}