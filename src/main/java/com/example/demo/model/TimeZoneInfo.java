package com.example.demo.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;

@Entity
public class TimeZoneInfo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String timeZone;

    @JsonProperty("dateTime")
    @Column(name = "current_time_value")
    private String currentTime;

    private String date;
    private String time;
    private String dayOfWeek;

    @ManyToOne
    private Client client;

    public Long getId() { return id; }
    public String getTimeZone() { return timeZone; }
    public String getCurrentTime() { return currentTime; }
    public String getDate() { return date; }
    public String getTime() { return time; }
    public String getDayOfWeek() { return dayOfWeek; }
    public Client getClient() { return client; }

    public void setId(Long id) { this.id = id; }
    public void setTimeZone(String timeZone) { this.timeZone = timeZone; }
    public void setCurrentTime(String currentTime) { this.currentTime = currentTime; }
    public void setDate(String date) { this.date = date; }
    public void setTime(String time) { this.time = time; }
    public void setDayOfWeek(String dayOfWeek) { this.dayOfWeek = dayOfWeek; }
    public void setClient(Client client) { this.client = client; }
}