package h3;

import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import androidx.core.content.ContextCompat;
import androidx.core.view.ViewCompat;
import com.ledger.jz.base.XxLoadingActivity;
import com.ledger.jz.setting.export.p;
import com.ledger.jz.widget.AmountTextView;
import com.github.mikephil.charting.charts.LineChart;
import com.github.mikephil.charting.charts.PieChart;
import com.github.mikephil.charting.components.LimitLine;
import com.github.mikephil.charting.components.XAxis;
import com.github.mikephil.charting.components.YAxis;
import com.github.mikephil.charting.data.LineDataSet;
import com.github.mikephil.charting.data.PieDataSet;
import com.github.mikephil.charting.data.PieEntry;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public abstract class j {
    public static PieDataSet a() {
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(new PieEntry(1.0f));
        return new PieDataSet(arrayList, null);
    }

    public static Drawable b(Context context, int i10) {
        if (i10 == com.ledger.jz.R.id.chart_speeding_line) {
            if (f1.b.s(27)) {
                return com.ledger.jz.core.state.d.f9447e ? ContextCompat.getDrawable(context, com.ledger.jz.R.drawable.line_chart_fade_red) : ContextCompat.getDrawable(context, com.ledger.jz.R.drawable.line_chart_fade_green);
            }
            return com.ledger.jz.core.state.d.f9447e ? new ColorDrawable(com.ledger.jz.core.util.c.a(context, com.ledger.jz.R.color.line_chart_red)) : new ColorDrawable(com.ledger.jz.core.util.c.a(context, com.ledger.jz.R.color.line_chart_green));
        }
        if (i10 != com.ledger.jz.R.id.chart_income_line) {
            return f1.b.s(27) ? ContextCompat.getDrawable(context, com.ledger.jz.R.drawable.line_chart_fade_balance) : new ColorDrawable(com.ledger.jz.core.util.c.a(context, com.ledger.jz.R.color.line_chart_blue));
        }
        if (f1.b.s(27)) {
            return com.ledger.jz.core.state.d.f9447e ? ContextCompat.getDrawable(context, com.ledger.jz.R.drawable.line_chart_fade_green) : ContextCompat.getDrawable(context, com.ledger.jz.R.drawable.line_chart_fade_red);
        }
        return com.ledger.jz.core.state.d.f9447e ? new ColorDrawable(com.ledger.jz.core.util.c.a(context, com.ledger.jz.R.color.line_chart_green)) : new ColorDrawable(com.ledger.jz.core.util.c.a(context, com.ledger.jz.R.color.line_chart_red));
    }

    public static ArrayList c(Context context, boolean z4) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(Integer.valueOf(context.getColor(com.ledger.jz.R.color.pie_chart_1)));
        arrayList.add(Integer.valueOf(context.getColor(com.ledger.jz.R.color.pie_chart_2)));
        arrayList.add(Integer.valueOf(context.getColor(com.ledger.jz.R.color.pie_chart_3)));
        arrayList.add(Integer.valueOf(context.getColor(com.ledger.jz.R.color.pie_chart_4)));
        arrayList.add(Integer.valueOf(context.getColor(com.ledger.jz.R.color.pie_chart_5)));
        arrayList.add(Integer.valueOf(context.getColor(com.ledger.jz.R.color.pie_chart_6)));
        arrayList.add(Integer.valueOf(context.getColor(com.ledger.jz.R.color.pie_chart_7)));
        if ((z4 && !com.ledger.jz.core.state.d.f9447e) || (!z4 && com.ledger.jz.core.state.d.f9447e)) {
            Collections.reverse(arrayList);
        }
        return arrayList;
    }

    public static ArrayList d(Context context, boolean z4) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(Integer.valueOf(context.getColor(com.ledger.jz.R.color.pie_chart_1)));
        arrayList.add(Integer.valueOf(context.getColor(com.ledger.jz.R.color.pie_chart_2)));
        arrayList.add(Integer.valueOf(context.getColor(com.ledger.jz.R.color.pie_chart_3)));
        arrayList.add(Integer.valueOf(context.getColor(com.ledger.jz.R.color.pie_chart_4)));
        arrayList.add(Integer.valueOf(context.getColor(com.ledger.jz.R.color.pie_chart_5)));
        arrayList.add(Integer.valueOf(context.getColor(com.ledger.jz.R.color.pie_chart_6)));
        arrayList.add(Integer.valueOf(context.getColor(com.ledger.jz.R.color.pie_chart_7)));
        if ((z4 && !com.ledger.jz.core.state.d.f9447e) || (!z4 && com.ledger.jz.core.state.d.f9447e)) {
            Collections.reverse(arrayList);
        }
        return arrayList;
    }

    public static void e(Context context, LimitLine limitLine) {
        limitLine.setLineWidth(1.0f);
        limitLine.enableDashedLine(10.0f, 10.0f, 0.0f);
        limitLine.setLabelPosition(LimitLine.LimitLabelPosition.LEFT_TOP);
        limitLine.setTextSize(10.0f);
        limitLine.setTextColor(com.ledger.jz.core.util.c.j(context));
        limitLine.setLineColor(com.ledger.jz.core.util.c.j(context));
    }

    public static void f(Context context, LineChart lineChart, boolean z4, boolean z7) {
        lineChart.getDescription().setEnabled(false);
        lineChart.setDrawGridBackground(false);
        lineChart.setDragEnabled(true);
        lineChart.setScaleEnabled(false);
        lineChart.setExtraBottomOffset(16.0f);
        lineChart.setExtraLeftOffset(4.0f);
        if (z4) {
            lineChart.setExtraRightOffset(32.0f);
        } else {
            lineChart.setTouchEnabled(false);
            lineChart.setExtraRightOffset(4.0f);
        }
        XAxis xAxis = lineChart.getXAxis();
        xAxis.setPosition(XAxis.XAxisPosition.BOTTOM);
        xAxis.setDrawGridLines(false);
        xAxis.setGranularity(1.0f);
        xAxis.setDrawAxisLine(false);
        xAxis.setTextSize(11.0f);
        xAxis.setTextColor(com.ledger.jz.core.util.c.f(context));
        xAxis.setLabelCount(25);
        YAxis axisLeft = lineChart.getAxisLeft();
        if (z7) {
            axisLeft.setEnabled(true);
            axisLeft.setDrawAxisLine(false);
            axisLeft.setDrawGridLines(true);
            axisLeft.setDrawLabels(true);
            axisLeft.setTextColor(com.ledger.jz.core.util.c.f(context));
            axisLeft.setGridColor(f6.e.b(context, a6.c.colorSurfaceVariant, ViewCompat.MEASURED_STATE_MASK));
            axisLeft.enableGridDashedLine(10.0f, 5.0f, 0.0f);
            axisLeft.setTextSize(9.0f);
            axisLeft.setTypeface(AmountTextView.getLightFont());
        } else {
            axisLeft.setEnabled(true);
            axisLeft.setDrawAxisLine(false);
            axisLeft.setDrawGridLines(false);
            axisLeft.setDrawLabels(false);
        }
        lineChart.getAxisRight().setEnabled(false);
        lineChart.getLegend().setEnabled(false);
    }

    public static void g(Context context, LineChart lineChart, LineDataSet lineDataSet) {
        lineDataSet.setDrawValues(true);
        lineDataSet.setDrawIcons(false);
        lineDataSet.setDrawCircles(false);
        lineDataSet.setMode(LineDataSet.Mode.HORIZONTAL_BEZIER);
        lineDataSet.setLineWidth(2.0f);
        lineDataSet.setDrawCircleHole(false);
        lineDataSet.setValueTextSize(12.0f);
        lineDataSet.setValueTextColor(com.ledger.jz.core.util.c.e(context));
        lineDataSet.enableDashedHighlightLine(10.0f, 5.0f, 0.0f);
        lineDataSet.setFillFormatter(new p(26, lineChart));
        if (lineChart.getId() == com.ledger.jz.R.id.chart_speeding_line) {
            if (com.ledger.jz.core.state.d.f9447e) {
                lineDataSet.setColor(context.getColor(com.ledger.jz.R.color.line_chart_red));
            } else {
                lineDataSet.setColor(context.getColor(com.ledger.jz.R.color.line_chart_green));
            }
        } else if (lineChart.getId() != com.ledger.jz.R.id.chart_income_line) {
            lineDataSet.setColor(context.getColor(com.ledger.jz.R.color.line_chart_blue));
        } else if (com.ledger.jz.core.state.d.f9447e) {
            lineDataSet.setColor(context.getColor(com.ledger.jz.R.color.line_chart_green));
        } else {
            lineDataSet.setColor(context.getColor(com.ledger.jz.R.color.line_chart_red));
        }
        lineDataSet.setDrawFilled(true);
        lineDataSet.setFillDrawable(b(context, lineChart.getId()));
        g gVar = new g();
        gVar.f6331b = true;
        lineDataSet.setValueFormatter(gVar);
        List values = lineDataSet.getValues();
        XAxis xAxis = lineChart.getXAxis();
        xAxis.setLabelCount(values.size());
        xAxis.setValueFormatter(new i(values, 0));
    }

    public static void h(Context context, LineDataSet lineDataSet, int i10, boolean z4) {
        lineDataSet.setDrawValues(false);
        lineDataSet.setDrawIcons(false);
        lineDataSet.setMode(LineDataSet.Mode.HORIZONTAL_BEZIER);
        lineDataSet.setLineWidth(2.0f);
        lineDataSet.setDrawHorizontalHighlightIndicator(false);
        lineDataSet.setHighLightColor(com.ledger.jz.core.util.c.f(context));
        lineDataSet.setDrawCircleHole(false);
        lineDataSet.setDrawCircles(lineDataSet.getValues().size() == 1);
        if (!z4) {
            int color = context.getColor(com.ledger.jz.R.color.bar_chart_1);
            int color2 = context.getColor(com.ledger.jz.R.color.bar_chart_2);
            if (i10 == com.ledger.jz.R.id.chart_speeding_line) {
                if (com.ledger.jz.core.state.d.f9447e) {
                    lineDataSet.setColor(color);
                    lineDataSet.setCircleColor(color);
                    return;
                } else {
                    lineDataSet.setColor(color2);
                    lineDataSet.setCircleColor(color2);
                    return;
                }
            }
            if (com.ledger.jz.core.state.d.f9447e) {
                lineDataSet.setColor(color2);
                lineDataSet.setCircleColor(color2);
                return;
            } else {
                lineDataSet.setColor(color);
                lineDataSet.setCircleColor(color);
                return;
            }
        }
        lineDataSet.setDrawFilled(true);
        lineDataSet.setFillDrawable(b(context, i10));
        if (i10 == com.ledger.jz.R.id.chart_speeding_line) {
            if (com.ledger.jz.core.state.d.f9447e) {
                lineDataSet.setColor(context.getColor(com.ledger.jz.R.color.line_chart_red));
                lineDataSet.setCircleColor(context.getColor(com.ledger.jz.R.color.line_chart_red));
                return;
            } else {
                lineDataSet.setColor(context.getColor(com.ledger.jz.R.color.line_chart_green));
                lineDataSet.setCircleColor(context.getColor(com.ledger.jz.R.color.line_chart_green));
                return;
            }
        }
        if (i10 != com.ledger.jz.R.id.chart_income_line) {
            lineDataSet.setColor(context.getColor(com.ledger.jz.R.color.line_chart_blue));
            lineDataSet.setCircleColor(context.getColor(com.ledger.jz.R.color.line_chart_blue));
        } else if (com.ledger.jz.core.state.d.f9447e) {
            lineDataSet.setColor(context.getColor(com.ledger.jz.R.color.line_chart_green));
            lineDataSet.setCircleColor(context.getColor(com.ledger.jz.R.color.line_chart_green));
        } else {
            lineDataSet.setColor(context.getColor(com.ledger.jz.R.color.line_chart_red));
            lineDataSet.setCircleColor(context.getColor(com.ledger.jz.R.color.line_chart_red));
        }
    }

    public static void i(Context context, PieChart pieChart) {
        pieChart.setUsePercentValues(false);
        pieChart.getDescription().setEnabled(false);
        pieChart.setRotationEnabled(false);
        pieChart.setHighlightPerTapEnabled(false);
        pieChart.setDrawEntryLabels(false);
        pieChart.setDrawRoundedSlices(false);
        pieChart.setHoleRadius(80.0f);
        pieChart.setHoleColor(0);
        pieChart.setCenterTextColor(com.ledger.jz.core.util.c.e(context));
        pieChart.setDragDecelerationFrictionCoef(0.95f);
        pieChart.setNoDataTextColor(com.ledger.jz.core.util.c.e(context));
        pieChart.setTouchEnabled(false);
        pieChart.getLegend().setEnabled(false);
    }

    public static void j(XxLoadingActivity xxLoadingActivity, PieChart pieChart) {
        pieChart.setUsePercentValues(true);
        pieChart.setExtraOffsets(16.0f, 16.0f, 16.0f, 16.0f);
        pieChart.getDescription().setEnabled(false);
        pieChart.setRotationEnabled(true);
        pieChart.setHighlightPerTapEnabled(false);
        pieChart.setDrawEntryLabels(false);
        pieChart.setDrawRoundedSlices(false);
        pieChart.setHoleRadius(55.0f);
        pieChart.setHoleColor(f6.e.b(xxLoadingActivity, a6.c.colorSurfaceContainerLow, ViewCompat.MEASURED_STATE_MASK));
        pieChart.setRotationAngle(45.0f);
        pieChart.setTransparentCircleRadius(60.0f);
        pieChart.setCenterTextColor(com.ledger.jz.core.util.c.d(xxLoadingActivity));
        pieChart.setDragDecelerationFrictionCoef(0.95f);
        pieChart.setNoDataTextColor(com.ledger.jz.core.util.c.j(xxLoadingActivity));
        pieChart.setTouchEnabled(true);
        pieChart.setEntryLabelColor(com.ledger.jz.core.util.c.i(xxLoadingActivity));
        pieChart.getLegend().setEnabled(false);
    }

    public static void k(Context context, PieDataSet pieDataSet, boolean z4) {
        pieDataSet.setDrawIcons(false);
        pieDataSet.setDrawValues(true);
        pieDataSet.setSliceSpace(0.0f);
        pieDataSet.setColors(d(context, z4));
        pieDataSet.setUsingSliceColorAsValueLineColor(true);
        pieDataSet.setYValuePosition(PieDataSet.ValuePosition.OUTSIDE_SLICE);
        pieDataSet.setValueTextSize(11.0f);
        pieDataSet.setValueTextColor(com.ledger.jz.core.util.c.d(context));
        pieDataSet.setValueLinePart1Length(0.4f);
        pieDataSet.setValueLinePart2Length(0.4f);
        pieDataSet.setSliceSpace(3.0f);
        pieDataSet.setValueFormatter(new f());
    }
}
