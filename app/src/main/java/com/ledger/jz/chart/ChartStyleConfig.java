package com.ledger.jz.chart;

import com.ledger.jz.entity.AppConfigEntity;
import java.util.Locale;

/**
 * Persists and reads user-selected chart display styles for both ChartFragment (1st-level)
 * and ChartListActivity (2nd-level).
 *
 * Trend styles (4):
 *   0 = 柔光曲线 (经典)
 *   1 = 胶囊柱
 *   2 = 柱线混合
 *   3 = 金融直折线
 *
 * Breakdown styles (3):
 *   0 = 经典圆环
 *   1 = 横向占比条
 *   2 = 气泡图
 */
public final class ChartStyleConfig {
    public static final String KEY_TREND_STYLE = "chart_trend_style";
    public static final String KEY_BREAKDOWN_STYLE = "chart_breakdown_style";

    public static final int TREND_CURVE = 0;      // 柔光曲线
    public static final int TREND_CAPSULE = 1;    // 胶囊柱
    public static final int TREND_COMBO = 2;      // 柱线混合
    public static final int TREND_SHARP_LINE = 3; // 金融直折线

    public static final int BREAKDOWN_PIE = 0;    // 经典圆环
    public static final int BREAKDOWN_BAR = 1;    // 横向占比条
    public static final int BREAKDOWN_BUBBLE = 2; // 气泡图

    private ChartStyleConfig() {
    }

    public static int getTrendStyle() {
        try {
            int val = AppConfigEntity.b(KEY_TREND_STYLE, TREND_CURVE);
            return (val >= TREND_CURVE && val <= TREND_SHARP_LINE) ? val : TREND_CURVE;
        } catch (Throwable ignored) {
            return TREND_CURVE;
        }
    }

    public static void setTrendStyle(int style) {
        int clamped = (style >= TREND_CURVE && style <= TREND_SHARP_LINE) ? style : TREND_CURVE;
        try {
            AppConfigEntity.d(clamped, KEY_TREND_STYLE);
        } catch (Throwable ignored) {
        }
    }

    public static int getBreakdownStyle() {
        try {
            int val = AppConfigEntity.b(KEY_BREAKDOWN_STYLE, BREAKDOWN_PIE);
            return (val >= BREAKDOWN_PIE && val <= BREAKDOWN_BUBBLE) ? val : BREAKDOWN_PIE;
        } catch (Throwable ignored) {
            return BREAKDOWN_PIE;
        }
    }

    public static void setBreakdownStyle(int style) {
        int clamped = (style >= BREAKDOWN_PIE && style <= BREAKDOWN_BUBBLE) ? style : BREAKDOWN_PIE;
        try {
            AppConfigEntity.d(clamped, KEY_BREAKDOWN_STYLE);
        } catch (Throwable ignored) {
        }
    }

    /**
     * Compact amount string for tight chart labels (never overflows narrow columns).
     */
    public static String formatCompactAmount(double amount) {
        double abs = Math.abs(amount);
        String prefix = amount < -0.005d ? "-" : "";
        if (abs >= 1.0E8d) {
            return String.format(Locale.US, "%s%.1f亿", prefix, abs / 1.0E8d);
        }
        if (abs >= 10000.0d) {
            return String.format(Locale.US, "%s%.1f万", prefix, abs / 10000.0d);
        }
        if (abs >= 1000.0d) {
            return String.format(Locale.US, "%s%,.0f", prefix, abs);
        }
        if (Math.abs(abs - Math.rint(abs)) < 0.005d) {
            return String.format(Locale.US, "%s%.0f", prefix, abs);
        }
        return String.format(Locale.US, "%s%.1f", prefix, abs);
    }
}
