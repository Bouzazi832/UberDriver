package tn.iteam.usermanagerservice.controllers;


import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.oauth2.core.OAuth2AuthenticatedPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.stereotype.Controller;

import org.springframework.web.bind.annotation.GetMapping;


@Controller
public class LoginController {

   /* @Autowired
    private KeycloakUserService keycloakUserService;*/

    @GetMapping("/home")
    public ResponseEntity<String> home() {
        // Retrieve authentication information
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

        // Extract user details from the authentication principal
        String username = "";
        if (authentication != null && authentication.getPrincipal() instanceof OAuth2AuthenticatedPrincipal) {
            OAuth2AuthenticatedPrincipal principal = (OAuth2AuthenticatedPrincipal) authentication.getPrincipal();
            username = principal.getAttribute("name");
        }

        // Build a JSON response
        String jsonResponse = "{\"message\": \"Hello, " + username + " Welcome to the home page.\"}";

        // Return the JSON response with a 200 OK status
        return ResponseEntity.ok(jsonResponse);
    }
}
