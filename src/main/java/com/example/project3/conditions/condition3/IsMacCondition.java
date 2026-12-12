package com.example.project3.conditions.condition3;

import org.springframework.context.annotation.Condition;
import org.springframework.context.annotation.ConditionContext;
import org.springframework.core.type.AnnotatedTypeMetadata;

public class IsMacCondition implements Condition
{
    @Override
    public boolean matches(ConditionContext context, AnnotatedTypeMetadata metadata)
    {
        String os = context.getEnvironment().getProperty("os.name", "");
        return os.toLowerCase().contains("mac");
    }
}