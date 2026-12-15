package com.flm;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication  //@Configuration @EnableAutoConfiguration @ComponentScan
public class EmployeeManagementJpaRestApplication {

	public static void main(String[] args) {
		SpringApplication.run(EmployeeManagementJpaRestApplication.class, args);
	}

}
