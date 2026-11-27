package com.example.project3;

import com.example.amazon.AmazonService;
import com.example.flipkart.FlipKartService;
import com.example.flipkart.FlipkartDelivery;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.Bean;

@SpringBootApplication(scanBasePackages = "com.example", scanBasePackageClasses = {FlipKartService.class, FlipkartDelivery.class})
public class Project3Application
{
	public static void main(String[] args)
	{
		// SpringApplication.run(Project3Application.class, args); will return an ApplicationContext object i.e. ConfigurableApplicationContext, which is the Spring IoC container that holds all the beans and manages their lifecycle. You can use this object to retrieve beans and perform other operations related to the application context.
		ApplicationContext context = SpringApplication.run(Project3Application.class, args);

		OrderService orderService = context.getBean("order_service", OrderService.class);
		orderService.placeOrder();
		System.out.println("Max orders: " + orderService.maxOrders);
		System.out.println("Min orders: " + orderService.minOrders);

		BikeService bikeService = context.getBean(BikeService.class);
		bikeService.startBike();

		AmazonService amazonService = context.getBean(AmazonService.class);
		amazonService.processOrder();

		FlipKartService flipKartService = context.getBean(FlipKartService.class);
		flipKartService.processOrder();

		FlipkartDelivery flipkartDelivery = context.getBean(FlipkartDelivery.class);
		flipkartDelivery.deliverOrder();
	}

	// We have @SpringBootApplication internally it use @SpringBootConfiguration, @EnableAutoConfiguration, @ComponentScan.
	// Since it has @SpringBootConfiguration this will become a configuration class. So we can use @Bean annotation to create a bean of BikeService class and register it with the Spring IoC container.
	@Bean
	public BikeService createBean()
	{
		return new BikeService();
	}
}