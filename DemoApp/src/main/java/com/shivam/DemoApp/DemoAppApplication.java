package com.shivam.DemoApp;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
//Main app marker Enables auto-config + component scanning
public class DemoAppApplication {

	public static void main(String[] args) {

		//starts springboot container
		ApplicationContext context=
				SpringApplication.run(DemoAppApplication.class, args);

		//Retrieves the Dev bean from Spring's container
		Dev obj=context.getBean(Dev.class);

		//Calls the build() method on the Dev object.
		obj.build();


	}

}
