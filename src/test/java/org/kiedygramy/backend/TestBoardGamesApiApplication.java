package org.kiedygramy.backend;

import org.springframework.boot.SpringApplication;

public class TestBoardGamesApiApplication {

    public static void main(String[] args) {
        SpringApplication.from(BoardGamesApiApplication::main)
                         .with(TestcontainersConfiguration.class)
                         .run(args);
    }
}
