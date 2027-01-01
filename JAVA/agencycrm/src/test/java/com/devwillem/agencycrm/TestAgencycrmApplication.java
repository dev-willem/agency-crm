package com.devwillem.agencycrm;

import org.springframework.boot.SpringApplication;

public class TestAgencycrmApplication {

	public static void main(String[] args) {
		SpringApplication.from(AgencycrmApplication::main).with(TestcontainersConfiguration.class).run(args);
	}

}
