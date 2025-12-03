package com.app.app_initializer_springboot.service;

import org.springframework.stereotype.Service;


// Isso é basicamente as functions que eu chamava la no NodeJS do projeto final
@Service

public class FirstService {
    public String messageUser(String nameUser) {
        return "Hello " +nameUser+ ", welcome to my first API using Java + Spring.";
    }
}
