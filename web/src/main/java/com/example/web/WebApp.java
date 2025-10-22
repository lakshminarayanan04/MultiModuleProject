package com.example.web;

import com.example.core.service.GreetingService;

public class WebApp {
    public static void main(String[] args) {
        GreetingService service = new GreetingService();
        System.out.println(service.greet("Vijay"));
    }
}
