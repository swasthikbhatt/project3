package com.example.flipkart;

import org.springframework.stereotype.Component;

@Component
public class FlipKartService
{
    public void processOrder()
    {
        System.out.println("Order processed successfully by FlipKartService!");
    }
}