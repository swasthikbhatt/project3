package com.example.project3.conditions.condition1;

import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.boot.autoconfigure.condition.ConditionalOnBean;
import org.springframework.boot.autoconfigure.condition.ConditionalOnExpression;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Bean;

/** Why @AutoConfiguration and not @Configuration
 * Your goal is: "create the default Email bean only if no other NotificationService bean is there in IOC conatiner"
 * That check (@ConditionalOnMissingBean) only works if it runs after all the user's beans are registered.
 * @AutoConfiguration guarantees that order, and plain @Configuration doesn't. Spring Boot guarantees auto-configurations are processed after all your own beans are registered.
 * So by the time the condition runs, your WhatsAppNotificationService is already known. The result is predictable every time.
 *
 * With @Configuration, if the default config happens to run first, Spring sees no NotificationService yet and creates the Email bean. Then your WhatsApp bean registers too, so there are two beans and Spring throws NoUniqueBeanDefinitionException.
 * With @AutoConfiguration, your WhatsApp bean is registered first. The condition then sees it and skips the Email bean, leaving one bean.
 *
 * The big picture: Spring processes in 2 rounds
 * When the app starts, Spring Boot builds the list of beans in this order:
 * Round	What gets registered	Examples
 * Round 1	Your own classes	    @Component, @Service, your @Configuration classes, @Bean methods in your main class
 * Round 2	Auto-configurations	    Everything listed in the .imports file, including Spring Boot's own (DataSource, Jackson, etc.)
 */
@AutoConfiguration
public class NotificationAutoConfiguration
{
    /** Means
     * If in IOC container if u don't find any bean of NotificationService then I will give an object of EmailNotificationService, just put that object/bean of EmailNotificationService into IOC container.
     * If u find a bean of NotificationService(For eg: WhatsappService) in IOC Container then do not create this bean.
     */
    @Bean
    @ConditionalOnMissingBean(NotificationService.class)
    public NotificationService notificationService()
    {
        return new EmailNotificationService(); // default
    }

    /* @ConditionalOnBean: "Does this bean already exist?"
       The opposite of @ConditionalOnMissingBean. Create something only if another bean is present.
       Create UninstallService bean only if WhatsappNotificationService bean is present.*/
    @Bean
    @ConditionalOnBean(WhatsappNotificationService.class)
    public UninstallService createUninstallService()
    {
        return new UninstallService();
    }

    /* It creates the bean only if a SpEL expression (Spring Expression Language) evaluates to true. Use it when you need to combine more than one condition, which the simpler annotations can't do.
       ${old.animals.enabled:true} -> Read the property. If missing, use true (the part after : is the default)
       ${old.animal.name}' == 'dragon' -> read the property and true only when property value is dragon.
     */
    @Bean
    @ConditionalOnExpression("${old.animals.enabled:true} and '${old.animal.name:dinosaur}' == 'dragon'")
    public DragonService smsService()
    {
        return new DragonService();
    }

    /*
        In application.properties if wwish.type=real then StringBuilder Object will get created.
        matchIfMissing = false means if condition fails do not create bean, it is default behaviour no need to mention.
     */
    @Bean("swazBean")
    @ConditionalOnProperty(name = "wish.type", havingValue = "real", matchIfMissing = false)
    public StringBuilder whatsAppService()
    {
        return new StringBuilder("Swasthik will achieve everything...");
    }
}