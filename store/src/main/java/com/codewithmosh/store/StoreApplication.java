package com.codewithmosh.store;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;



@SpringBootApplication
public class StoreApplication {

	public static void main(String[] args) {
		//SpringApplication.run(StoreApplication.class, args);

		//////////////////////////////////////  
		// var orderService = new OrderService();
		// orderService.setPaymentService(new PaypalPaymentService());
		/*This approach is called setter injection. 
		We are injecting the dependency (PaypalPaymentService) into the OrderService using a setter method (setPaymentService). 
		This allows us to decouple the OrderService from the specific implementation of the PaymentService, 
		making it easier to switch to a different payment service in the future if needed. 
		
		There is a problem with this approach, though. 
		We can create an instance of OrderService without setting a PaymentService, 
		which would lead to a NullPointerException when we try to place an order.
		
		So, we should use this approach for optional dependencies, where it's acceptable for the dependency to be null.
		\(i.e. where OrderService should be able to its job without having that external dependency. 
		Here, a payment service is not an optional dependency but a required one, 
		so we should use constructor injection instead of setter injection.\)
		
		*/
		//////////////////////////////////////
		
		//Constructor injection
		// var orderService = new OrderService(new PaypalPaymentService()); 
		// orderService.placeOrder();

		/*
		The above approach could be problematic if we have multiple dependencies to inject into the OrderService.
		For example, in case PaypalPaymentService has its own dependencies, 
		we would need to create instances of those dependencies and 
		pass them to the PaypalPaymentService constructor, which can lead to a complex and hard-to-maintain codebase. 

		Solution: We can use a dependency injection framework like Spring 
		to manage the dependencies and their lifecycle for us, which would simplify the code and make it more maintainable.

		Spring Core can create objects and inject them into classes that depend on them, 
		without us having to manually create and manage those objects.

		Spring Core has an IOC (Inversion of Control) container that manages the lifecycle of beans (objects) and their dependencies. 
		We can define our beans and their dependencies in a configuration file or using annotations, 
		and Spring will automatically create and inject the necessary dependencies when we run our application.

		IOC inverts the control of object creation and dependency management from the application code to the Spring framework. 
		This allows us to write cleaner and more modular code, 
		as we can focus on the business logic of our application rather than the details of object creation and dependency management.
		
		Without IOC:
		OrderService orderService = new OrderService(new PaypalPaymentService());

		With IOC:
		The line : "SpringApplication.run(StoreApplication.class, args);" returns an object of type ApplicationContext, 
		which is the IOC container that manages the beans and their dependencies.
		We can then use the ApplicationContext to retrieve an instance of OrderService, 
		which will have its dependencies automatically injected by Spring.
		For example:
		"
		ApplicationContext context = SpringApplication.run(StoreApplication.class, args);
		OrderService orderService = context.getBean(OrderService.class);
		orderService.placeOrder();
		"
		So, instead of manually creating an instance of OrderService and populating its dependencies, we let Spring handle that for us,
		which simplifies our code and makes it more maintainable.


		But we need to tell Spring how to create an instance of OrderService and its dependencies. 
		We can do this by annotating the OrderService class with @Component, 
		and annotating the PaypalPaymentService class with @Component as well. 
		This way, Spring will automatically detect these classes as beans and manage their lifecycle and dependencies for us.
		
		In Spring, we can configure Beans using annotations or XML configuration. 
		Using annotations is more common and recommended in modern Spring applications,
		as it is more concise and easier to read.

		Annotations like 
		@Component(General purpose), @Service(Classes with business logic), @Repository(Classes that interact with the DB), and @Controller(for handling web requests) are used to indicate that a class is a Spring Bean 
		and should be managed by the Spring container. 
		When we annotate a class with one of these annotations, 
		Spring will automatically detect it and create an instance of it as a bean in the application context.
		Technically, we can use @Component for all of these classes, 
		but using the more specific annotations like @Service and @Controller can help improve the readability and maintainability of our code 
		by indicating the role of each class in the application.		
		
		Technically, Service and Repository are specializations of Component, so they are also considered Spring Beans.
		Service is an alias for Component, 
		and it is used to indicate that a class provides business services.
		Repository is also an alias for Component, 
		and it is used to indicate that a class interacts with the database or performs data access operations. 
		Using these specific annotations can help improve the readability and 
		maintainability of our code by indicating the role of each class in the application	
		*/
		
		ApplicationContext context = SpringApplication.run(StoreApplication.class, args);
		OrderService orderService = context.getBean(OrderService.class);
		orderService.placeOrder();

	}

}
