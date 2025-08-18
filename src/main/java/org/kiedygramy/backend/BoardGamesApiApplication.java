package org.kiedygramy.backend;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.web.config.EnableSpringDataWebSupport;

@SpringBootApplication
public class BoardGamesApiApplication {

	public static void main(String[] args) {
		SpringApplication.run(BoardGamesApiApplication.class, args);
	}
}
