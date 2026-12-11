package com.example.project3.conditions.condition2;

import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.boot.autoconfigure.condition.ConditionalOnClass;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingClass;
import org.springframework.context.annotation.Bean;

@AutoConfiguration
public class JsonAutoConfiguration
{
    @Bean
    @ConditionalOnClass(name = "com.google.gson.Gson")
    public String gsonMessage()
    {
        return "Gson is on the classpath";
    }

    @Bean
    @ConditionalOnMissingClass("com.google.gson.Gson")
    public String noGsonMessage()
    {
        return "Gson is NOT on the classpath";
    }
}