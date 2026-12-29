package com.ledger.jz.chart;

import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.Toolbar;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.ledger.base.activity.BaseApplication;
import com.ledger.base.adapter.BaseObjectRecyclerViewAdapter;
import com.ledger.jz.base.XxLoadingFragment;
import com.ledger.jz.chart.vm.ChartViewModel;
import com.ledger.jz.databinding.ChartFragmentBalanceBinding;
import com.ledger.jz.databinding.ChartFragmentBinding;
import com.ledger.jz.databinding.ChartFragmentIncomeBinding;
import com.ledger.jz.databinding.ChartFragmentSpeedingBinding;
import com.ledger.jz.databinding.ChartFragmentSummaryBinding;
import com.ledger.jz.databinding.ChartPieListItemBinding;
import com.ledger.jz.detail.search.vm.DetailFilterModel;
import com.ledger.jz.entity.AppConfigEntity;
import com.ledger.jz.entity.ChartSummaryEntity;
import com.ledger.jz.entity.HomeOrderConfig;
import com.ledger.jz.entity.HomeOrderModel;
import com.ledger.jz.widget.AmountTextView;
import com.github.mikephil.charting.animation.Easing;
import com.github.mikephil.charting.charts.HorizontalBarChart;
import com.github.mikephil.charting.components.LimitLine;
import com.github.mikephil.charting.components.XAxis;
import com.github.mikephil.charting.data.BarData;
import com.github.mikephil.charting.data.BarDataSet;
import com.github.mikephil.charting.data.BarEntry;
import com.github.mikephil.charting.data.Entry;
import com.github.mikephil.charting.data.LineData;
import com.github.mikephil.charting.data.LineDataSet;
import com.github.mikephil.charting.data.PieData;
import com.github.mikephil.charting.data.PieDataSet;
import com.github.mikephil.charting.data.PieEntry;
import com.google.android.material.card.MaterialCardView;
import com.google.android.material.tabs.TabLayout;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.greenrobot.eventbus.ThreadMode;
import com.ledger.jz.core.event.u;

/* JADX INFO: loaded from: classes3.dex */
public class ChartFragment extends XxLoadingFragment<ChartViewModel> {
    public static final int REQUEST_BOOK = 0;
    public ChartFragmentBalanceBinding mBalanceBinding;
    public ChartFragmentBinding mBinding;
    public ChartFragmentIncomeBinding mIncomeBinding;
    public MenuItem mMenuItem;
    public ChartFragmentSpeedingBinding mSpeedingBinding;
    public ChartFragmentSummaryBinding mSummaryBinding;
    private String mSpeedingMomSuffix = "";
    private String mIncomeMomSuffix = "";
    private List<PieEntry> mLastSpeedingPie;
    private List<PieEntry> mLastIncomePie;
    private List<Entry> mLastSpeedingLine;
    private List<Entry> mLastIncomeLine;
    private List<Entry> mLastBalanceLine;

    private int getSpeedingAccentColor(Context context) {
        return context.getColor(com.ledger.jz.core.state.d.f9447e ? com.ledger.jz.R.color.line_chart_red : com.ledger.jz.R.color.line_chart_green);
    }

    private int getIncomeAccentColor(Context context) {
        return context.getColor(com.ledger.jz.core.state.d.f9447e ? com.ledger.jz.R.color.line_chart_green : com.ledger.jz.R.color.line_chart_red);
    }

    private int getBalanceAccentColor(Context context) {
        return context.getColor(com.ledger.jz.R.color.line_chart_blue);
    }

    private void renderTrendViews(
            com.github.mikephil.charting.charts.LineChart lineChart,
            com.ledger.jz.chart.widget.CapsuleBarChartView capsuleView,
            com.ledger.jz.chart.widget.ComboBarLineChartView comboView,
            com.ledger.jz.chart.widget.SharpLineChartView sharpView,
            List<Entry> series,
            int accentColor,
            boolean animate) {
        int trendStyle = ChartStyleConfig.getTrendStyle();
        lineChart.setVisibility(trendStyle == ChartStyleConfig.TREND_CURVE ? View.VISIBLE : View.GONE);
        capsuleView.setVisibility(trendStyle == ChartStyleConfig.TREND_CAPSULE ? View.VISIBLE : View.GONE);
        comboView.setVisibility(trendStyle == ChartStyleConfig.TREND_COMBO ? View.VISIBLE : View.GONE);
        sharpView.setVisibility(trendStyle == ChartStyleConfig.TREND_SHARP_LINE ? View.VISIBLE : View.GONE);
        if (trendStyle == ChartStyleConfig.TREND_CAPSULE) {
            capsuleView.setChartData(series, accentColor, animate);
        } else if (trendStyle == ChartStyleConfig.TREND_COMBO) {
            comboView.setChartData(series, accentColor, animate);
        } else if (trendStyle == ChartStyleConfig.TREND_SHARP_LINE) {
            sharpView.setChartData(series, accentColor, animate);
        }
    }

    private void renderBreakdownViews(
            com.github.mikephil.charting.charts.PieChart pieChart,
            RecyclerView listView,
            com.ledger.jz.chart.widget.HorizontalRatioChartView ratioView,
            com.ledger.jz.chart.widget.BubbleRatioChartView bubbleView,
            View emptyView,
            List<PieEntry> list,
            boolean isSpeeding,
            boolean animate) {
        boolean isEmpty = k0.a.B(list);
        int breakdownStyle = ChartStyleConfig.getBreakdownStyle();
        if (breakdownStyle == ChartStyleConfig.BREAKDOWN_BAR) {
            pieChart.setVisibility(View.GONE);
            listView.setVisibility(View.GONE);
            bubbleView.setVisibility(View.GONE);
            if (isEmpty) {
                ratioView.setVisibility(View.GONE);
                emptyView.setVisibility(View.VISIBLE);
            } else {
                emptyView.setVisibility(View.GONE);
                ratioView.setVisibility(View.VISIBLE);
                ratioView.setChartData(list, isSpeeding, animate);
            }
        } else if (breakdownStyle == ChartStyleConfig.BREAKDOWN_BUBBLE) {
            pieChart.setVisibility(View.GONE);
            listView.setVisibility(View.GONE);
            ratioView.setVisibility(View.GONE);
            if (isEmpty) {
                bubbleView.setVisibility(View.GONE);
                emptyView.setVisibility(View.VISIBLE);
            } else {
                emptyView.setVisibility(View.GONE);
                bubbleView.setVisibility(View.VISIBLE);
                bubbleView.setChartData(list, isSpeeding, animate);
            }
        } else {
            ratioView.setVisibility(View.GONE);
            bubbleView.setVisibility(View.GONE);
            pieChart.setVisibility(View.VISIBLE);
            listView.setVisibility(isEmpty ? View.GONE : View.VISIBLE);
            emptyView.setVisibility(isEmpty ? View.VISIBLE : View.GONE);
        }
    }

    private void applyChartStyles(boolean animate) {
        Context context = getContext();
        if (context == null) {
            return;
        }
        if (this.mSpeedingBinding != null) {
            if (this.mLastSpeedingLine != null) {
                renderTrendViews(
                        this.mSpeedingBinding.chartSpeedingLine,
                        this.mSpeedingBinding.chartSpeedingCapsule,
                        this.mSpeedingBinding.chartSpeedingCombo,
                        this.mSpeedingBinding.chartSpeedingSharp,
                        this.mLastSpeedingLine,
                        getSpeedingAccentColor(context),
                        animate);
                if (ChartStyleConfig.getTrendStyle() == ChartStyleConfig.TREND_CURVE) {
                    if (animate) {
                        this.mSpeedingBinding.chartSpeedingLine.animateY(450);
                    } else {
                        this.mSpeedingBinding.chartSpeedingLine.invalidate();
                    }
                }
            }
            if (this.mLastSpeedingPie != null) {
                renderBreakdownViews(
                        this.mSpeedingBinding.chartSpeedingPie,
                        this.mSpeedingBinding.chartSpeedingList,
                        this.mSpeedingBinding.chartSpeedingRatio,
                        this.mSpeedingBinding.chartSpeedingBubble,
                        this.mSpeedingBinding.tvEmptySpeeding,
                        this.mLastSpeedingPie,
                        true,
                        animate);
                if (ChartStyleConfig.getBreakdownStyle() == ChartStyleConfig.BREAKDOWN_PIE && animate) {
                    this.mSpeedingBinding.chartSpeedingPie.animateY(600, Easing.EaseInOutQuad);
                }
            }
        }
        if (this.mIncomeBinding != null) {
            if (this.mLastIncomeLine != null) {
                renderTrendViews(
                        this.mIncomeBinding.chartIncomeLine,
                        this.mIncomeBinding.chartIncomeCapsule,
                        this.mIncomeBinding.chartIncomeCombo,
                        this.mIncomeBinding.chartIncomeSharp,
                        this.mLastIncomeLine,
                        getIncomeAccentColor(context),
                        animate);
                if (ChartStyleConfig.getTrendStyle() == ChartStyleConfig.TREND_CURVE) {
                    if (animate) {
                        this.mIncomeBinding.chartIncomeLine.animateY(450);
                    } else {
                        this.mIncomeBinding.chartIncomeLine.invalidate();
                    }
                }
            }
            if (this.mLastIncomePie != null) {
                renderBreakdownViews(
                        this.mIncomeBinding.chartIncomePie,
                        this.mIncomeBinding.chartIncomeList,
                        this.mIncomeBinding.chartIncomeRatio,
                        this.mIncomeBinding.chartIncomeBubble,
                        this.mIncomeBinding.tvEmptyIncome,
                        this.mLastIncomePie,
                        false,
                        animate);
                if (ChartStyleConfig.getBreakdownStyle() == ChartStyleConfig.BREAKDOWN_PIE && animate) {
                    this.mIncomeBinding.chartIncomePie.animateY(600, Easing.EaseInOutQuad);
                }
            }
        }
        if (this.mBalanceBinding != null && this.mLastBalanceLine != null) {
            renderTrendViews(
                    this.mBalanceBinding.chartBalanceLine,
                    this.mBalanceBinding.chartBalanceCapsule,
                    this.mBalanceBinding.chartBalanceCombo,
                    this.mBalanceBinding.chartBalanceSharp,
                    this.mLastBalanceLine,
                    getBalanceAccentColor(context),
                    animate);
            if (ChartStyleConfig.getTrendStyle() == ChartStyleConfig.TREND_CURVE) {
                if (animate) {
                    this.mBalanceBinding.chartBalanceLine.animateY(450);
                } else {
                    this.mBalanceBinding.chartBalanceLine.invalidate();
                }
            }
        }
    }

    private static float computePositiveAvg(List<Entry> list) {
        if (list == null || list.size() < 2) {
            return 0.0f;
        }
        float sum = 0.0f;
        int cnt = 0;
        for (Entry e : list) {
            if (e != null && e.getY() > 0.0f) {
                sum += e.getY();
                cnt++;
            }
        }
        return cnt > 0 ? (sum / cnt) : 0.0f;
    }

    private static String buildMomSuffix(List<Entry> list, boolean isMonthly) {
        if (!isMonthly || list == null || list.size() < 2) {
            return "";
        }
        float curr = list.get(list.size() - 1).getY();
        float prev = list.get(list.size() - 2).getY();
        if (curr <= 0.01f && prev <= 0.01f) {
            return "";
        }
        if (prev <= 0.01f) {
            return " · 上月无记录";
        }
        double pct = ((curr - prev) / (double) prev) * 100.0d;
        if (Math.abs(pct) < 0.1d) {
            return " · 较上月持平";
        }
        String sign = pct > 0 ? "+" : "";
        return String.format(java.util.Locale.US, " · 较上月 %s%.1f%%", sign, pct);
    }

    public static class PieItemAdapter extends BaseObjectRecyclerViewAdapter<PieEntry, PieItemViewHolder> {
        public final ArrayList<Integer> mColors;

        public PieItemAdapter(Context context, List<PieEntry> list, boolean z4) {
            super(context, list, 0);
            this.mColors = h3.j.d(context, z4);
        }

        /* JADX DEBUG: Method merged with bridge method: doBindViewHolder(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;II)V */
        public void doBindViewHolder(@NonNull PieItemViewHolder pieItemViewHolder, int i10, int i11) {
            PieEntry item = getItem(i10);
            pieItemViewHolder.mBinding.tvName.setText(item.getLabel());
            pieItemViewHolder.mBinding.tvAmount.setText(com.ledger.jz.utils.b.e(((Double) item.getData()).doubleValue()));
            ImageView imageView = pieItemViewHolder.mBinding.imgIcon;
            ArrayList<Integer> arrayList = this.mColors;
            imageView.setImageTintList(ColorStateList.valueOf(arrayList.get(i10 % arrayList.size()).intValue()));
        }

        /* JADX DEBUG: Method merged with bridge method: doCreateViewHolder(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$ViewHolder; */
        @NonNull
        public PieItemViewHolder doCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
            return new PieItemViewHolder(LayoutInflater.from(this.mContext).inflate(com.ledger.jz.R.layout.chart_pie_list_item, viewGroup, false));
        }
    }

    public static class PieItemViewHolder extends RecyclerView.ViewHolder {
        ChartPieListItemBinding mBinding;

        public PieItemViewHolder(@NonNull View view) {
            super(view);
            this.mBinding = ChartPieListItemBinding.bind(view);
        }
    }

    public void initContentLayout(boolean z4) {
        MaterialCardView root;
        j7.c.a("chart initContentLayout " + z4);
        HomeOrderConfig homeOrderConfigC = com.ledger.jz.core.state.d.s().c();
        if (!z4) {
            this.mBinding.contentLayout.removeAllViews();
        }
        int dimensionPixelSize = getResources().getDimensionPixelSize(com.ledger.jz.R.dimen.content_margin);
        int dimensionPixelSize2 = getResources().getDimensionPixelSize(com.ledger.jz.R.dimen.card_margin);
        List<HomeOrderModel> list = homeOrderConfigC.list;
        int size = list.size();
        int i10 = 0;
        while (i10 < size) {
            int i11 = list.get(i10).type;
            if (i11 == 4) {
                if (z4) {
                    this.mSpeedingBinding = ChartFragmentSpeedingBinding.inflate(getLayoutInflater());
                }
                root = this.mSpeedingBinding.getRoot();
            } else if (i11 == 5) {
                if (z4) {
                    this.mIncomeBinding = ChartFragmentIncomeBinding.inflate(getLayoutInflater());
                }
                root = this.mIncomeBinding.getRoot();
            } else if (i11 == 6) {
                if (z4) {
                    this.mBalanceBinding = ChartFragmentBalanceBinding.inflate(getLayoutInflater());
                }
                root = this.mBalanceBinding.getRoot();
            } else if (i11 == 7) {
                if (z4) {
                    this.mSummaryBinding = ChartFragmentSummaryBinding.inflate(getLayoutInflater());
                }
                root = this.mSummaryBinding.getRoot();
            } else {
                root = null;
            }
            if (root != null) {
                this.mBinding.contentLayout.addView(root);
                com.ledger.jz.core.util.j.g(root, dimensionPixelSize, i10 == 0 ? dimensionPixelSize : dimensionPixelSize2, dimensionPixelSize);
            }
            i10++;
        }
        com.ledger.jz.ui.UiLayouts.chart(this, (ChartViewModel)getViewModel());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void selectBook() {
        o1.a.w(getXxActivity(), 10, new h(this, 1), null, true);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v1, resolved type: ViewModel */
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void showSummaryDialog() {
        if (getActivity() != null) {
            ChartSummaryEntity value = ((ChartViewModel) getViewModel()).getChartSummaryData().getValue();
            Bundle bundle = new Bundle();
            bundle.putParcelable("init", value);
            ChartSummaryDialog chartSummaryDialog = new ChartSummaryDialog(getActivity(), bundle);
            chartSummaryDialog.setListener(new i(this));
            chartSummaryDialog.show();
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: ViewModel */
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void startListActivity(int i10) {
        DetailFilterModel detailFilterModel;
        ChartViewModel chartViewModel = (ChartViewModel) getViewModel();
        if (chartViewModel.isDefBook()) {
            detailFilterModel = null;
        } else {
            detailFilterModel = new DetailFilterModel();
            detailFilterModel.f1458f = chartViewModel.getBook();
        }
        ChartListActivity.start(getActivity(), i10, chartViewModel.isYearDate(), this.mBinding.layoutTitle.tvTitle.getText().toString(), chartViewModel.getStartDate(), chartViewModel.getEndDate(), chartViewModel.isCustomDate(), true, detailFilterModel, 0, -1L, null);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r10v10, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r2v4, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r4v0, resolved type: ViewModel */
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void updateBalanceBar(List<BarEntry> list) {
        this.mBalanceBinding.balanceText.setText(((ChartViewModel) getViewModel()).getBalanceText());
        if (k0.a.B(list)) {
            this.mBalanceBinding.balanceEmptyView.setVisibility(0);
            this.mBalanceBinding.chartBalanceBar.setVisibility(4);
            return;
        }
        this.mBalanceBinding.balanceEmptyView.setVisibility(8);
        this.mBalanceBinding.chartBalanceBar.setVisibility(0);
        BarDataSet barDataSet = new BarDataSet(list, null);
        Context context = getContext();
        HorizontalBarChart horizontalBarChart = this.mBalanceBinding.chartBalanceBar;
        double sumSpeedingTotal = ((ChartViewModel) getViewModel()).getSumSpeedingTotal();
        double sumIncomeTotal = ((ChartViewModel) getViewModel()).getSumIncomeTotal();
        int[] iArr = new int[3];
        if (com.ledger.jz.core.state.d.f9447e) {
            iArr[0] = context.getColor(com.ledger.jz.R.color.bar_chart_1);
            iArr[1] = context.getColor(com.ledger.jz.R.color.bar_chart_2);
        } else {
            iArr[0] = context.getColor(com.ledger.jz.R.color.bar_chart_2);
            iArr[1] = context.getColor(com.ledger.jz.R.color.bar_chart_1);
        }
        if (sumSpeedingTotal > sumIncomeTotal) {
            iArr[2] = com.ledger.jz.core.util.c.f(context);
        } else {
            iArr[2] = context.getColor(com.ledger.jz.R.color.bar_chart_3);
        }
        barDataSet.setColors(iArr);
        barDataSet.setDrawValues(true);
        barDataSet.setValueTextColor(com.ledger.jz.core.util.c.e(context));
        barDataSet.setValueTextSize(12.0f);
        barDataSet.setValueTypeface(AmountTextView.getFont());
        h3.g gVar = new h3.g();
        gVar.f6330a = sumSpeedingTotal > sumIncomeTotal;
        barDataSet.setValueFormatter(gVar);
        ArrayList arrayList = new ArrayList();
        arrayList.add(barDataSet);
        BarData barData = new BarData(arrayList);
        barData.setBarWidth(0.3f);
        this.mBalanceBinding.chartBalanceBar.setData(barData);
        if (((ChartViewModel) getViewModel()).isShowAnim() && getUserVisibleHint()) {
            this.mBalanceBinding.chartBalanceBar.animateY(600);
        } else {
            this.mBalanceBinding.chartBalanceBar.invalidate();
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v13, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r1v16, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r1v18, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r1v3, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r2v6, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r8v5, resolved type: ViewModel */
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void updateBalanceLine(List<Entry> list) {
        this.mBalanceBinding.chartBalanceLine.getAxisLeft().removeAllLimitLines();
        if (((ChartViewModel) getViewModel()).isYearDate() && !((ChartViewModel) getViewModel()).isCustomDate()) {
            float sumIncomeTotal = (float) (((ChartViewModel) getViewModel()).getSumIncomeTotal() - ((ChartViewModel) getViewModel()).getSumSpeedingTotal());
            if (sumIncomeTotal != 0.0f) {
                float avgMonth = sumIncomeTotal / ((ChartViewModel) getViewModel()).getAvgMonth();
                LimitLine limitLine = new LimitLine(avgMonth, getString(com.ledger.jz.R.string.chart_avg, com.ledger.jz.utils.b.g(avgMonth)));
                h3.j.e(getContext(), limitLine);
                this.mBalanceBinding.chartBalanceLine.getAxisLeft().addLimitLine(limitLine);
            }
        } else if (list != null) {
            Iterator<Entry> it = list.iterator();
            while (it.hasNext()) {
                if (it.next().getY() < 0.0f) {
                    LimitLine limitLine2 = new LimitLine(0.0f, "0");
                    h3.j.e(getContext(), limitLine2);
                    this.mBalanceBinding.chartBalanceLine.getAxisLeft().addLimitLine(limitLine2);
                    break;
                }
            }
        }
        this.mLastBalanceLine = list;
        this.mBalanceBinding.chartBalanceLine.setVisibility(0);
        LineDataSet lineDataSet = new LineDataSet(list, null);
        h3.j.g(getContext(), this.mBalanceBinding.chartBalanceLine, lineDataSet);
        ArrayList arrayList = new ArrayList();
        arrayList.add(lineDataSet);
        this.mBalanceBinding.chartBalanceLine.setData(new LineData(arrayList));
        boolean showAnim = ((ChartViewModel) getViewModel()).isShowAnim() && getUserVisibleHint();
        Context ctxBal = getContext();
        if (ctxBal != null) {
            renderTrendViews(
                    this.mBalanceBinding.chartBalanceLine,
                    this.mBalanceBinding.chartBalanceCapsule,
                    this.mBalanceBinding.chartBalanceCombo,
                    this.mBalanceBinding.chartBalanceSharp,
                    list,
                    getBalanceAccentColor(ctxBal),
                    showAnim);
        }
        if (ChartStyleConfig.getTrendStyle() == ChartStyleConfig.TREND_CURVE) {
            if (showAnim) {
                this.mBalanceBinding.chartBalanceLine.animateY(600);
            } else {
                this.mBalanceBinding.chartBalanceLine.invalidate();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateChartSummary(ChartSummaryEntity chartSummaryEntity) {
        if (chartSummaryEntity == null) {
            this.mSummaryBinding.getRoot().setVisibility(8);
            return;
        }
        this.mSummaryBinding.getRoot().setVisibility(0);
        if (TextUtils.isEmpty(chartSummaryEntity.value)) {
            this.mSummaryBinding.tvAddSummary.setVisibility(0);
            this.mSummaryBinding.layoutSummary.setVisibility(8);
        } else {
            this.mSummaryBinding.tvAddSummary.setVisibility(8);
            this.mSummaryBinding.layoutSummary.setVisibility(0);
            this.mSummaryBinding.tvSummary.setText(chartSummaryEntity.value);
        }
    }

    public void updateChartTip() {
        if (AppConfigEntity.a("chart_click_tip", false)) {
            this.mSpeedingBinding.layoutTip.getRoot().setVisibility(8);
        } else {
            this.mSpeedingBinding.layoutTip.getRoot().setVisibility(8);
            this.mSpeedingBinding.layoutTip.tvTip.setText(com.ledger.jz.R.string.detail_chart_tip);
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r1v2, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public void updateFilterBtn() {
        if (((ChartViewModel) getViewModel()).isDefBook() || com.ledger.jz.core.db.q.c() <= 1) {
            MenuItem menuItem = this.mMenuItem;
            if (menuItem != null) {
                menuItem.setIcon(com.ledger.jz.R.drawable.ic_book_outline);
            }
            this.mBinding.layoutBook.setVisibility(8);
            return;
        }
        MenuItem menuItem2 = this.mMenuItem;
        if (menuItem2 != null) {
            menuItem2.setIcon(com.ledger.jz.R.drawable.ic_book_check_outline);
        }
        this.mBinding.tvBook.setText(((ChartViewModel) getViewModel()).getBookName());
        this.mBinding.layoutBook.setVisibility(0);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v11, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r1v14, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r1v3, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r2v2, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r7v5, resolved type: ViewModel */
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void updateIncomeLine(List<Entry> list) {
        this.mIncomeBinding.chartIncomeLine.getAxisLeft().removeAllLimitLines();
        ChartViewModel vmInc = (ChartViewModel) getViewModel();
        boolean isMonthlyInc = !vmInc.isYearDate() && !vmInc.isCustomDate();
        if (vmInc.isYearDate() && !vmInc.isCustomDate()) {
            float sumIncomeTotal = (float) vmInc.getSumIncomeTotal();
            if (sumIncomeTotal > 0.0f) {
                float avgMonth = sumIncomeTotal / vmInc.getAvgMonth();
                LimitLine limitLine = new LimitLine(avgMonth, getString(com.ledger.jz.R.string.chart_avg, com.ledger.jz.utils.b.g(avgMonth)));
                h3.j.e(getContext(), limitLine);
                this.mIncomeBinding.chartIncomeLine.getAxisLeft().addLimitLine(limitLine);
            }
        }
        this.mLastIncomeLine = list;
        this.mIncomeMomSuffix = buildMomSuffix(list, isMonthlyInc);
        this.mIncomeBinding.incomeText.setText(vmInc.getIncomeText() + this.mIncomeMomSuffix);
        this.mIncomeBinding.chartIncomeLine.setVisibility(0);
        LineDataSet lineDataSet = new LineDataSet(list, null);
        h3.j.g(getContext(), this.mIncomeBinding.chartIncomeLine, lineDataSet);
        ArrayList arrayList = new ArrayList();
        arrayList.add(lineDataSet);
        this.mIncomeBinding.chartIncomeLine.setData(new LineData(arrayList));
        boolean showAnim = ((ChartViewModel) getViewModel()).isShowAnim() && getUserVisibleHint();
        Context ctxInc = getContext();
        if (ctxInc != null) {
            renderTrendViews(
                    this.mIncomeBinding.chartIncomeLine,
                    this.mIncomeBinding.chartIncomeCapsule,
                    this.mIncomeBinding.chartIncomeCombo,
                    this.mIncomeBinding.chartIncomeSharp,
                    list,
                    getIncomeAccentColor(ctxInc),
                    showAnim);
        }
        if (ChartStyleConfig.getTrendStyle() == ChartStyleConfig.TREND_CURVE) {
            if (showAnim) {
                this.mIncomeBinding.chartIncomeLine.animateY(600);
            } else {
                this.mIncomeBinding.chartIncomeLine.invalidate();
            }
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v3, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r5v0, resolved type: ViewModel */
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void updateIncomePie(List<PieEntry> list) {
        this.mIncomeBinding.incomeLoading.hide();
        this.mIncomeBinding.incomeText.setText(((ChartViewModel) getViewModel()).getIncomeText() + this.mIncomeMomSuffix);
        PieDataSet pieDataSetA = k0.a.B(list) ? h3.j.a() : new PieDataSet(list, null);
        this.mIncomeBinding.chartIncomePie.setCenterText(getString(com.ledger.jz.R.string.chart_pie_center_text_income, com.ledger.jz.utils.b.g(((ChartViewModel) getViewModel()).getSumIncome())));
        Context context = getContext();
        pieDataSetA.setDrawIcons(false);
        pieDataSetA.setDrawValues(false);
        pieDataSetA.setSliceSpace(0.0f);
        pieDataSetA.setColors(h3.j.d(context, false));
        pieDataSetA.setUsingSliceColorAsValueLineColor(true);
        this.mIncomeBinding.chartIncomePie.setData(new PieData(pieDataSetA));
        if (((ChartViewModel) getViewModel()).isShowAnim() && getUserVisibleHint()) {
            this.mIncomeBinding.chartIncomePie.animateY(1000, Easing.EaseInOutQuad);
        } else {
            this.mIncomeBinding.chartIncomePie.invalidate();
        }
        this.mLastIncomePie = list;
        this.mIncomeBinding.chartIncomeList.setAdapter(new PieItemAdapter(getContext(), list, false));
        boolean showAnim = ((ChartViewModel) getViewModel()).isShowAnim() && getUserVisibleHint();
        renderBreakdownViews(
                this.mIncomeBinding.chartIncomePie,
                this.mIncomeBinding.chartIncomeList,
                this.mIncomeBinding.chartIncomeRatio,
                this.mIncomeBinding.chartIncomeBubble,
                this.mIncomeBinding.tvEmptyIncome,
                list,
                false,
                showAnim);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v11, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r0v14, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r0v5, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r2v3, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r7v5, resolved type: ViewModel */
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void updateSpeedingLine(List<Entry> list) {
        this.mSpeedingBinding.chartSpeedingLine.setVisibility(0);
        this.mSpeedingBinding.chartSpeedingLine.getAxisLeft().removeAllLimitLines();
        ChartViewModel vmSpd = (ChartViewModel) getViewModel();
        boolean isMonthlySpd = !vmSpd.isYearDate() && !vmSpd.isCustomDate();
        if (vmSpd.isYearDate() && !vmSpd.isCustomDate()) {
            float sumSpeedingTotal = (float) vmSpd.getSumSpeedingTotal();
            if (sumSpeedingTotal > 0.0f) {
                float avgMonth = sumSpeedingTotal / vmSpd.getAvgMonth();
                LimitLine limitLine = new LimitLine(avgMonth, getString(com.ledger.jz.R.string.chart_avg, com.ledger.jz.utils.b.g(avgMonth)));
                h3.j.e(getContext(), limitLine);
                this.mSpeedingBinding.chartSpeedingLine.getAxisLeft().addLimitLine(limitLine);
            }
        }
        this.mLastSpeedingLine = list;
        this.mSpeedingMomSuffix = buildMomSuffix(list, isMonthlySpd);
        this.mSpeedingBinding.speedingText.setText(vmSpd.getSpeedingText() + this.mSpeedingMomSuffix);
        LineDataSet lineDataSet = new LineDataSet(list, null);
        h3.j.g(getContext(), this.mSpeedingBinding.chartSpeedingLine, lineDataSet);
        ArrayList arrayList = new ArrayList();
        arrayList.add(lineDataSet);
        this.mSpeedingBinding.chartSpeedingLine.setData(new LineData(arrayList));
        boolean showAnim = ((ChartViewModel) getViewModel()).isShowAnim() && getUserVisibleHint();
        Context ctxSpd = getContext();
        if (ctxSpd != null) {
            renderTrendViews(
                    this.mSpeedingBinding.chartSpeedingLine,
                    this.mSpeedingBinding.chartSpeedingCapsule,
                    this.mSpeedingBinding.chartSpeedingCombo,
                    this.mSpeedingBinding.chartSpeedingSharp,
                    list,
                    getSpeedingAccentColor(ctxSpd),
                    showAnim);
        }
        if (ChartStyleConfig.getTrendStyle() == ChartStyleConfig.TREND_CURVE) {
            if (showAnim) {
                this.mSpeedingBinding.chartSpeedingLine.animateY(600);
            } else {
                this.mSpeedingBinding.chartSpeedingLine.invalidate();
            }
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v5, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r5v0, resolved type: ViewModel */
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void updateSpeedingPie(List<PieEntry> list) {
        this.mSpeedingBinding.speedingLoading.hide();
        this.mSpeedingBinding.speedingText.setText(((ChartViewModel) getViewModel()).getSpeedingText() + this.mSpeedingMomSuffix);
        PieDataSet pieDataSetA = k0.a.B(list) ? h3.j.a() : new PieDataSet(list, null);
        this.mSpeedingBinding.chartSpeedingPie.setCenterText(getString(com.ledger.jz.R.string.chart_pie_center_text_speeding, com.ledger.jz.utils.b.g(((ChartViewModel) getViewModel()).getSumSpeeding())));
        Context context = getContext();
        pieDataSetA.setDrawIcons(false);
        pieDataSetA.setDrawValues(false);
        pieDataSetA.setSliceSpace(0.0f);
        pieDataSetA.setColors(h3.j.d(context, true));
        pieDataSetA.setUsingSliceColorAsValueLineColor(true);
        this.mSpeedingBinding.chartSpeedingPie.setData(new PieData(pieDataSetA));
        if (((ChartViewModel) getViewModel()).isShowAnim() && getUserVisibleHint()) {
            this.mSpeedingBinding.chartSpeedingPie.animateY(1000, Easing.EaseInOutQuad);
        } else {
            this.mSpeedingBinding.chartSpeedingPie.invalidate();
        }
        this.mLastSpeedingPie = list;
        this.mSpeedingBinding.chartSpeedingList.setAdapter(new PieItemAdapter(getContext(), list, true));
        boolean showAnim = ((ChartViewModel) getViewModel()).isShowAnim() && getUserVisibleHint();
        renderBreakdownViews(
                this.mSpeedingBinding.chartSpeedingPie,
                this.mSpeedingBinding.chartSpeedingList,
                this.mSpeedingBinding.chartSpeedingRatio,
                this.mSpeedingBinding.chartSpeedingBubble,
                this.mSpeedingBinding.tvEmptySpeeding,
                list,
                true,
                showAnim);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r2v1, resolved type: ViewModel */
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void updateTitle(String str) {
        this.mBinding.layoutTitle.tvTitle.setText(str);
        ((ChartViewModel) getViewModel()).setShowAnim(true);
    }
    public View inflateLayoutView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup) {
        ChartFragmentBinding chartFragmentBindingInflate = ChartFragmentBinding.inflate(layoutInflater, viewGroup, false);
        this.mBinding = chartFragmentBindingInflate;
        return chartFragmentBindingInflate.getRoot();
    }

    /* JADX DEBUG: Method merged with bridge method: initView(Landroid/view/View;Lcom/ledger/base/activity/BaseViewModel;)V */
    public void initView(View view, ChartViewModel chartViewModel) {
        initContentLayout(true);
        this.mBinding.layoutTitle.swipeLayout.setOnSwipeListener(new i(this));
        this.mBinding.toolbar.setNavigationOnClickListener(new d(this, 7));
        this.mBinding.toolbar.setOnMenuItemClickListener(new Toolbar.OnMenuItemClickListener() { // from class: com.ledger.jz.chart.ChartFragment.10
            public boolean onMenuItemClick(MenuItem menuItem) {
                if (menuItem.getItemId() != com.ledger.jz.R.id.action_filter) {
                    return false;
                }
                ChartFragment.this.selectBook();
                return true;
            }
        });
        this.mBinding.layoutBook.setOnClickListener(new d(this, 0));
        this.mMenuItem = this.mBinding.toolbar.getMenu().findItem(com.ledger.jz.R.id.action_filter);
        updateFilterBtn();
        this.mBinding.layoutTitle.tvTitle.setMaxWidth(f1.b.m() - f1.b.j(BaseApplication.f1092a, 224.0f));
        updateTitle(chartViewModel.getTitle());
        this.mBinding.layoutTitle.tvTitle.setOnClickListener(new e(this, chartViewModel, 0));
        this.mBinding.layoutTitle.imgLeft.setOnClickListener(new e(this, chartViewModel, 1));
        this.mBinding.layoutTitle.imgRight.setOnClickListener(new e(this, chartViewModel, 2));
        this.mBinding.layoutTitle.imgLeft.setVisibility(chartViewModel.isCustomDate() ? 8 : 0);
        this.mBinding.layoutTitle.imgRight.setVisibility(chartViewModel.isCustomDate() ? 8 : 0);
        this.mSpeedingBinding.chartSpeedingList.setLayoutManager(new LinearLayoutManager(getContext()));
        this.mIncomeBinding.chartIncomeList.setLayoutManager(new LinearLayoutManager(getContext()));
        ChartFragmentSpeedingBinding chartFragmentSpeedingBinding = this.mSpeedingBinding;
        chartFragmentSpeedingBinding.chartSpeedingList.setEmptyView(chartFragmentSpeedingBinding.tvEmptySpeeding);
        ChartFragmentIncomeBinding chartFragmentIncomeBinding = this.mIncomeBinding;
        chartFragmentIncomeBinding.chartIncomeList.setEmptyView(chartFragmentIncomeBinding.tvEmptyIncome);
        Context context = getContext();
        h3.j.i(context, this.mSpeedingBinding.chartSpeedingPie);
        h3.j.i(context, this.mIncomeBinding.chartIncomePie);
        HorizontalBarChart horizontalBarChart = this.mBalanceBinding.chartBalanceBar;
        horizontalBarChart.setDrawBarShadow(false);
        horizontalBarChart.setDrawValueAboveBar(true);
        horizontalBarChart.getDescription().setEnabled(false);
        horizontalBarChart.setDrawGridBackground(false);
        horizontalBarChart.setTouchEnabled(false);
        horizontalBarChart.getAxisLeft().setEnabled(false);
        horizontalBarChart.getAxisRight().setEnabled(false);
        horizontalBarChart.getLegend().setEnabled(false);
        horizontalBarChart.setFitBars(true);
        horizontalBarChart.setExtraOffsets(-2.0f, 8.0f, 64.0f, 8.0f);
        horizontalBarChart.getAxisLeft().setAxisMinimum(0.0f);
        XAxis xAxis = horizontalBarChart.getXAxis();
        xAxis.setPosition(XAxis.XAxisPosition.BOTTOM);
        xAxis.setDrawAxisLine(false);
        xAxis.setDrawGridLines(false);
        xAxis.setLabelCount(3);
        xAxis.setGranularity(1.0f);
        xAxis.setTextColor(com.ledger.jz.core.util.c.j(context));
        xAxis.setTextSize(13.5f);
        xAxis.setAxisMaximum(2.5f);
        xAxis.setAxisMinimum(-0.5f);
        xAxis.setXOffset(10.0f);
        ArrayList arrayList = new ArrayList(3);
        arrayList.add(context.getString(com.ledger.jz.R.string.balance));
        arrayList.add(context.getString(com.ledger.jz.R.string.income));
        arrayList.add(context.getString(com.ledger.jz.R.string.speeding));
        xAxis.setValueFormatter(new h3.i(arrayList, 1));
        h3.j.f(context, this.mSpeedingBinding.chartSpeedingLine, false, false);
        h3.j.f(context, this.mIncomeBinding.chartIncomeLine, false, false);
        h3.j.f(context, this.mBalanceBinding.chartBalanceLine, false, false);
        if (com.ledger.jz.core.state.d.f9447e) {
            com.ledger.jz.core.util.j.d(this.mSpeedingBinding.speedingText, com.ledger.jz.R.drawable.ic_circle_small, context.getColor(com.ledger.jz.R.color.pie_chart_1));
            com.ledger.jz.core.util.j.d(this.mIncomeBinding.incomeText, com.ledger.jz.R.drawable.ic_circle_small, context.getColor(com.ledger.jz.R.color.pie_chart_7));
        } else {
            com.ledger.jz.core.util.j.d(this.mSpeedingBinding.speedingText, com.ledger.jz.R.drawable.ic_circle_small, context.getColor(com.ledger.jz.R.color.pie_chart_7));
            com.ledger.jz.core.util.j.d(this.mIncomeBinding.incomeText, com.ledger.jz.R.drawable.ic_circle_small, context.getColor(com.ledger.jz.R.color.pie_chart_1));
        }
        this.mSpeedingBinding.tabSpeeding.addOnTabSelectedListener(new f(this, chartViewModel, 0));
        this.mIncomeBinding.tabIncome.addOnTabSelectedListener(new f(this, chartViewModel, 1));
        d dVar = new d(this, 1);
        this.mSpeedingBinding.chartSpeedingPieLayout.setOnClickListener(dVar);
        this.mSpeedingBinding.speedingText.setOnClickListener(dVar);
        this.mSpeedingBinding.cardSpeedingEveryMonth.setOnClickListener(new d(this, 2));
        View.OnClickListener chartStyleClick = v -> {
            Context ctx = getContext();
            if (ctx != null) {
                ChartStyleSheetDialog.show(ctx, (trendStyle, breakdownStyle) -> applyChartStyles(true));
            }
        };
        this.mSpeedingBinding.btnChartStyleSpeeding.setOnClickListener(chartStyleClick);
        d dVar2 = new d(this, 3);
        this.mIncomeBinding.layoutIncomePie.setOnClickListener(dVar2);
        this.mIncomeBinding.incomeText.setOnClickListener(dVar2);
        this.mIncomeBinding.cardIncomeEveryMonth.setOnClickListener(new d(this, 4));
        this.mIncomeBinding.btnChartStyleIncome.setOnClickListener(chartStyleClick);
        d dVar3 = new d(this, 5);
        this.mBalanceBinding.cardBalance.setOnClickListener(dVar3);
        this.mBalanceBinding.balanceText.setOnClickListener(dVar3);
        this.mBalanceBinding.cardBalanceEveryMonth.setOnClickListener(new d(this, 6));
        this.mBalanceBinding.btnChartStyleBalance.setOnClickListener(chartStyleClick);
        e eVar = new e(this, chartViewModel, 3);
        this.mSummaryBinding.tvAddSummary.setOnClickListener(eVar);
        this.mSummaryBinding.layoutSummary.setOnClickListener(eVar);
        updateChartTip();
        this.mBinding.getRoot().post(new h(this, 0));
    
        com.ledger.jz.ui.UiLayouts.chart(this, chartViewModel);
    }

    /* JADX DEBUG: Method merged with bridge method: initViewModel()Lcom/ledger/base/activity/BaseViewModel; */
    public ChartViewModel initViewModel() {
        ChartViewModel chartViewModel = (ChartViewModel) new ViewModelProvider(this).get(ChartViewModel.class);
        chartViewModel.getChartSummaryData().observe(this, new Observer<ChartSummaryEntity>() { // from class: com.ledger.jz.chart.ChartFragment.1
            /* JADX DEBUG: Method merged with bridge method: onChanged(Ljava/lang/Object;)V */
            public void onChanged(ChartSummaryEntity chartSummaryEntity) {
                ChartFragment.this.updateChartSummary(chartSummaryEntity);
            }
        });
        chartViewModel.getSpeedingPieLiveData().observe(this, new Observer<List<PieEntry>>() { // from class: com.ledger.jz.chart.ChartFragment.2
            /* JADX DEBUG: Method merged with bridge method: onChanged(Ljava/lang/Object;)V */
            public void onChanged(List<PieEntry> list) {
                ChartFragment.this.updateSpeedingPie(list);
            }
        });
        chartViewModel.getIncomePieLiveData().observe(this, new Observer<List<PieEntry>>() { // from class: com.ledger.jz.chart.ChartFragment.3
            /* JADX DEBUG: Method merged with bridge method: onChanged(Ljava/lang/Object;)V */
            public void onChanged(List<PieEntry> list) {
                ChartFragment.this.updateIncomePie(list);
            }
        });
        chartViewModel.getBalanceBarLiveData().observe(this, new Observer<List<BarEntry>>() { // from class: com.ledger.jz.chart.ChartFragment.4
            /* JADX DEBUG: Method merged with bridge method: onChanged(Ljava/lang/Object;)V */
            public void onChanged(List<BarEntry> list) {
                ChartFragment.this.updateBalanceBar(list);
            }
        });
        chartViewModel.getSpeedingLineLiveData().observe(this, new Observer<List<Entry>>() { // from class: com.ledger.jz.chart.ChartFragment.5
            /* JADX DEBUG: Method merged with bridge method: onChanged(Ljava/lang/Object;)V */
            public void onChanged(List<Entry> list) {
                ChartFragment.this.updateSpeedingLine(list);
            }
        });
        chartViewModel.getIncomeLineLiveData().observe(this, new Observer<List<Entry>>() { // from class: com.ledger.jz.chart.ChartFragment.6
            /* JADX DEBUG: Method merged with bridge method: onChanged(Ljava/lang/Object;)V */
            public void onChanged(List<Entry> list) {
                ChartFragment.this.updateIncomeLine(list);
            }
        });
        chartViewModel.getBalanceLineLiveData().observe(this, new Observer<List<Entry>>() { // from class: com.ledger.jz.chart.ChartFragment.7
            /* JADX DEBUG: Method merged with bridge method: onChanged(Ljava/lang/Object;)V */
            /* JADX DEBUG: Multi-variable search result rejected for r2v2, resolved type: ViewModel */
            /* JADX WARN: Multi-variable type inference failed */
            public void onChanged(List<Entry> list) {
                ChartFragment.this.dismissContentLoading();
                ChartFragment.this.updateBalanceLine(list);
                ((ChartViewModel) ChartFragment.this.getViewModel()).setShowAnim(false);
            }
        });
        return chartViewModel;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r2v1, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r2v3, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public void onActivityResult(int i10, int i11, @Nullable Intent intent) {
        super.onActivityResult(i10, i11, intent);
        if (i11 == -1 && intent != null && i10 == 0) {
            ((ChartViewModel) getViewModel()).setBook(intent.getLongArrayExtra("result"));
            showContentLoading();
            ((ChartViewModel) getViewModel()).loadData();
            updateFilterBtn();
        }
    }
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        da.e.b().i(this);
    }

    @Override
    public void onResume() {
        super.onResume();
        applyChartStyles(false);
    }
    public void onDestroy() {
        super.onDestroy();
        da.e.b().k(this);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v1, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    @da.k(threadMode = ThreadMode.MAIN)
    public void onEventBookChangedEvent(e3.c cVar) {
        updateFilterBtn();
        showContentLoading();
        ((ChartViewModel) getViewModel()).loadData();
    }

    @da.k(threadMode = ThreadMode.MAIN)
    public void onEventBookUpdateEvent(e3.b bVar) {
        updateFilterBtn();
    }

    @da.k(threadMode = ThreadMode.MAIN)
    public void onEventChartOrderChangedEvent(com.ledger.jz.core.event.f fVar) {
        initContentLayout(false);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v1, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    @da.k(threadMode = ThreadMode.MAIN)
    public void onEventChartSummaryOpenEvent(com.ledger.jz.core.event.g gVar) {
        ((ChartViewModel) getViewModel()).loadChartSummaryAsync();
    }

    /* JADX DEBUG: Multi-variable search result rejected for r2v2, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r2v4, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    @da.k(threadMode = ThreadMode.MAIN)
    public void onEventDateChanged(com.ledger.jz.utils.f fVar) {
        int i10 = fVar.f2414a;
        if (i10 == 1 || (i10 == 0 && ((ChartViewModel) getViewModel()).isCustomDate())) {
            ChartViewModel chartViewModel = (ChartViewModel) getViewModel();
            chartViewModel.resetDate();
            updateTitle(chartViewModel.getTitle());
            showContentLoading();
            chartViewModel.loadData();
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v1, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    @da.k(threadMode = ThreadMode.MAIN)
    public void onEventDateUpdate(com.ledger.jz.widget.datepicker.h hVar) {
        if (isPaused() || !getUserVisibleHint()) {
            return;
        }
        ChartViewModel chartViewModel = (ChartViewModel) getViewModel();
        chartViewModel.setCustomDate(hVar.d);
        ImageView imageView = this.mBinding.layoutTitle.imgLeft;
        boolean z4 = hVar.f2469e;
        imageView.setVisibility(z4 ? 8 : 0);
        this.mBinding.layoutTitle.imgRight.setVisibility(z4 ? 8 : 0);
        chartViewModel.setStartDate(hVar.f2467a);
        chartViewModel.setEndDate(hVar.f2468b);
        chartViewModel.setYearDate(hVar.c);
        updateTitle(chartViewModel.getTitle());
        chartViewModel.loadData();
        showContentLoading();
    }

    /* JADX DEBUG: Multi-variable search result rejected for r2v2, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    @da.k(threadMode = ThreadMode.MAIN)
    public void onEventDetailStyleChangedEvent(com.ledger.jz.core.event.h hVar) {
        if (hVar.f8395a == 4) {
            showContentLoading();
            ((ChartViewModel) getViewModel()).loadData();
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v1, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    @da.k(threadMode = ThreadMode.MAIN)
    public void onEventDetailTypeRename(k3.f fVar) {
        showContentLoading();
        ((ChartViewModel) getViewModel()).loadData();
    }

    /* JADX DEBUG: Multi-variable search result rejected for r6v11, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    @da.k(threadMode = ThreadMode.MAIN)
    public void onEventHideIncomeBigTypeChanged(com.ledger.jz.core.event.l lVar) {
        try {
            if (com.ledger.jz.core.state.d.Q) {
                com.google.android.material.tabs.TabLayout.Tab gVarH = this.mIncomeBinding.tabIncome.getTabAt(0);
                if (gVarH != null) {
                    gVarH.setText(com.ledger.jz.R.string.detail_select_item_type);
                }
                this.mIncomeBinding.tabIncome.getTabAt(1).view.setVisibility(0);
                return;
            }
            com.google.android.material.tabs.TabLayout.Tab gVarH2 = this.mIncomeBinding.tabIncome.getTabAt(0);
            if (gVarH2 != null) {
                gVarH2.setText(com.ledger.jz.R.string.auto_widget_type);
            }
            this.mIncomeBinding.tabIncome.getTabAt(1).view.setVisibility(8);
            if (((ChartViewModel) getViewModel()).getIncomeTypePosition() == 1) {
                TabLayout tabLayout3 = this.mIncomeBinding.tabIncome;
                tabLayout3.selectTab(tabLayout3.getTabAt(0), true);
            }
        } catch (Exception e2) {
            d3.b.f(e2);
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r5v19, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r5v22, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    @da.k(threadMode = ThreadMode.MAIN)
    public void onEventHideMemberChanged(com.ledger.jz.core.event.m mVar) {
        try {
            if (!com.ledger.jz.core.state.d.K) {
                this.mIncomeBinding.tabIncome.getTabAt(3).view.setVisibility(0);
                this.mSpeedingBinding.tabSpeeding.getTabAt(3).view.setVisibility(0);
                return;
            }
            this.mIncomeBinding.tabIncome.getTabAt(3).view.setVisibility(8);
            this.mSpeedingBinding.tabSpeeding.getTabAt(3).view.setVisibility(8);
            if (((ChartViewModel) getViewModel()).getSpeedingTypePosition() == 3) {
                TabLayout tabLayout = this.mSpeedingBinding.tabSpeeding;
                tabLayout.selectTab(tabLayout.getTabAt(0), true);
            }
            if (((ChartViewModel) getViewModel()).getIncomeTypePosition() == 3) {
                TabLayout tabLayout2 = this.mIncomeBinding.tabIncome;
                tabLayout2.selectTab(tabLayout2.getTabAt(0), true);
            }
        } catch (Exception e2) {
            d3.b.f(e2);
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r5v19, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r5v22, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    @da.k(threadMode = ThreadMode.MAIN)
    public void onEventHideShopChanged(com.ledger.jz.core.event.n nVar) {
        try {
            if (!com.ledger.jz.core.state.d.L) {
                this.mIncomeBinding.tabIncome.getTabAt(4).view.setVisibility(0);
                this.mSpeedingBinding.tabSpeeding.getTabAt(4).view.setVisibility(0);
                return;
            }
            this.mIncomeBinding.tabIncome.getTabAt(4).view.setVisibility(8);
            this.mSpeedingBinding.tabSpeeding.getTabAt(4).view.setVisibility(8);
            if (((ChartViewModel) getViewModel()).getSpeedingTypePosition() == 4) {
                TabLayout tabLayout = this.mSpeedingBinding.tabSpeeding;
                tabLayout.selectTab(tabLayout.getTabAt(0), true);
            }
            if (((ChartViewModel) getViewModel()).getIncomeTypePosition() == 4) {
                TabLayout tabLayout2 = this.mIncomeBinding.tabIncome;
                tabLayout2.selectTab(tabLayout2.getTabAt(0), true);
            }
        } catch (Exception e2) {
            d3.b.f(e2);
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r5v19, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r5v22, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    @da.k(threadMode = ThreadMode.MAIN)
    public void onEventHideTagChanged(com.ledger.jz.core.event.p pVar) {
        try {
            if (!com.ledger.jz.core.state.d.M) {
                this.mIncomeBinding.tabIncome.getTabAt(2).view.setVisibility(0);
                this.mSpeedingBinding.tabSpeeding.getTabAt(2).view.setVisibility(0);
                return;
            }
            this.mIncomeBinding.tabIncome.getTabAt(2).view.setVisibility(8);
            this.mSpeedingBinding.tabSpeeding.getTabAt(2).view.setVisibility(8);
            if (((ChartViewModel) getViewModel()).getSpeedingTypePosition() == 2) {
                TabLayout tabLayout = this.mSpeedingBinding.tabSpeeding;
                tabLayout.selectTab(tabLayout.getTabAt(0), true);
            }
            if (((ChartViewModel) getViewModel()).getIncomeTypePosition() == 2) {
                TabLayout tabLayout2 = this.mIncomeBinding.tabIncome;
                tabLayout2.selectTab(tabLayout2.getTabAt(0), true);
            }
        } catch (Exception e2) {
            d3.b.f(e2);
        }
    }

    @da.k(threadMode = ThreadMode.MAIN)
    public void onEventImportFinish(com.ledger.jz.core.event.b bVar) {
        onEventHideTagChanged(null);
        onEventHideShopChanged(null);
        onEventHideMemberChanged(null);
        onEventHideIncomeBigTypeChanged(null);
        updateChartTip();
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v1, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r1v3, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    @da.k(threadMode = ThreadMode.MAIN)
    public void onEventMonthStartChanged(u uVar) {
        showContentLoading();
        ((ChartViewModel) getViewModel()).resetDate();
        ((ChartViewModel) getViewModel()).loadData();
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v1, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    @da.k(threadMode = ThreadMode.MAIN)
    public void onEventUpdateList(k3.g gVar) {
        showContentLoading();
        ((ChartViewModel) getViewModel()).loadData();
    }
}
