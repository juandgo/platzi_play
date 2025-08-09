package com.platzi.play;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

//@ComponentScan(basePackages = "com.platzi.play")
@SpringBootApplication
public class PlatziPlayApplication {

	public static void main(String[] args) {
		SpringApplication.run(PlatziPlayApplication.class, args);
	}

}
