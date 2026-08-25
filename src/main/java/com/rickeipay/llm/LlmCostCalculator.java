package com.rickeipay.llm;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class LlmCostCalculator {

    private static final BigDecimal INPUT_RATE = new BigDecimal("0.075");
    private static final BigDecimal OUTPUT_RATE = new BigDecimal("0.300");
    private static final BigDecimal MILLION = new BigDecimal("1000000");
    private static final int SCALE = 8;

    public BigDecimal calculateCost(long inputTokens, long outputTokens, String model) {
        BigDecimal inputCost = BigDecimal.valueOf(inputTokens)
                .divide(MILLION, SCALE + 10, RoundingMode.HALF_UP)
                .multiply(INPUT_RATE);

        BigDecimal outputCost = BigDecimal.valueOf(outputTokens)
                .divide(MILLION, SCALE + 10, RoundingMode.HALF_UP)
                .multiply(OUTPUT_RATE);

        BigDecimal totalCost = inputCost.add(outputCost);
        return totalCost.setScale(SCALE, RoundingMode.HALF_UP);
    }

    public String formatCost(BigDecimal cost) {
        return "$" + cost.setScale(SCALE, RoundingMode.HALF_UP)
                .toString();
    }
}