package com.ledger.jz;

import static org.junit.Assert.assertEquals;

import com.ledger.jz.chart.ChartStyleConfig;
import org.junit.Test;

public class ChartStyleConfigTest {

    @Test
    public void testFormatCompactAmount() {
        assertEquals("0", ChartStyleConfig.formatCompactAmount(0.0));
        assertEquals("18.5", ChartStyleConfig.formatCompactAmount(18.5));
        assertEquals("120", ChartStyleConfig.formatCompactAmount(120.0));
        assertEquals("2,300", ChartStyleConfig.formatCompactAmount(2299.85));
        assertEquals("-1,250", ChartStyleConfig.formatCompactAmount(-1250.0));
        assertEquals("1.3万", ChartStyleConfig.formatCompactAmount(12500.0));
        assertEquals("-2.5万", ChartStyleConfig.formatCompactAmount(-25000.0));
        assertEquals("1.2亿", ChartStyleConfig.formatCompactAmount(120000000.0));
    }
}
