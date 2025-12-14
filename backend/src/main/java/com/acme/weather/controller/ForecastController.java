package com.acme.weather.controller;

import com.acme.weather.model.api.ForecastResponse;
import com.acme.weather.service.ForecastService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.lang.management.ManagementFactory;
import java.util.*;

@RestController
@RequestMapping("/api/v1")
public class ForecastController {
  private final ForecastService service;
  public ForecastController(ForecastService s){ this.service = s; }

  @GetMapping("/forecast")
  public ResponseEntity<ForecastResponse> forecast(
      @RequestParam String city,
      @RequestParam(required = false, defaultValue = "metric") String units,
      @RequestParam(required = false) String day,
      @RequestParam(required = false) Boolean offline) {
    var resp = service.getForecast(city, units, offline);
    if (day != null && !day.isBlank()) {
      resp.setDays(resp.days.stream().filter(d -> d.date.equals(day)).toList());
    }
    return ResponseEntity.ok(resp);
  }

  @GetMapping("/health")
  public Map<String,Object> health(){
    return Map.of("status","ok","uptimeSec", ManagementFactory.getRuntimeMXBean().getUptime()/1000);
  }
}
