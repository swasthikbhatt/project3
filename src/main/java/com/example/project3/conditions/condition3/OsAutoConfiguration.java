package com.example.project3.conditions.condition3;

import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Conditional;

@AutoConfiguration
public class OsAutoConfiguration
{
    @Bean
    @Conditional(IsMacCondition.class)
    public OsService macOsService()
    {
        return new MacOsService();
    }

    @Bean
    @ConditionalOnMissingBean(OsService.class)
    public OsService genericOsService()
    {
        return new GenericOsService();
    }
}