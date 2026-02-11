package com.cloud.springboot.serverless.awslambda;


import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.util.function.Function;

@SpringBootApplication
public class AwslambdaApplication {

	public static void main(String[] args) {
		SpringApplication.run(AwslambdaApplication.class, args);
	}

	@Bean
	public Function<String, String> myExampleFunction() {
		return String::toLowerCase;
	}

}
