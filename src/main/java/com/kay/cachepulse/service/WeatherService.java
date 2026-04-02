package com.kay.cachepulse.service;

import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
public class WeatherService {

    private Map<String, String> cache = new HashMap<>();

    public String getWeather(String city) throws InterruptedException {

        if(cache.containsKey(city)) {
            System.out.println("Cache HIT for city: " + city);
            return cache.get(city);
        }

        System.out.println("Cache MISS for city: " + city);
        System.out.println("Fetching data from external service...");

        Thread.sleep(3000);

        String result = "Weather data for " + city;

        cache.put(city, result);

        return result;
    }
}