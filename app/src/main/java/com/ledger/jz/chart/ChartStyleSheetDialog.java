package com.ledger.jz.chart;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.android.material.button.MaterialButtonToggleGroup;

/**
 * Native Material 3 BottomSheet for switching chart styles live in ChartFragment.
 */
public final class ChartStyleSheetDialog {

    public interface OnStyleChangedListener {
        void onChartStyleChanged(int trendStyle, int breakdownStyle);
    }

    private ChartStyleSheetDialog() {
    }

    public static void show(@NonNull Context context, @NonNull OnStyleChangedListener listener) {
        BottomSheetDialog dialog = new BottomSheetDialog(context);
        View root = LayoutInflater.from(context).inflate(com.ledger.jz.R.layout.dialog_chart_style_sheet, null, false);
        dialog.setContentView(root);

        MaterialButtonToggleGroup tgTrend = root.findViewById(com.ledger.jz.R.id.tg_trend_style);
        MaterialButtonToggleGroup tgBreakdown = root.findViewById(com.ledger.jz.R.id.tg_breakdown_style);
        TextView tvTrendDesc = root.findViewById(com.ledger.jz.R.id.tv_trend_desc);
        TextView tvBreakdownDesc = root.findViewById(com.ledger.jz.R.id.tv_breakdown_desc);

        int currentTrend = ChartStyleConfig.getTrendStyle();
        int currentBreakdown = ChartStyleConfig.getBreakdownStyle();

        tgTrend.check(trendStyleToId(currentTrend));
        tgBreakdown.check(breakdownStyleToId(currentBreakdown));
        tvTrendDesc.setText(trendDescription(currentTrend));
        tvBreakdownDesc.setText(breakdownDescription(currentBreakdown));

        tgTrend.addOnButtonCheckedListener((group, checkedId, isChecked) -> {
            if (!isChecked) {
                return;
            }
            int nextTrend = idToTrendStyle(checkedId);
            ChartStyleConfig.setTrendStyle(nextTrend);
            tvTrendDesc.setText(trendDescription(nextTrend));
            listener.onChartStyleChanged(nextTrend, ChartStyleConfig.getBreakdownStyle());
        });

        tgBreakdown.addOnButtonCheckedListener((group, checkedId, isChecked) -> {
            if (!isChecked) {
                return;
            }
            int nextBreakdown = idToBreakdownStyle(checkedId);
            ChartStyleConfig.setBreakdownStyle(nextBreakdown);
            tvBreakdownDesc.setText(breakdownDescription(nextBreakdown));
            listener.onChartStyleChanged(ChartStyleConfig.getTrendStyle(), nextBreakdown);
        });

        dialog.show();
    }

    private static int trendStyleToId(int style) {
        if (style == ChartStyleConfig.TREND_CAPSULE) {
            return com.ledger.jz.R.id.btn_trend_capsule;
        }
        if (style == ChartStyleConfig.TREND_COMBO) {
            return com.ledger.jz.R.id.btn_trend_combo;
        }
        if (style == ChartStyleConfig.TREND_SHARP_LINE) {
            return com.ledger.jz.R.id.btn_trend_sharp;
        }
        return com.ledger.jz.R.id.btn_trend_curve;
    }

    private static int idToTrendStyle(int id) {
        if (id == com.ledger.jz.R.id.btn_trend_capsule) {
            return ChartStyleConfig.TREND_CAPSULE;
        }
        if (id == com.ledger.jz.R.id.btn_trend_combo) {
            return ChartStyleConfig.TREND_COMBO;
        }
        if (id == com.ledger.jz.R.id.btn_trend_sharp) {
            return ChartStyleConfig.TREND_SHARP_LINE;
        }
        return ChartStyleConfig.TREND_CURVE;
    }

    private static int breakdownStyleToId(int style) {
        if (style == ChartStyleConfig.BREAKDOWN_BAR) {
            return com.ledger.jz.R.id.btn_breakdown_bar;
        }
        if (style == ChartStyleConfig.BREAKDOWN_BUBBLE) {
            return com.ledger.jz.R.id.btn_breakdown_bubble;
        }
        return com.ledger.jz.R.id.btn_breakdown_pie;
    }

    private static int idToBreakdownStyle(int id) {
        if (id == com.ledger.jz.R.id.btn_breakdown_bar) {
            return ChartStyleConfig.BREAKDOWN_BAR;
        }
        if (id == com.ledger.jz.R.id.btn_breakdown_bubble) {
            return ChartStyleConfig.BREAKDOWN_BUBBLE;
        }
        return ChartStyleConfig.BREAKDOWN_PIE;
    }

    private static String trendDescription(int style) {
        if (style == ChartStyleConfig.TREND_CAPSULE) {
            return "极简圆角胶囊柱，柔和突出当月金额与高低对比";
        }
        if (style == ChartStyleConfig.TREND_COMBO) {
            return "极淡背景柱 + 平滑趋势细线，兼具柱图直觉与曲线顺滑";
        }
        if (style == ChartStyleConfig.TREND_SHARP_LINE) {
            return "利落金融直折线搭配空心节点与参考线，读数精准清晰";
        }
        return "原版无点平滑曲线搭配柔和面积渐变，清爽耐看";
    }

    private static String breakdownDescription(int style) {
        if (style == ChartStyleConfig.BREAKDOWN_BAR) {
            return "横向占比进度条搭配金额与百分比，主次排行更直观";
        }
        if (style == ChartStyleConfig.BREAKDOWN_BUBBLE) {
            return "按消费占比呈现比例气泡群，一眼定位核心消费重心";
        }
        return "经典空心圆环搭配右侧分类明细，结构均衡";
    }
}
