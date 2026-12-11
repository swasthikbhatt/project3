package com.example.project3.conditions.condition1;

import jakarta.annotation.PostConstruct;

// The default implementation of NotificationService is EmailNotificationService
public class EmailNotificationService implements NotificationService
{
    public EmailNotificationService()
    {
        System.out.println("EmailNotificationService created");
    }

    @PostConstruct
    public  void init()
    {
        System.out.println("EmailNotificationService bean created and all dependency got injected, calling @PostConstruct...");
    }

    @Override
    public void send(String to, String message)
    {
        System.out.println("EMAIL sent to " + to + ": " + message);
    }
}