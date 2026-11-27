package com.example.project3;

import com.example.project3.config.MyOrderProperties;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component("order_service")
public class OrderService
{
    PaymentService paymentService;
    int maxOrders;

    @Value("${myorder.min-orders:50}")
    int minOrders;

    private MyOrderProperties myOrderProperties;

    @Autowired
    public OrderService(PaymentService paymentService, @Value("${myorder.max-orders:500}") int maxOrders, MyOrderProperties myOrderProperties)
    {
        this.paymentService = paymentService;
        this.maxOrders = maxOrders;
        this.myOrderProperties = myOrderProperties;
    }

    public void placeOrder()
    {
        System.out.println("Order placed successfully!");
        paymentService.processPayment();
    }

    public void displayOrderProperties()
    {
        System.out.println("Max Orders: " + myOrderProperties.getMaxOrders());
        System.out.println("Min Orders: " + myOrderProperties.getMinOrders());
        System.out.println("Last Year Orders: " + myOrderProperties.getLastYearOrders());
        System.out.println("Is Order Enabled: " + myOrderProperties.isOrderEnabled());
    }

    public int getMaxOrders()
    {
        return maxOrders;
    }

    public int getMinOrders()
    {
        return minOrders;
    }
}