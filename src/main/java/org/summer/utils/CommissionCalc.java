package org.summer.utils;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class CommissionCalc {

    private static final BigDecimal THREE_CENTS = new BigDecimal("0.03");
    private static final BigDecimal FOUR_CENTS = new BigDecimal("0.04");
    private static final BigDecimal FIVE_CENTS = new BigDecimal("0.05");

    public static BigDecimal calculateGasolineCommission(BigDecimal powerGasolineTotal, BigDecimal powerGasolineMix) {

        BigDecimal commissionPerLiter = BigDecimal.ZERO;

        if (powerGasolineMix.compareTo(new BigDecimal("45")) >= 0 &&
                powerGasolineMix.compareTo(new BigDecimal("50")) < 0) {
            commissionPerLiter = FOUR_CENTS;
        }

        else if (powerGasolineMix.compareTo(new BigDecimal("50")) >= 0) {
            commissionPerLiter = FIVE_CENTS;
        }

        return powerGasolineTotal.multiply(commissionPerLiter)
                .setScale(2, RoundingMode.HALF_UP);
    }

    public static BigDecimal calculateEthanolCommission(BigDecimal powerEthanolTotal, BigDecimal powerEthanolMix) {

        BigDecimal commissionPerLiter = BigDecimal.ZERO;

        if (powerEthanolMix.compareTo(new BigDecimal("37")) >= 0 &&
                powerEthanolMix.compareTo(new BigDecimal("45")) < 0) {
            commissionPerLiter = THREE_CENTS;
        }

        else if (powerEthanolMix.compareTo(new BigDecimal("45")) >= 0 &&
                powerEthanolMix.compareTo(new BigDecimal("50")) < 0) {
            commissionPerLiter = FOUR_CENTS;
        }

        else if (powerEthanolMix.compareTo(new BigDecimal("50")) >= 0) {
            commissionPerLiter = FIVE_CENTS;
        }

        return powerEthanolTotal.multiply(commissionPerLiter)
                .setScale(2, RoundingMode.HALF_UP);
    }
}
