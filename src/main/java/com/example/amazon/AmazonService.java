package com.example.amazon;

import org.springframework.stereotype.Component;

@Component
public class AmazonService
{
    public void processOrder()
    {
        System.out.println("Order processed successfully by AmazonService!");
    }
}