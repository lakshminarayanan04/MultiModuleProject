package com.example.core.service;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class GreetingServiceTest {
    @Test
    void greet_withName() {
        GreetingService s = new GreetingService();
        assertEquals("Hello, Alice!", s.greet("Alice"));
    }

    @Test
    void greet_nullOrEmpty() {
        GreetingService s = new GreetingService();
        assertEquals("Hello, world!", s.greet(null));
        assertEquals("Hello, world!", s.greet(""));
    }
}
