package org.summer.service;

import org.summer.client.CognitoClientFactory;
import org.summer.config.EnvConfig;
import software.amazon.awssdk.services.cognitoidentityprovider.CognitoIdentityProviderClient;
import software.amazon.awssdk.services.cognitoidentityprovider.model.*;

import java.util.Map;

public class CognitoAuthService {
    private final CognitoIdentityProviderClient cognitoClient;
    private final String clientId;

    public CognitoAuthService() {
        this.cognitoClient = CognitoClientFactory.create();
        this.clientId = EnvConfig.CLIENT_ID;
    }

    public void signUp(String email, String password) {
        SignUpRequest request = SignUpRequest.builder()
                .clientId(clientId)
                .username(email)
                .password(password)
                .userAttributes(
                        AttributeType.builder().name("email").value(email).build()
                )
                .build();

        SignUpResponse response = cognitoClient.signUp(request);
        System.out.println("Usuário cadastrado: " + response.userConfirmed());
    }

    public AuthenticationResultType signIn(String username, String password) {
        InitiateAuthRequest request = InitiateAuthRequest.builder()
                .authFlow(AuthFlowType.USER_PASSWORD_AUTH)
                .clientId(clientId)
                .authParameters(Map.of(
                        "USERNAME", username,
                        "PASSWORD", password
                ))
                .build();

        return cognitoClient.initiateAuth(request).authenticationResult();
    }
}
