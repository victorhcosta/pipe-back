package com.pipe.pipe_api;

import org.springframework.boot.SpringApplication;

public class TestPipeApiApplication {

	public static void main(String[] args) {
		SpringApplication.from(PipeApiApplication::main).with(TestcontainersConfiguration.class).run(args);
	}

}
