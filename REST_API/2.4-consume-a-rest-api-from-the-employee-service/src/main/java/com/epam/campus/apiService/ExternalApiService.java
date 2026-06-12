package com.epam.campus.apiService;

import com.epam.campus.WeatherDTO;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.*;

@Service
public class ExternalApiService {

    private final WebClient webClient;

    public ExternalApiService(WebClient webClient) {
        this.webClient = webClient;
    }

    @SuppressWarnings("unchecked")
    public WeatherDTO getWeather(String city) {

        Map<String, Object> response = webClient.get()
                .uri("/{city}?format=j1", city)
                .retrieve()
                .bodyToMono(Map.class)
                .block();

        // Extract manually
        List<Map<String, Object>> currentCondition =
                (List<Map<String, Object>>) response.get("current_condition");

        Map<String, Object> condition = currentCondition.get(0);

        String temp = (String) condition.get("temp_C");

        List<Map<String, String>> weatherDesc =
                (List<Map<String, String>>) condition.get("weatherDesc");

        String description = weatherDesc.get(0).get("value");

        // Build DTO
        WeatherDTO dto = new WeatherDTO();
        dto.setCity(city);
        dto.setTemperature(temp);
        dto.setDescription(description);

        return dto;
    }
}
