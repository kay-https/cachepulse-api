package com.kay.cachepulse.controller;

import com.kay.cachepulse.service.WeatherService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/weather")
public class WeatherController {

    private final WeatherService service;

    public WeatherController(WeatherService service) {
        this.service = service;
    }

    @GetMapping
    public String getWeather(@RequestParam String city) throws InterruptedException {
        return service.getWeather(city);
    }
}