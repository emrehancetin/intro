package com.backendguru.introweb;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.jdbc.autoconfigure.DataSourceAutoConfiguration;

@SpringBootApplication(
//		exclude = DataSourceAutoConfiguration.class
)
public class IntrowebApplication {

	public static void main(String[] args) {
		SpringApplication.run(IntrowebApplication.class, args);

	}


}
