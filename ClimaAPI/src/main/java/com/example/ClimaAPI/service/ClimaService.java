package com.example.ClimaAPI.service;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class ClimaService {

    private final String url = "https://seasonal-api.open-meteo.com/v1/seasonal?latitude=-19.9167&longitude=-43.9345&daily=temperature_2m_max&hourly=temperature_2m,relative_humidity_2m,wind_speed_10m,wind_direction_10m,temperature_2m_max,temperature_2m_min,weather_code";

    public String preverTempo() {

        RestTemplate restTemplate = new RestTemplate();

        ResponseEntity<String> responseEntity =
                restTemplate.getForEntity(url, String.class);

        if (responseEntity.getStatusCode().is2xxSuccessful()) {
            return responseEntity.getBody();
        }

        return "Falha ao obter dados meteorológicos. Código: "
                + responseEntity.getStatusCode();
    }
}