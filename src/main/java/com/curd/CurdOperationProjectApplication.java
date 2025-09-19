package com.curd;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication
public class CurdOperationProjectApplication {

	public static void main(String[] args) {
		SpringApplication.run(CurdOperationProjectApplication.class, args);
	}

}
