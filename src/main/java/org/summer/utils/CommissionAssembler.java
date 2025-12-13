package org.summer.utils;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;

public class CommissionAssembler {

    public static Map<String, Object> build(
            Map<String, BigDecimal> totals,
            Map<String, Object> mix
    ) {
        BigDecimal powerGasolineTotal = totals.getOrDefault("POWER_GASOLINE", BigDecimal.ZERO);
        BigDecimal powerGasolineMix = (BigDecimal)((Map<String, Object>) mix.get("mix")).get("powerGasoline");

        BigDecimal powerEthanolTotal = totals.getOrDefault("POWER_ETHANOL", BigDecimal.ZERO);
        BigDecimal powerEthanolMix = (BigDecimal)((Map<String, Object>) mix.get("mix")).get("powerEthanol");

        BigDecimal gasolineCommission =
                CommissionCalc.calculateGasolineCommission(powerGasolineTotal, powerGasolineMix);

        BigDecimal ethanolCommission =
                CommissionCalc.calculateEthanolCommission(powerEthanolTotal, powerEthanolMix);

        Map<String, Object> commission = Map.of(
                "gasoline", gasolineCommission,
                "ethanol", ethanolCommission
        );

        Map<String, Object> result = new HashMap<>();
        result.put("totals", totals);
        result.put("mix", mix.get("mix"));
        result.put("commission", commission);

        return result;
    }
}
