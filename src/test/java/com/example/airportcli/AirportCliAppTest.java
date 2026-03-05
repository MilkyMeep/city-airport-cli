package com.example.airportcli;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
public class AirportCliAppTest {
    
    @Test
    void testAppInitialization() {
        AirportCliApp app = new AirportCliApp();
        assertNotNull(app);
    }
    
    @Test
    void testMainMethod() {
        // Just test that main doesn't throw exceptions
        assertDoesNotThrow(() -> AirportCliApp.main(new String[]{}));
    }
}
