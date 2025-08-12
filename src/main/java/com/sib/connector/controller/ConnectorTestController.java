package com.sib.connector.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/test")
public class ConnectorTestController {

    @GetMapping
    public String hello() {
        return "Hello world";
    }
}
