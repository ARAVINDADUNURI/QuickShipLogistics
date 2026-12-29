package com.tracking;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication
@EnableFeignClients
@ComponentScan(basePackages =  {"com.tracking","com.quickship.commonsecurity"})
public class TrackingServicesApplication {

	public static void main(String[] args) {
		SpringApplication.run(TrackingServicesApplication.class, args);
	}

}
