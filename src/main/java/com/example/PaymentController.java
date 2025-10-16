package com.example;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class PaymentController {

    @GetMapping("/hello")
    public String hello() {
    	System.out.println( "Your calling hello API from Payment Controller" );
        return "Hello from Payment Service!";
    }
}