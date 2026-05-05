package com.DockerLearning.app.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class democontroller {

    @GetMapping("/demo")
    public String demo() {
        return "this container is running from docker";
    }
}
