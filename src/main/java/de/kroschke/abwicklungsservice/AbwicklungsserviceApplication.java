package de.kroschke.abwicklungsservice;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableFeignClients
public class AbwicklungsserviceApplication {

	public static void main(String[] args) {
		SpringApplication.run(AbwicklungsserviceApplication.class, args);
	}

}
