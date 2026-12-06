package com.example.minha_api_com_java;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;

@RestController
public class HelloController {
    
    @GetMapping("/hello")
    public String sayHello() {
        return "This is my first \"Hello, World!\" in Java. And it uses the API to display it in the browser.";
    }

    @GetMapping("/nada")
    public String sayNothing() {
        return "Saudações tricolores";
    }

}
