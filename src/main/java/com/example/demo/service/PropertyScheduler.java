package com.example.demo.service;

import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
public class PropertyScheduler {

    @Scheduled(fixedRate = 10000)
    public void printMessage() {
        System.out.println("Scheduler radi svakih 10 sekundi");
    }
}