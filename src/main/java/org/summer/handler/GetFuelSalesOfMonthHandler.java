package org.summer.handler;

import com.amazonaws.services.lambda.runtime.Context;
import com.amazonaws.services.lambda.runtime.RequestHandler;
import com.amazonaws.services.lambda.runtime.events.APIGatewayProxyRequestEvent;
import com.amazonaws.services.lambda.runtime.events.APIGatewayProxyResponseEvent;
import org.summer.utils.*;
import software.amazon.awssdk.services.dynamodb.DynamoDbClient;
import software.amazon.awssdk.services.dynamodb.model.AttributeValue;
import software.amazon.awssdk.services.dynamodb.model.QueryRequest;
import software.amazon.awssdk.services.dynamodb.model.QueryResponse;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;

public class GetFuelSalesOfMonthHandler implements RequestHandler<APIGatewayProxyRequestEvent, APIGatewayProxyResponseEvent> {

    private static final String TABLE_NAME = "Sales";
    private final DynamoDbClient dynamoDb = DynamoDbClient.create();

    @Override
    public APIGatewayProxyResponseEvent handleRequest(APIGatewayProxyRequestEvent requestEvent, Context context) {

        try {
            String userId = GetUserSub.getSub(requestEvent);

            QueryRequest queryRequest = QueryRequest.builder()
                    .tableName(TABLE_NAME)
                    .keyConditionExpression("userId = :uid AND sortKey BETWEEN :start AND :end")
                    .expressionAttributeValues(Map.of(
                            ":uid", AttributeValue.builder().s(userId).build(),
                            ":start", AttributeValue.builder().s(DateUtil.startOfMonth()).build(),
                            ":end", AttributeValue.builder().s(DateUtil.endOfMonth()).build()
                    ))
                    .build();

            QueryResponse response = dynamoDb.query(queryRequest);

            Map<String, BigDecimal> totals = new HashMap<>();
            for (var item : response.items()) {
                String fuelType = item.get("fuel").s();
                BigDecimal quantity = new BigDecimal(item.get("liters").n());
                totals.put(fuelType, totals.getOrDefault(fuelType, BigDecimal.ZERO).add(quantity));
            }

            Map<String, Object> mix = CalculateMix.calculateMix(totals);

            Map<String, Object> responsePayload = CommissionAssembler.build(totals, mix);

            String result = ToJson.toJson(responsePayload);

            return new APIGatewayProxyResponseEvent()
                    .withStatusCode(200)
                    .withHeaders(Map.of("Content-Type", "application/json"))
                    .withBody(result);

        } catch (Exception e) {
            e.printStackTrace();
            return new APIGatewayProxyResponseEvent()
                    .withStatusCode(500)
                    .withHeaders(Map.of("Content-Type", "application/json"))
                    .withBody("{\"error\":\"Erro ao consultar vendas do mês.\"}");
        }
    }
}
