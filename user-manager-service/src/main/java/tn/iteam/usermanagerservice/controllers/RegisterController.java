package tn.iteam.usermanagerservice.controllers;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import tn.iteam.usermanagerservice.dto.UserDTO;
import tn.iteam.usermanagerservice.services.KeycloakUserService;

import java.util.List;

@RestController
@RequestMapping("/api/users")
public class RegisterController {

    private final KeycloakUserService keycloakUserService;

    public RegisterController(KeycloakUserService keycloakUserService) {
        this.keycloakUserService = keycloakUserService;
    }

    /*@PostMapping("/register")
    public ResponseEntity<String> registerUser(@RequestBody UserDTO userDTO) {
        // Call the registerUser method from KeycloakUserService
        keycloakUserService.registerUser(userDTO, List.of("rider", "driver"));

        return ResponseEntity.ok("User registered successfully!");
    }*/
}