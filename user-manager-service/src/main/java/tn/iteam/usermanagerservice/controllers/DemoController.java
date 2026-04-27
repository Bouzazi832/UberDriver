package tn.iteam.usermanagerservice.controllers;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class DemoController {

    @GetMapping
    //@PreAuthorize("hasRole('rider')")
    public String hello() {
        return "Hello from Spring boot & Keycloak";
    }

    @GetMapping("/hello")
    //@PreAuthorize("hasRole('driver')")
    public String hello2() {
        return "Hello from Spring boot & Keycloak - ADMIN";
    }
}
