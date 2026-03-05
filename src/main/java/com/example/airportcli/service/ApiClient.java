package com.example.airportcli.service;

import com.example.airportcli.model.*;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.apache.hc.client5.http.classic.methods.HttpGet;
import org.apache.hc.client5.http.impl.classic.CloseableHttpClient;
import org.apache.hc.client5.http.impl.classic.HttpClients;
import org.apache.hc.core5.http.io.entity.EntityUtils;

import java.io.IOException;
import java.util.List;

public class ApiClient {
    private static final String BASE_URL = "http://localhost:8080/api";
    private final CloseableHttpClient httpClient;
    private final ObjectMapper objectMapper;
    
    public ApiClient() {
        this.httpClient = HttpClients.createDefault();
        this.objectMapper = new ObjectMapper();
        this.objectMapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);
    }
    
    // Question 1: What airports are there in each city?
    public List<City> getCitiesWithAirports() throws IOException {
        HttpGet request = new HttpGet(BASE_URL + "/cities");
        return httpClient.execute(request, response -> {
            String json = EntityUtils.toString(response.getEntity());
            return objectMapper.readValue(json, new TypeReference<List<City>>() {});
        });
    }
    
    // Question 2: What aircraft has each passenger flown on?
    public List<Passenger> getPassengersWithAircraft() throws IOException {
        HttpGet request = new HttpGet(BASE_URL + "/passengers");
        return httpClient.execute(request, response -> {
            String json = EntityUtils.toString(response.getEntity());
            return objectMapper.readValue(json, new TypeReference<List<Passenger>>() {});
        });
    }
    
    // Question 3: What airports do aircraft take off from and land at?
    public List<Aircraft> getAircraftWithAirports() throws IOException {
        HttpGet request = new HttpGet(BASE_URL + "/aircraft");
        return httpClient.execute(request, response -> {
            String json = EntityUtils.toString(response.getEntity());
            return objectMapper.readValue(json, new TypeReference<List<Aircraft>>() {});
        });
    }
    
    // Question 4: What airports have passengers used?
    public List<Passenger> getPassengersWithAirports() throws IOException {
        // First get all passengers
        List<Passenger> passengers = getPassengersWithAircraft();
        
        // For each passenger, get the airports from their aircraft
        // This requires additional calls to get aircraft details with airports
        for (Passenger passenger : passengers) {
            if (passenger.getAircraft() != null) {
                for (Aircraft aircraft : passenger.getAircraft()) {
                    HttpGet request = new HttpGet(BASE_URL + "/aircraft/" + aircraft.getId());
                    httpClient.execute(request, response -> {
                        String json = EntityUtils.toString(response.getEntity());
                        Aircraft fullAircraft = objectMapper.readValue(json, Aircraft.class);
                        aircraft.setAirports(fullAircraft.getAirports());
                        return null;
                    });
                }
            }
        }
        return passengers;
    }
    
    public void close() throws IOException {
        httpClient.close();
    }
}
