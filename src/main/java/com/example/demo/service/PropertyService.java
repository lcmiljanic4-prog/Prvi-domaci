package com.example.demo.service;

import com.example.demo.model.Property;
import com.example.demo.model.TimeZoneInfo;
import com.example.demo.repository.PropertyRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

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

    public TimeZoneInfo getTimezoneByIP(Long userId) {
        RestTemplate restTemplate = new RestTemplate();

        String ip = restTemplate.getForObject("https://api.ipify.org/", String.class);

        String url = "https://timeapi.io/api/time/current/ip?ipAddress=" + ip;

        return restTemplate.getForObject(url, TimeZoneInfo.class);
    }
}