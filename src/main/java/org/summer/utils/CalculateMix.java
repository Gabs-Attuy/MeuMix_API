package org.summer.utils;

import org.summer.enums.FuelTypeEnum;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.HashMap;
import java.util.Map;

public class CalculateMix {
    public static String calculateMix (Map<String, BigDecimal> totals) {
        BigDecimal commonGasoline = totals.getOrDefault(FuelTypeEnum.COMMON_GASOLINE.name(), BigDecimal.ZERO);
        BigDecimal powerGasoline = totals.getOrDefault(FuelTypeEnum.POWER_GASOLINE.name(), BigDecimal.ZERO);
        BigDecimal commonEthanol = totals.getOrDefault(FuelTypeEnum.COMMON_ETHANOL.name(), BigDecimal.ZERO);
        BigDecimal powerEthanol = totals.getOrDefault(FuelTypeEnum.POWER_ETHANOL.name(), BigDecimal.ZERO);

        BigDecimal totalGasoline = commonGasoline.add(powerGasoline);
        BigDecimal totalEthanol = commonEthanol.add(powerEthanol);

        BigDecimal mixGasoline = totalGasoline.compareTo(BigDecimal.ZERO) > 0
                ? powerGasoline.divide(totalGasoline, 4, RoundingMode.HALF_UP).multiply(BigDecimal.valueOf(100))
                : BigDecimal.ZERO;

        BigDecimal mixEthanol = totalEthanol.compareTo(BigDecimal.ZERO) > 0
                ? powerEthanol.divide(totalEthanol, 4, RoundingMode.HALF_UP).multiply(BigDecimal.valueOf(100))
                : BigDecimal.ZERO;

        Map<String, Object> mix = Map.of(
                "powerGasoline", mixGasoline.setScale(2, RoundingMode.HALF_UP),
                "powerEthanol", mixEthanol.setScale(2, RoundingMode.HALF_UP)
        );

        Map<String, Object> result = new HashMap<>();
        result.put("totals", totals);
        result.put("mix", mix);

        return toJson(result);
    }

    private static String toJson(Map<String, Object> data) {
        try {
            return new com.fasterxml.jackson.databind.ObjectMapper().writeValueAsString(data);
        } catch (Exception e) {
            throw new RuntimeException("Erro ao converter resposta em JSON", e);
        }
    }
}
