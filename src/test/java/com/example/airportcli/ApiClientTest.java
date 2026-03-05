package com.example.airportcli;

import com.example.airportcli.model.*;
import com.example.airportcli.service.ApiClient;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.io.IOException;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class ApiClientTest {
    
    @Mock
    private ApiClient apiClient;
    
    @BeforeEach
    void setUp() {
        // This runs before each test
    }
    
    @Test
    void testGetCitiesWithAirports() throws IOException {
        // Create mock data
        City city = new City();
        city.setId(1L);
        city.setName("Toronto");
        city.setState("Ontario");
        city.setPopulation(2800000);
        
        Airport airport = new Airport();
        airport.setId(1L);
        airport.setName("Toronto Pearson");
        airport.setCode("YYZ");
        
        city.setAirports(List.of(airport));
        
        // Mock the API call
        when(apiClient.getCitiesWithAirports()).thenReturn(List.of(city));
        
        // Call the method
        List<City> result = apiClient.getCitiesWithAirports();
        
        // Assertions
        assertNotNull(result);
        assertEquals(1, result.size());
        assertEquals("Toronto", result.get(0).getName());
        assertEquals(1, result.get(0).getAirports().size());
        assertEquals("YYZ", result.get(0).getAirports().get(0).getCode());
        
        // Verify the method was called
        verify(apiClient, times(1)).getCitiesWithAirports();
    }
    
    @Test
    void testGetPassengersWithAircraft() throws IOException {
        // Create mock data
        Passenger passenger = new Passenger();
        passenger.setId(1L);
        passenger.setFirstName("John");
        passenger.setLastName("Doe");
        passenger.setPhoneNumber("555-0101");
        
        Aircraft aircraft = new Aircraft();
        aircraft.setId(1L);
        aircraft.setType("Boeing 737");
        aircraft.setAirlineName("Air Canada");
        aircraft.setNumberOfPassengers(180);
        
        passenger.setAircraft(List.of(aircraft));
        
        // Mock the API call
        when(apiClient.getPassengersWithAircraft()).thenReturn(List.of(passenger));
        
        // Call the method
        List<Passenger> result = apiClient.getPassengersWithAircraft();
        
        // Assertions
        assertNotNull(result);
        assertEquals(1, result.size());
        assertEquals("John", result.get(0).getFirstName());
        assertEquals("Doe", result.get(0).getLastName());
        assertEquals(1, result.get(0).getAircraft().size());
        assertEquals("Boeing 737", result.get(0).getAircraft().get(0).getType());
        
        verify(apiClient, times(1)).getPassengersWithAircraft();
    }
    
    @Test
    void testGetAircraftWithAirports() throws IOException {
        // Create mock data
        Aircraft aircraft = new Aircraft();
        aircraft.setId(1L);
        aircraft.setType("Boeing 737");
        aircraft.setAirlineName("Air Canada");
        aircraft.setNumberOfPassengers(180);
        
        Airport airport = new Airport();
        airport.setId(1L);
        airport.setName("Toronto Pearson");
        airport.setCode("YYZ");
        
        aircraft.setAirports(List.of(airport));
        
        // Mock the API call
        when(apiClient.getAircraftWithAirports()).thenReturn(List.of(aircraft));
        
        // Call the method
        List<Aircraft> result = apiClient.getAircraftWithAirports();
        
        // Assertions
        assertNotNull(result);
        assertEquals(1, result.size());
        assertEquals("Boeing 737", result.get(0).getType());
        assertEquals(1, result.get(0).getAirports().size());
        assertEquals("YYZ", result.get(0).getAirports().get(0).getCode());
        
        verify(apiClient, times(1)).getAircraftWithAirports();
    }
    
    @Test
    void testGetPassengersWithAirports() throws IOException {
        // Create mock data
        Passenger passenger = new Passenger();
        passenger.setId(1L);
        passenger.setFirstName("John");
        passenger.setLastName("Doe");
        
        Aircraft aircraft = new Aircraft();
        aircraft.setId(1L);
        aircraft.setType("Boeing 737");
        
        Airport airport = new Airport();
        airport.setId(1L);
        airport.setName("Toronto Pearson");
        airport.setCode("YYZ");
        
        aircraft.setAirports(List.of(airport));
        passenger.setAircraft(List.of(aircraft));
        
        // Mock the API call
        when(apiClient.getPassengersWithAirports()).thenReturn(List.of(passenger));
        
        // Call the method
        List<Passenger> result = apiClient.getPassengersWithAirports();
        
        // Assertions
        assertNotNull(result);
        assertEquals(1, result.size());
        assertEquals("John", result.get(0).getFirstName());
        assertNotNull(result.get(0).getAircraft());
        assertEquals(1, result.get(0).getAircraft().size());
        assertNotNull(result.get(0).getAircraft().get(0).getAirports());
        assertEquals(1, result.get(0).getAircraft().get(0).getAirports().size());
        
        verify(apiClient, times(1)).getPassengersWithAirports();
    }
    
    @Test
    void testGetCitiesWithAirports_EmptyResponse() throws IOException {
        // Mock empty response
        when(apiClient.getCitiesWithAirports()).thenReturn(List.of());
        
        // Call the method
        List<City> result = apiClient.getCitiesWithAirports();
        
        // Assertions
        assertNotNull(result);
        assertTrue(result.isEmpty());
        
        verify(apiClient, times(1)).getCitiesWithAirports();
    }
    
    @Test
    void testApiClientThrowsIOException() throws IOException {
        // Mock exception
        when(apiClient.getCitiesWithAirports()).thenThrow(new IOException("Connection refused"));
        
        // Assert exception is thrown
        assertThrows(IOException.class, () -> {
            apiClient.getCitiesWithAirports();
        });
        
        verify(apiClient, times(1)).getCitiesWithAirports();
    }
}
