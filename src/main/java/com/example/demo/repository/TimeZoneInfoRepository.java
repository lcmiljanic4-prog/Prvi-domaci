package com.example.demo.repository;

import com.example.demo.model.TimeZoneInfo;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TimeZoneInfoRepository extends JpaRepository<TimeZoneInfo, Long> {
}