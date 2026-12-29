package com.ledger.jz.chart;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.StringRes;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.ledger.base.activity.BaseApplication;
import com.ledger.base.activity.BaseBottomSheetDialog;
import com.ledger.base.activity.BaseViewModel;
import com.ledger.jz.base.XxLoadingActivity;
import com.ledger.jz.chart.adapter.ChartListAdapter;
import com.ledger.jz.chart.vm.ChartListViewModel;
import com.ledger.jz.databinding.ChartListActivityBinding;
import com.ledger.jz.databinding.ChartListHeaderBinding;
import com.ledger.jz.databinding.ChartListSettingDialogBinding;
import com.ledger.jz.databinding.CommonTitleSelectBinding;
import com.ledger.jz.detail.search.SearchFilterActivity;
import com.ledger.jz.detail.search.vm.DetailFilterModel;
import com.ledger.jz.entity.AppConfigEntity;
import com.ledger.jz.entity.DetailEntity;
import com.ledger.jz.widget.datepicker.DetailDatePickerDialog;
import java.util.Date;
import java.util.List;
import org.greenrobot.eventbus.ThreadMode;

/* JADX INFO: loaded from: classes3.dex */
public class ChartListActivity extends XxLoadingActivity<ChartListViewModel> {
    public static final int FROM_BALANCE_LINE_CHART = 4;
    public static final int FROM_BUDGET = 1;
    public static final int FROM_DETAIL_LIST = 5;
    public static final int FROM_INCOME_LINE_CHART = 3;
    public static final int FROM_SPEEDING_LINE_CHART = 2;
    public static final String INIT_BIG_TYPE_ID = "BIG_TYPE_ID";
    public static final int REQUEST_FILTER = 0;
    public ChartListAdapter mAdapter;
    public ChartListActivityBinding mBinding;
    public ChartListHeaderBinding mHeaderBinding;
    public MenuItem mMenuItem;
    public CommonTitleSelectBinding mTitleBinding;

    public class SettingDialog extends BaseBottomSheetDialog<BaseViewModel> {
        public ChartListActivity _outer() { return ChartListActivity.this; }
        public ChartListSettingDialogBinding binding;

        public SettingDialog(Context context) {
            super(context, null);
        }
        public View inflateLayoutView(@NonNull LayoutInflater layoutInflater) {
            ChartListSettingDialogBinding chartListSettingDialogBindingInflate = ChartListSettingDialogBinding.inflate(layoutInflater);
            this.binding = chartListSettingDialogBindingInflate;
            return chartListSettingDialogBindingInflate.getRoot();
        }
        public void initView(View view, BaseViewModel baseViewModel) {
            this.binding.layoutTag.getSwitch().setChecked(!AppConfigEntity.a("hide_tag_none", false));
            this.binding.layoutTag.getSwitch().setOnCheckedChangeListener(new n());
            this.binding.layoutShop.getSwitch().setChecked(!AppConfigEntity.a("hide_shop_none", false));
            this.binding.layoutShop.getSwitch().setOnCheckedChangeListener(new o());
            String[] strArr = new String[6];
            for (int i10 = 5; i10 <= 10; i10++) {
                strArr[i10 - 5] = String.valueOf(i10);
            }
            this.binding.layoutCount2.setText(String.valueOf(Math.min(10, AppConfigEntity.b("chart_pie_item_count", 5))));
            this.binding.layoutCount2.setOnClickListener(new q(this, strArr));
        }
        public BaseViewModel initViewModel() {
            return null;
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r0v12, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r0v3, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r0v6, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r0v9, resolved type: ViewModel */
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void clickItem(i3.a aVar) {
        int i10;
        if (((ChartListViewModel) getViewModel()).isBigType()) {
            new ChartActionDialog(this, 0, aVar.f6485a, new com.ledger.jz.chart.b() {
                public void a() { ChartListActivity.this.startDetailListActivity(aVar); }
                public void d(int i11) {
                    ChartListActivity.start(ChartListActivity.this.getActivity(), ((ChartListViewModel) ChartListActivity.this.getViewModel()).getType() == com.ledger.jz.R.string.chart_type_income_big ? com.ledger.jz.R.string.chart_type_income : com.ledger.jz.R.string.chart_type_speeding_item, ((ChartListViewModel) ChartListActivity.this.getViewModel()).isYearDate(), ChartListActivity.this.mBinding.layoutTime.tvTitle.getText().toString(), ((ChartListViewModel) ChartListActivity.this.getViewModel()).getStartDate(), ((ChartListViewModel) ChartListActivity.this.getViewModel()).getEndDate(), ((ChartListViewModel) ChartListActivity.this.getViewModel()).isCustomDate(), ((ChartListViewModel) ChartListActivity.this.getViewModel()).isShowTimeWidget(), ((ChartListViewModel) ChartListActivity.this.getViewModel()).getFilterModel(), 0, aVar.f6479f, null);
                }
            }).show();
            return;
        }
        if (!((ChartListViewModel) getViewModel()).isShowLineChart() || ((ChartListViewModel) getViewModel()).getFrom() == 5) {
            startDetailListActivity(aVar);
            return;
        }
        if (((ChartListViewModel) getViewModel()).isSpeedingType()) {
            i10 = 1;
        } else {
            i10 = ((ChartListViewModel) getViewModel()).isIncomeType() ? 2 : 3;
        }
        new ChartActionDialog(this, i10, aVar.f6485a, new j7.d(7, this, aVar)).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initView$0(View view) {
        showDatePicker();
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public void showDatePicker() {
        ChartListViewModel chartListViewModel = (ChartListViewModel) getViewModel();
        DetailDatePickerDialog.show(this, chartListViewModel.getDateType(), chartListViewModel.getStartDate(), chartListViewModel.getEndDate());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showTypePicker(ChartListViewModel chartListViewModel) {
        ChartTypePickerDialog chartTypePickerDialog = new ChartTypePickerDialog(this, chartListViewModel.getChartPickerDialogType());
        chartTypePickerDialog.setClickListener(new o0.a(7, this, chartListViewModel, false));
        chartTypePickerDialog.setCurrent(chartListViewModel.getType());
        chartTypePickerDialog.show();
    }

    public static void start(Context context, @StringRes int i10) {
        start(context, i10, false, null, com.ledger.jz.core.util.d.n(), com.ledger.jz.core.util.d.k(), false, true, null, 0, -1L, null);
    }

    public static void start(Context context, @StringRes int i10, boolean z4, String str, Date date, Date date2, boolean z7, boolean z10, DetailFilterModel detailFilterModel, int i11, long j3, String str2) {
        if (date == null || date2 == null || context == null) {
            return;
        }
        Intent intent = new Intent(context, (Class<?>) ChartListActivity.class);
        intent.putExtra("init", i10);
        intent.putExtra("init2", z4);
        intent.putExtra("init3", date.getTime());
        intent.putExtra("init4", date2.getTime());
        intent.putExtra("init5", str);
        intent.putExtra("init6", detailFilterModel);
        intent.putExtra("init7", z7);
        intent.putExtra("init8", z10);
        intent.putExtra("init9", i11);
        intent.putExtra("init10", str2);
        intent.putExtra(INIT_BIG_TYPE_ID, j3);
        context.startActivity(intent);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: ViewModel */
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void startDetailListActivity(i3.a aVar) {
        ChartDetailListActivity.startForChart(getActivity(), ((ChartListViewModel) getViewModel()).createSearchModel(aVar), ((ChartListViewModel) getViewModel()).createChartDetailParams(aVar));
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r1v5, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public void updateFilterMenu() {
        MenuItem menuItem = this.mMenuItem;
        if (menuItem != null) {
            menuItem.setIcon((((ChartListViewModel) getViewModel()).getFilterModel() == null || ((ChartListViewModel) getViewModel()).getFilterModel().l()) ? com.ledger.jz.R.drawable.ic_action_filter : com.ledger.jz.R.drawable.ic_action_filter_check);
        }
    }

    private java.util.List<com.github.mikephil.charting.data.Entry> buildSecondaryEntries(List<i3.a> items, ChartListViewModel vm) {
        java.util.ArrayList<com.github.mikephil.charting.data.Entry> entries = new java.util.ArrayList<>();
        if (items == null || items.isEmpty()) {
            return entries;
        }
        int interval = items.size() > 7 ? items.size() / 7 + 1 : 1;
        boolean isBalance = vm.isBalanceType();
        boolean isYear = vm.isBalanceYearType();
        boolean isDay = !vm.isYearDate() && vm.isBalanceDayType();
        String previous = null;
        int nextLabel = 0;
        for (int index = 0; index < items.size(); index++) {
            i3.a item = items.get(items.size() - 1 - index);
            String label = "";
            if (nextLabel == index) {
                String candidate;
                if (isBalance && isYear) {
                    candidate = o1.h.s(item.f6480h);
                } else if (isBalance && isDay) {
                    java.util.Calendar cal = java.util.Calendar.getInstance();
                    cal.setTimeInMillis(item.f6480h);
                    candidate = cal.get(java.util.Calendar.DAY_OF_MONTH) + "日";
                } else {
                    candidate = o1.h.o(item.f6480h);
                }
                if (!candidate.equals(previous)) {
                    label = candidate;
                    previous = candidate;
                }
                nextLabel += interval;
            }
            float val = isBalance ? (float) item.f6483k : (float) item.f6486b;
            entries.add(new com.github.mikephil.charting.data.Entry(index, val, new h3.h(label)));
        }
        return entries;
    }

    private int resolveSecondaryAccentColor(ChartListViewModel vm) {
        if (vm.isBalanceType()) {
            return getColor(com.ledger.jz.R.color.line_chart_blue);
        }
        if (vm.isSpeedingType()) {
            return getColor(com.ledger.jz.core.state.d.f9447e ? com.ledger.jz.R.color.line_chart_red : com.ledger.jz.R.color.line_chart_green);
        }
        return getColor(com.ledger.jz.core.state.d.f9447e ? com.ledger.jz.R.color.line_chart_green : com.ledger.jz.R.color.line_chart_red);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v1, resolved type: ViewModel */
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void updateLineChar(List<i3.a> list) {
        ChartListViewModel vm = (ChartListViewModel) getViewModel();
        this.mHeaderBinding.balanceChartContainer.setVisibility(View.VISIBLE);
        boolean isDualBalance = vm.isBalanceType() && vm.isBalanceLineShowSpeedingIncome();
        int trendStyle = ChartStyleConfig.getTrendStyle();
        if (!isDualBalance && trendStyle == ChartStyleConfig.TREND_CAPSULE) {
            this.mHeaderBinding.balanceChart.clear();
            this.mHeaderBinding.balanceChart.setVisibility(View.GONE);
            this.mHeaderBinding.balanceComboChart.setVisibility(View.GONE);
            this.mHeaderBinding.balanceSharpChart.setVisibility(View.GONE);
            this.mHeaderBinding.balanceCapsuleChart.setInteractive(true);
            this.mHeaderBinding.balanceCapsuleChart.setVisibility(View.VISIBLE);
            this.mHeaderBinding.balanceCapsuleChart.setChartData(buildSecondaryEntries(list, vm), resolveSecondaryAccentColor(vm), true);
            return;
        }
        if (!isDualBalance && trendStyle == ChartStyleConfig.TREND_COMBO) {
            this.mHeaderBinding.balanceChart.clear();
            this.mHeaderBinding.balanceChart.setVisibility(View.GONE);
            this.mHeaderBinding.balanceCapsuleChart.setVisibility(View.GONE);
            this.mHeaderBinding.balanceSharpChart.setVisibility(View.GONE);
            this.mHeaderBinding.balanceComboChart.setInteractive(true);
            this.mHeaderBinding.balanceComboChart.setVisibility(View.VISIBLE);
            this.mHeaderBinding.balanceComboChart.setChartData(buildSecondaryEntries(list, vm), resolveSecondaryAccentColor(vm), true);
            return;
        }
        if (!isDualBalance && trendStyle == ChartStyleConfig.TREND_SHARP_LINE) {
            this.mHeaderBinding.balanceChart.clear();
            this.mHeaderBinding.balanceChart.setVisibility(View.GONE);
            this.mHeaderBinding.balanceCapsuleChart.setVisibility(View.GONE);
            this.mHeaderBinding.balanceComboChart.setVisibility(View.GONE);
            this.mHeaderBinding.balanceSharpChart.setInteractive(true);
            this.mHeaderBinding.balanceSharpChart.setVisibility(View.VISIBLE);
            this.mHeaderBinding.balanceSharpChart.setChartData(buildSecondaryEntries(list, vm), resolveSecondaryAccentColor(vm), true);
            return;
        }
        this.mHeaderBinding.balanceCapsuleChart.setVisibility(View.GONE);
        this.mHeaderBinding.balanceComboChart.setVisibility(View.GONE);
        this.mHeaderBinding.balanceSharpChart.setVisibility(View.GONE);
        this.mHeaderBinding.balanceChart.clear();
        this.mHeaderBinding.balanceChart.setVisibility(View.VISIBLE);
        this.mHeaderBinding.balanceChart.setData(vm.getLineChartData(this, this.mHeaderBinding.balanceChart, list));
        this.mHeaderBinding.balanceChart.invalidate();
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r0v11, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r0v14, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r0v17, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r0v30, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r0v33, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r0v36, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r0v39, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r0v51, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r0v55, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r0v71, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r0v73, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r0v87, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r0v90, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r1v2, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r2v11, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r2v14, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r2v17, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r2v4, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r2v7, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r3v1, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r3v4, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r4v2, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r4v5, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r6v3, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r6v6, resolved type: ViewModel */
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void updateListView(List<i3.a> list) {
        String string;
        int i10 = 0;
        if (((ChartListViewModel) getViewModel()).isBalanceType()) {
            this.mHeaderBinding.balanceLineToggle.setVisibility(0);
            this.mHeaderBinding.layoutBalanceDay.setVisibility(0);
            this.mHeaderBinding.layoutBalance.setVisibility(0);
            this.mHeaderBinding.layoutNormal.setVisibility(8);
            double sumIncome = ((ChartListViewModel) getViewModel()).getSumIncome() - ((ChartListViewModel) getViewModel()).getSumSpeeding();
            this.mHeaderBinding.tvLeftValue.setText(com.ledger.jz.utils.b.e(((ChartListViewModel) getViewModel()).getSumIncome()));
            this.mHeaderBinding.tvCenterValue.setText(com.ledger.jz.utils.b.e(((ChartListViewModel) getViewModel()).getSumSpeeding()));
            this.mHeaderBinding.tvRightValue.setText(com.ledger.jz.utils.b.e(sumIncome));
            this.mHeaderBinding.tvLeftValue2.setText(((ChartListViewModel) getViewModel()).getAvg(((ChartListViewModel) getViewModel()).getSumIncome()));
            this.mHeaderBinding.tvCenterValue2.setText(((ChartListViewModel) getViewModel()).getAvg(((ChartListViewModel) getViewModel()).getSumSpeeding()));
            this.mHeaderBinding.tvRightValue2.setText(((ChartListViewModel) getViewModel()).getAvg(sumIncome));
            if (((ChartListViewModel) getViewModel()).isBalanceDayType()) {
                this.mHeaderBinding.tvDateTitle.setText(com.ledger.jz.R.string.auto_widget_time);
            } else if (((ChartListViewModel) getViewModel()).isBalanceYearType()) {
                this.mHeaderBinding.tvDateTitle.setText(com.ledger.jz.R.string.auto_widget_year);
            } else {
                this.mHeaderBinding.tvDateTitle.setText(com.ledger.jz.R.string.auto_widget_month);
            }
            i10 = 1;
        } else {
            this.mHeaderBinding.balanceLineToggle.setVisibility(8);
            this.mHeaderBinding.layoutBalance.setVisibility(8);
            this.mHeaderBinding.layoutBalanceDay.setVisibility(8);
            this.mHeaderBinding.layoutNormal.setVisibility(0);
            if (((ChartListViewModel) getViewModel()).isEveryMonthType()) {
                string = ((ChartListViewModel) getViewModel()).getEveryMonthTypeSubtitle();
            } else {
                string = ((ChartListViewModel) getViewModel()).isCustomDate() ? this.mBinding.layoutTime.tvTitle.getText().toString() : ((ChartListViewModel) getViewModel()).getNormalTypeSubtitle();
            }
            this.mHeaderBinding.tvDate.setText(string);
            this.mHeaderBinding.tvText.setText(((ChartListViewModel) getViewModel()).getNormalTypeAmount());
            this.mHeaderBinding.tvText.setTextColor(((ChartListViewModel) getViewModel()).getNormalTypeAmountColor(this));
            if (((ChartListViewModel) getViewModel()).isTagType()) {
                i10 = 3;
            } else if (((ChartListViewModel) getViewModel()).isShowLineChart()) {
                i10 = 4;
            }
        }
        if (((ChartListViewModel) getViewModel()).isShowLineChart()) {
            this.mHeaderBinding.pieChart.clear();
            this.mHeaderBinding.pieLayout.setVisibility(8);
            updateLineChar(list);
        } else {
            this.mHeaderBinding.balanceChart.clear();
            this.mHeaderBinding.balanceChart.setVisibility(8);
            this.mHeaderBinding.balanceChartContainer.setVisibility(8);
            updatePieChart(list);
        }
        ChartListAdapter chartListAdapter = this.mAdapter;
        if (chartListAdapter != null) {
            chartListAdapter.setDetailType(1 ^ (((ChartListViewModel) getViewModel()).isSpeedingType() ? 1 : 0));
            this.mAdapter.setBalanceType(i10);
            this.mAdapter.setShowLineChart(((ChartListViewModel) getViewModel()).isShowLineChart());
            this.mAdapter.updateData(list);
            return;
        }
        ChartListAdapter chartListAdapter2 = new ChartListAdapter(this, ((ChartListViewModel) getViewModel()).getPieItemCount(), list);
        this.mAdapter = chartListAdapter2;
        chartListAdapter2.setOnItemClickListener(new m(this));
        this.mAdapter.setDetailType(!((ChartListViewModel) getViewModel()).isSpeedingType() ? 1 : 0);
        this.mAdapter.setBalanceType(i10);
        this.mAdapter.setShowLineChart(((ChartListViewModel) getViewModel()).isShowLineChart());
        this.mBinding.rvList.setAdapter(this.mAdapter);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r1v6, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: ViewModel */
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void updatePieChart(List<i3.a> list) {
        ChartListViewModel vm = (ChartListViewModel) getViewModel();
        this.mHeaderBinding.pieLayout.setVisibility(View.VISIBLE);
        int breakdownStyle = ChartStyleConfig.getBreakdownStyle();
        if (breakdownStyle == ChartStyleConfig.BREAKDOWN_BAR && k0.a.C(list)) {
            this.mHeaderBinding.pieChart.clear();
            this.mHeaderBinding.pieChart.setVisibility(View.GONE);
            this.mHeaderBinding.pieToggle.setVisibility(View.GONE);
            this.mHeaderBinding.pieBubbleChart.setVisibility(View.GONE);
            this.mHeaderBinding.pieRatioChart.setVisibility(View.VISIBLE);
            this.mHeaderBinding.pieRatioChart.setMaxRows(Math.min(6, Math.max(5, vm.getPieItemCount())));
            List<com.github.mikephil.charting.data.PieEntry> topList =
                    com.ledger.jz.chart.vm.ChartViewModel.getAmountTopList(list, vm.getPieItemCount(), false, true, null, true);
            this.mHeaderBinding.pieRatioChart.setChartData(topList, vm.isSpeedingType(), true);
            return;
        }
        if (breakdownStyle == ChartStyleConfig.BREAKDOWN_BUBBLE && k0.a.C(list)) {
            this.mHeaderBinding.pieChart.clear();
            this.mHeaderBinding.pieChart.setVisibility(View.GONE);
            this.mHeaderBinding.pieToggle.setVisibility(View.GONE);
            this.mHeaderBinding.pieRatioChart.setVisibility(View.GONE);
            this.mHeaderBinding.pieBubbleChart.setVisibility(View.VISIBLE);
            List<com.github.mikephil.charting.data.PieEntry> topList =
                    com.ledger.jz.chart.vm.ChartViewModel.getAmountTopList(list, vm.getPieItemCount(), false, true, null, true);
            this.mHeaderBinding.pieBubbleChart.setChartData(topList, vm.isSpeedingType(), true);
            return;
        }
        this.mHeaderBinding.pieRatioChart.setVisibility(View.GONE);
        this.mHeaderBinding.pieBubbleChart.setVisibility(View.GONE);
        this.mHeaderBinding.pieChart.setVisibility(View.VISIBLE);
        this.mHeaderBinding.pieToggle.setVisibility(View.VISIBLE);
        this.mHeaderBinding.pieToggle.setText(vm.isPieNotPercent() ? com.ledger.jz.R.string.chart_not_percent : com.ledger.jz.R.string.chart_percent);
        this.mHeaderBinding.pieChart.clear();
        this.mHeaderBinding.pieChart.setData(vm.getPieChartData(this, this.mHeaderBinding.pieChart, list, vm.isSpeedingType()));
        this.mHeaderBinding.pieChart.invalidate();
    }

    /* JADX DEBUG: Method merged with bridge method: checkViewModel(Lcom/ledger/base/activity/BaseViewModel;)Z */
    public boolean checkViewModel(ChartListViewModel chartListViewModel) {
        return (chartListViewModel.getStartDate() == null || chartListViewModel.getEndDate() == null) ? false : true;
    }
    public void initContentView() {
        ChartListActivityBinding chartListActivityBindingInflate = ChartListActivityBinding.inflate(getLayoutInflater());
        this.mBinding = chartListActivityBindingInflate;
        setContentView(chartListActivityBindingInflate.getRoot());
    }

    /* JADX DEBUG: Method merged with bridge method: initView(Lcom/ledger/base/activity/BaseViewModel;)V */
    public void initView(ChartListViewModel chartListViewModel) {
        setSupportActionBar(this.mBinding.toolbar);
        this.mTitleBinding = this.mBinding.layoutTitle;
        if (chartListViewModel.getCustomTitle() != null) {
            this.mTitleBinding.tvTitle.setCompoundDrawables(null, null, null, null);
            this.mTitleBinding.tvTitle.setText(chartListViewModel.getCustomTitle());
        } else {
            int type = chartListViewModel.getType();
            if (type == com.ledger.jz.R.string.chart_type_income && com.ledger.jz.core.state.d.Q) {
                this.mTitleBinding.tvTitle.setText(com.ledger.jz.R.string.chart_type_income_item);
            } else {
                this.mTitleBinding.tvTitle.setText(type);
            }
            this.mTitleBinding.tvTitle.setOnClickListener(new k(this, chartListViewModel, 0));
        }
        this.mBinding.rvList.setLayoutManager(new LinearLayoutManager(this));
        this.mBinding.rvList.setHasFixedSize(true);
        this.mBinding.rvList.addItemDecoration(o1.a.f(this, 2.0f));
        ChartListHeaderBinding chartListHeaderBindingInflate = ChartListHeaderBinding.inflate(getLayoutInflater(), this.mBinding.rvList, false);
        this.mHeaderBinding = chartListHeaderBindingInflate;
        chartListHeaderBindingInflate.tvLeftValue.setTextColor(DetailEntity.q(this, 1, 0, false));
        this.mHeaderBinding.tvCenterValue.setTextColor(DetailEntity.q(this, 0, 0, false));
        h3.j.f(this, this.mHeaderBinding.balanceChart, true, true);
        this.mHeaderBinding.balanceChart.setOnTouchListener(new h3.e(new float[2], new boolean[1], this.mBinding.rvList));
        h3.d dVar = new h3.d(this, com.ledger.jz.R.layout.chart_marker_view);
        dVar.setChartView(this.mHeaderBinding.balanceChart);
        this.mHeaderBinding.balanceChart.setMarker(dVar);
        h3.j.j(this, this.mHeaderBinding.pieChart);
        this.mHeaderBinding.pieToggle.setOnClickListener(new com.ledger.jz.book.a(3, this));
        this.mHeaderBinding.balanceLineToggle.check(chartListViewModel.isBalanceLineShowSpeedingIncome() ? com.ledger.jz.R.id.btn_speeding_income : com.ledger.jz.R.id.btn_balance);
        this.mHeaderBinding.balanceLineToggle.addOnButtonCheckedListener(new l(0, this));
        this.mBinding.rvList.addHeaderView(this.mHeaderBinding.getRoot());
        ChartListActivityBinding chartListActivityBinding = this.mBinding;
        chartListActivityBinding.rvList.setEmptyView(chartListActivityBinding.emptyLayout);
        this.mBinding.rvList.setEmptyListener(new m(this));
        new com.ledger.jz.setting.export.p(this.mBinding.layoutTime);
        String initDateTitle = chartListViewModel.getInitDateTitle();
        this.mBinding.layoutTime.tvTitle.setText(initDateTitle);
        if (chartListViewModel.isCustomDate() && initDateTitle.startsWith("截止")) {
            this.mBinding.layoutTime.imgLeft.setVisibility(8);
            this.mBinding.layoutTime.imgRight.setVisibility(8);
        }
        this.mBinding.layoutTime.tvTitle.setOnClickListener(new j(0, this));
        this.mBinding.layoutTime.imgLeft.setOnClickListener(new k(this, chartListViewModel, 1));
        this.mBinding.layoutTime.imgRight.setOnClickListener(new k(this, chartListViewModel, 2));
        if (chartListViewModel.isShowTimeWidget()) {
            return;
        }
        this.mBinding.layoutTime.getRoot().setVisibility(8);
        u2.b.b(f1.b.j(BaseApplication.f1092a, 10.0f), this.mBinding.rvList);
    }

    /* JADX DEBUG: Method merged with bridge method: initViewModel(Landroid/os/Bundle;)Lcom/ledger/base/activity/BaseViewModel; */
    public ChartListViewModel initViewModel(Bundle bundle) {
        ChartListViewModel chartListViewModel = (ChartListViewModel) new ViewModelProvider(this).get(ChartListViewModel.class);
        chartListViewModel.getLiveData().observe(this, new Observer<List<i3.a>>() { // from class: com.ledger.jz.chart.ChartListActivity.1
            /* JADX DEBUG: Method merged with bridge method: onChanged(Ljava/lang/Object;)V */
            public void onChanged(List<i3.a> list) {
                ChartListActivity.this.dismissContentLoading();
                ChartListActivity.this.updateListView(list);
            }
        });
        return chartListViewModel;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r2v1, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r2v3, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public void onActivityResult(int i10, int i11, @Nullable Intent intent) {
        super.onActivityResult(i10, i11, intent);
        if (i11 == -1 && intent != null && i10 == 0) {
            ((ChartListViewModel) getViewModel()).setFilterModel((DetailFilterModel) intent.getParcelableExtra("result"));
            showContentLoading();
            ((ChartListViewModel) getViewModel()).loadData();
            updateFilterMenu();
        }
    }
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        da.e.b().i(this);
    }
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(com.ledger.jz.R.menu.activity_menu_calendar, menu);
        this.mMenuItem = menu.findItem(com.ledger.jz.R.id.action_filter);
        updateFilterMenu();
        return true;
    }
    public void onDestroy() {
        super.onDestroy();
        da.e.b().k(this);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v7, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    @da.k(threadMode = ThreadMode.MAIN)
    public void onEventDateUpdate(com.ledger.jz.widget.datepicker.h hVar) {
        if (hVar.f2469e) {
            this.mBinding.layoutTime.imgLeft.setVisibility(8);
            this.mBinding.layoutTime.imgRight.setVisibility(8);
        } else {
            this.mBinding.layoutTime.imgLeft.setVisibility(0);
            this.mBinding.layoutTime.imgRight.setVisibility(0);
        }
        ChartListViewModel chartListViewModel = (ChartListViewModel) getViewModel();
        Date startDate = chartListViewModel.getStartDate();
        Date date = hVar.f2467a;
        boolean zEquals = date.equals(startDate);
        boolean z4 = hVar.c;
        Date date2 = hVar.f2468b;
        if (zEquals && date2.equals(chartListViewModel.getEndDate()) && z4 == chartListViewModel.isYearDate()) {
            return;
        }
        chartListViewModel.setStartDate(date);
        chartListViewModel.setEndDate(date2);
        chartListViewModel.setYearDate(z4);
        chartListViewModel.setCustomDate(hVar.d);
        this.mBinding.layoutTime.tvTitle.setText(chartListViewModel.getDate());
        chartListViewModel.loadData();
        showContentLoading();
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r0v3, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r3v2, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    @da.k(threadMode = ThreadMode.MAIN)
    public void onEventDetailTypeRename(k3.f fVar) {
        if ((((ChartListViewModel) getViewModel()).isItemType() && fVar.f7172a == 1) || (((ChartListViewModel) getViewModel()).isBigType() && fVar.f7172a == 0)) {
            showContentLoading();
            ((ChartListViewModel) getViewModel()).loadData();
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v1, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    @da.k(threadMode = ThreadMode.MAIN)
    public void onEventUpdateList(k3.g gVar) {
        showContentLoading();
        ((ChartListViewModel) getViewModel()).loadData();
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v2, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r4v3, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r4v6, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public boolean onOptionsItemSelected(@NonNull MenuItem menuItem) {
        int i10;
        if (menuItem.getItemId() != com.ledger.jz.R.id.action_filter) {
            if (menuItem.getItemId() != com.ledger.jz.R.id.action_setting) {
                return super.onOptionsItemSelected(menuItem);
            }
            new SettingDialog(this).show();
            return true;
        }
        if (((ChartListViewModel) getViewModel()).isSpeedingType()) {
            i10 = 1;
        } else {
            i10 = ((ChartListViewModel) getViewModel()).isIncomeType() ? 2 : 3;
        }
        startActivityForResult(SearchFilterActivity.create(this, ((ChartListViewModel) getViewModel()).getFilterModel(), 2, i10), 0);
        return true;
    }
    public boolean useSystemActionBar() {
        return false;
    }
}
