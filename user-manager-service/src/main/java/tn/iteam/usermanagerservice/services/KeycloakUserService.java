package tn.iteam.usermanagerservice.services;


import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import tn.iteam.usermanagerservice.dto.UserDTO;

import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class KeycloakUserService {

    /*@Value("${keycloak.auth-server-url}")
    private String keycloakServerUrl;

    @Value("${keycloak.realm}")
    private String realm;

    @Value("${keycloak.resource}")
    private String clientId;

    @Value("${keycloak.credentials.secret}")
    private String clientSecret;*/


    /*public String getKeycloakLoginUrl() {
        Keycloak keycloak = KeycloakBuilder.builder()
                .serverUrl(keycloakServerUrl)
                .realm(realm)
                .clientId(clientId)
                .clientSecret(clientSecret)
                .build();

        // Retrieve the authentication flow ID for the standard flow
        String standardFlowId = getAuthenticationFlowId(keycloak, "standard-flow");

        // Trigger the execution of the standard flow
        Response response = keycloak.realm(realm)
                .flows().getFlows(standardFlowId)
                .buildExecutionPath()
                .path("execution")
                .queryParam("client_id", clientId)
                .queryParam("tab_id", "credentials")
                .queryParam("execution", standardFlowId)
                .queryParam("flow", "standard-flow")
                .queryParam("path", "login-actions-form")
                .queryParam("version", "1")
                .queryParam("auth_method", "password")
                .request()
                .post(null);

        // Extract the action URL from the response
        String actionUrl = response.getLocation().toString();

        return actionUrl;
    }

    private String getAuthenticationFlowId(Keycloak keycloak, String flowAlias) {
        List<AuthenticationFlowRepresentation> flows = keycloak.realm(realm).flows().getFlows();

        for (AuthenticationFlowRepresentation flow : flows) {
            if (flowAlias.equals(flow.getAlias())) {
                return flow.getId();
            }
        }

        return null;
    }

    public void registerUser(UserDTO userDTO, List<String> roles) {
        Keycloak keycloak = KeycloakBuilder.builder()
                .serverUrl(keycloakServerUrl)
                .realm(realm)
                .clientId(clientId)
                .clientSecret(clientSecret)
                .build();

        UserRepresentation user = new UserRepresentation();
        user.setUsername(userDTO.getUsername());
        user.setEmail(userDTO.getEmail());
        user.setFirstName(userDTO.getFirstName());
        user.setLastName(userDTO.getLastName());

        // Set other attributes as a user attributes
        Map<String, List<String>> attributes = new HashMap<>();
        attributes.put("phone", Collections.singletonList(userDTO.getPhone()));
        attributes.put("x", Collections.singletonList(String.valueOf(userDTO.getX())));
        attributes.put("y", Collections.singletonList(String.valueOf(userDTO.getY())));


        // Set password
        CredentialRepresentation passwordCred = new CredentialRepresentation();
        passwordCred.setTemporary(false);
        passwordCred.setType(CredentialRepresentation.PASSWORD);
        passwordCred.setValue(userDTO.getPassword());
        user.setCredentials(List.of(passwordCred));

        // Set active attribute only for users with the 'driver' role
        if (roles.contains("driver")) {
            attributes.put("active", Collections.singletonList("true"));
        }

        user.setAttributes(attributes);

        UsersResource usersResource = keycloak.realm(realm).users();
        usersResource.create(user);

        // Assign roles to the user
        for (String role : roles) {
            keycloak.realm(realm).users().get(user.getId()).roles().realmLevel().add(Collections.singletonList(role));
        }
    }*/
}
