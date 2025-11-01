package com.liko.quickstart;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Car {
    @Autowired
    private Engine engine;
    @GetMapping(path = "/startEngine")
    public String startEngine() {
        return engine.start();
    }
}
