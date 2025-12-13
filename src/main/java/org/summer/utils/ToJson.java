package org.summer.utils;

import java.util.Map;

public class ToJson {
    public static String toJson(Map<String, Object> data) {
        try {
            return new com.fasterxml.jackson.databind.ObjectMapper().writeValueAsString(data);
        } catch (Exception e) {
            throw new RuntimeException("Erro ao converter resposta em JSON", e);
        }
    }
}
