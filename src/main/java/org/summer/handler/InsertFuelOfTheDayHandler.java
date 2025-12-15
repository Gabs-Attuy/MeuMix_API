package org.summer.handler;

import com.amazonaws.services.lambda.runtime.Context;
import com.amazonaws.services.lambda.runtime.RequestHandler;
import com.amazonaws.services.lambda.runtime.events.APIGatewayProxyRequestEvent;
import com.amazonaws.services.lambda.runtime.events.APIGatewayProxyResponseEvent;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.summer.config.EnvConfig;
import org.summer.request.InsertFuelOfTheDayRequest;
import org.summer.utils.GetUserSub;
import software.amazon.awssdk.services.dynamodb.DynamoDbClient;
import software.amazon.awssdk.services.dynamodb.model.AttributeValue;
import software.amazon.awssdk.services.dynamodb.model.PutItemRequest;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class InsertFuelOfTheDayHandler implements RequestHandler<APIGatewayProxyRequestEvent, APIGatewayProxyResponseEvent> {

    private final ObjectMapper objectMapper = new ObjectMapper();
    private final DynamoDbClient dynamoDb = DynamoDbClient.create();

    @Override
    public APIGatewayProxyResponseEvent handleRequest(APIGatewayProxyRequestEvent requestEvent, Context context) {
        try {

            InsertFuelOfTheDayRequest request = objectMapper.readValue(requestEvent.getBody(), InsertFuelOfTheDayRequest.class);
            context.getLogger().log("Recebido: " + request.toString());

            if(request.getUserId() == null) {
                request.setUserId(GetUserSub.getSub(requestEvent));
            }

            if(request.getDay() == null) {
                request.setDay(LocalDate.now());
            }

            String sortKey = request.getDay() + "#" + UUID.randomUUID();

            Map<String, AttributeValue> item = new HashMap<>();
            item.put("userId", AttributeValue.builder().s(request.getUserId()).build());
            item.put("sortKey", AttributeValue.builder().s(sortKey).build());
            item.put("fuel", AttributeValue.builder().s(request.getFuelTypeEnum().name()).build());
            item.put("liters", AttributeValue.builder().n(request.getLiters().toPlainString()).build());

            PutItemRequest putItemRequest = PutItemRequest.builder()
                    .tableName(EnvConfig.DYNAMODB_TABLE)
                    .item(item)
                    .build();

            dynamoDb.putItem(putItemRequest);

            return new APIGatewayProxyResponseEvent()
                    .withStatusCode(201)
                    .withBody("Litragem atualizada no mix de: " + request.getUserId());

        } catch (Exception e) {
            context.getLogger().log("Erro: " + e.getMessage());
            return new APIGatewayProxyResponseEvent()
                    .withStatusCode(500)
                    .withBody("Erro: " + e.getMessage());
        }
    }
}
