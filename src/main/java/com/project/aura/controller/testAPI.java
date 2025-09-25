package com.project.aura.controller;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
@RestController
public class testAPI {

    @GetMapping("test")
    public String test() {
        return "hello world";
    }
}
