package com.example.project3.config;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Component
@ConfigurationProperties(prefix = "myorder")
public class MyOrderProperties
{
    private int maxOrders;
    private int minOrders;
    private int lastYearOrders;
    private boolean orderEnabled;

    public int getMaxOrders()
    {
        return maxOrders;
    }

    public void setMaxOrders(int maxOrders)
    {
        this.maxOrders = maxOrders;
    }

    public int getMinOrders()
    {
        return minOrders;
    }

    public void setMinOrders(int minOrders)
    {
        this.minOrders = minOrders;
    }

    public int getLastYearOrders()
    {
        return lastYearOrders;
    }

    public void setLastYearOrders(int lastYearOrders)
    {
        this.lastYearOrders = lastYearOrders;
    }

    public boolean isOrderEnabled()
    {
        return orderEnabled;
    }

    public void setOrderEnabled(boolean orderEnabled)
    {
        this.orderEnabled = orderEnabled;
    }
}