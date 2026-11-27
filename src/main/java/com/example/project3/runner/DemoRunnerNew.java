package com.example.project3.runner;

import com.example.project3.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DemoRunnerNew implements CommandLineRunner
{
    private OrderService orderService;

    @Autowired
    public DemoRunnerNew(OrderService orderService)
    {
        this.orderService = orderService;
    }

    @Override
    public void run(String... args) throws Exception
    {
        System.out.println("CommandLineRunner -> DemoRunnerNew started...");
        System.out.println("Max orders: " + orderService.getMaxOrders());
        System.out.println("Min orders: " + orderService.getMinOrders());
        System.out.println("CommandLineRunner -> DemoRunnerNew finished.");
    }
}