package com.example.project3.runner;

import com.example.project3.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

@Component
public class DemoRunner implements ApplicationRunner
{
    private OrderService orderService;

    @Autowired
    public DemoRunner(OrderService orderService)
    {
        this.orderService = orderService;
    }

    // This run method will be executed after the Spring Boot application has started and the ApplicationContext has been initialized.
    // It allows you to perform any necessary setup or initialization tasks before the application starts processing requests.
    @Override
    public void run(ApplicationArguments args) throws Exception
    {
        System.out.println("ApplicationRunner -> DemoRunnerNew started...");
        orderService.displayOrderProperties();
        System.out.println("ApplicationRunner -> DemoRunnerNew finished.");
    }
}