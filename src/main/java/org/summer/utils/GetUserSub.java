package org.summer.utils;

import com.amazonaws.services.lambda.runtime.events.APIGatewayProxyRequestEvent;

import java.util.Map;

public class GetUserSub {
    public static String getSub(APIGatewayProxyRequestEvent requestEvent) {
        Map<String, Object> authorizer = requestEvent.getRequestContext().getAuthorizer();
        Map<String, Object> jwt = (Map<String, Object>) authorizer.get("jwt");
        Map<String, Object> claims = (Map<String, Object>) jwt.get("claims");
        return (String) claims.get("sub");
    }
}
