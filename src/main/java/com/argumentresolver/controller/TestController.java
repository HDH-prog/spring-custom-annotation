package com.argumentresolver.controller;

import com.argumentresolver.annotation.CustomPathVariable;
import com.argumentresolver.annotation.CustomRequestParam;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TestController {

    @GetMapping("/request")
    public String requestParamDemo(@CustomRequestParam String name) {
        return "name=" + name;
    }

    @GetMapping("/path/{id}")
    public String pathVariableDemo(@CustomPathVariable Long id) {
        return "id=" + id;
    }
}
