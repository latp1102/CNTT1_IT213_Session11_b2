package com.rickeipay.llm;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class LlmCostCalculatorTest {

    private final LlmCostCalculator calculator = new LlmCostCalculator();

    @Test void testCalculateCost_SmallInput() {
        BigDecimal cost = calculator.calculateCost(15000, 1200, "gemini-2.5-flash");
        assertEquals(new BigDecimal("0.00148500"), cost);
    }

    @Test void testCalculateCost_LargeInput() {
        BigDecimal cost = calculator.calculateCost(250000, 45000, "gemini-2.5-flash");
        assertEquals(new BigDecimal("0.03225000"), cost);
    }

@Test void testFormatCost() {
        BigDecimal cost = new BigDecimal("0.00148500");
        String formatted = calculator.formatCost(cost);
        assertEquals("$0.00148500", formatted);
    }
}