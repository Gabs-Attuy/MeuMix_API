package org.summer.handler;

import com.amazonaws.services.lambda.runtime.Context;
import com.amazonaws.services.lambda.runtime.RequestHandler;
import com.amazonaws.services.lambda.runtime.events.APIGatewayProxyRequestEvent;
import com.amazonaws.services.lambda.runtime.events.APIGatewayProxyResponseEvent;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.summer.request.AuthRequest;
import org.summer.service.CognitoAuthService;

public class SignUpHandler implements RequestHandler<APIGatewayProxyRequestEvent, APIGatewayProxyResponseEvent> {

    private final CognitoAuthService authService = new CognitoAuthService();
    private final ObjectMapper objectMapper = new ObjectMapper();

    @Override
    public APIGatewayProxyResponseEvent handleRequest(APIGatewayProxyRequestEvent requestEvent, Context context) {
        try {
            AuthRequest request = objectMapper.readValue(requestEvent.getBody(), AuthRequest.class);
            String email = request.getEmail();
            String password = request.getPassword();

            if(email == null || password == null) {
                return new APIGatewayProxyResponseEvent()
                        .withStatusCode(401)
                        .withBody("credentials cannot be null");
            }

            APIGatewayProxyResponseEvent response = new APIGatewayProxyResponseEvent();

            authService.signUp(email, password);
            response.setStatusCode(200);
            response.setBody("User registered successfully !");

            return response;

        } catch (Exception e) {
            context.getLogger().log("Error: " + e.getMessage());
            return new APIGatewayProxyResponseEvent()
                    .withStatusCode(500)
                    .withBody("Error: " + e.getMessage());
        }
    }

}
