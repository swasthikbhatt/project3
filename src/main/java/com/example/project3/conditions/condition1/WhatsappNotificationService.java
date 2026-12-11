package com.example.project3.conditions.condition1;

import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Component;

@Component
public class WhatsappNotificationService implements NotificationService
{
    public WhatsappNotificationService()
    {
        System.out.println("WhatsappNotificationService created");
    }

    @PostConstruct
    public  void init()
    {
        System.out.println("WhatsappNotificationService bean created and all dependency got injected, calling @PostConstruct...");
    }

    @Override
    public void send(String to, String message)
    {
        System.out.println("WhatsApp sent to " + to + ": " + message);
    }
}