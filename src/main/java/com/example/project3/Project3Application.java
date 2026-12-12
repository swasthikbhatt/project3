package com.example.project3;

import com.example.amazon.AmazonService;
import com.example.flipkart.FlipKartService;
import com.example.flipkart.FlipkartDelivery;
import com.example.project3.conditions.condition1.DragonService;
import com.example.project3.conditions.condition1.NotificationAutoConfiguration;
import com.example.project3.conditions.condition1.NotificationService;
import com.example.project3.conditions.condition1.UninstallService;
import com.example.project3.conditions.condition2.JsonAutoConfiguration;
import com.example.project3.conditions.condition3.OsAutoConfiguration;
import com.example.project3.conditions.condition3.OsService;
import jakarta.annotation.Nullable;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Import;

@SpringBootApplication(scanBasePackages = "com.example", scanBasePackageClasses = {FlipKartService.class, FlipkartDelivery.class})
/** Either create a .imports file or use @Import
 * src/main/resources/
 * └── META-INF/
 *     └── spring/
 *         └── org.springframework.boot.autoconfigure.AutoConfiguration.imports
 * our base package com.example already covers com.example.project3.conditions, so @Import is not needed to find the class.
 * Why scanning isn't helping you
 * Normally scanning would pick up NotificationAutoConfiguration. But Spring Boot has a rule: "If a class is auto-configuration (@AutoConfiguration), skip it during scanning." It is meant to be loaded only through the .imports file.
 * How Spring can load the class	Your situation
 * Component scan					Spring Boot skips classes marked @AutoConfiguration
 * .imports file					Probably missing or wrong, so not loaded
 */
@Import({NotificationAutoConfiguration.class, JsonAutoConfiguration.class, OsAutoConfiguration.class})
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

	/*
		@Qualifier("swazBean") picks the bean by name. Without it, Spring looks for any StringBuilder bean by type.
	 */
	@Bean
    CommandLineRunner run(NotificationService notificationService, @Nullable UninstallService uninstallService, @Nullable DragonService dragonService, @Nullable @Qualifier("swazBean") StringBuilder swazBean, @Nullable @Qualifier("gsonMessage") String gsonMessage, @Nullable @Qualifier("noGsonMessage") String noGsonMessage, OsService osService)
	{
		return args ->
		{
			notificationService.send("swasthikbhatt18@gmail.com", "Your order is placed!");

			if(uninstallService == null)
				System.out.println("uninstallService is null as WhatsappNotificationService bean is not created.");
			else
				System.out.println("uninstallService is " + uninstallService.getClass().getName());

			if(dragonService == null)
				System.out.println("dragonService is null as DragonService bean is not created.");
			else
				System.out.println("dragonService is " + dragonService.getClass().getName());

			if(swazBean == null)
				System.out.println("swazBean is null as SwazService bean is not created.");
			else
				System.out.println("swazBean is " + swazBean.toString());

			if (gsonMessage == null)
				System.out.println("gsonMessage string bean is not created.");
			else
				System.out.println(gsonMessage);

			if (noGsonMessage == null)
				System.out.println("noGsonMessage string bean is not created.");
			else
				System.out.println(noGsonMessage);

			osService.info();
			System.out.println("Bean class: " + osService.getClass().getSimpleName());
		};
	}
}