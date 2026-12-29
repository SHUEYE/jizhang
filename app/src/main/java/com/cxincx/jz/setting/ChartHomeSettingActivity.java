package com.cxincx.jz.setting;

import android.os.Bundle;
import android.view.LayoutInflater;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.cxincx.base.activity.BaseViewModel;
import com.cxincx.jz.base.XxSettingActivity;
import com.cxincx.jz.databinding.SettingChartActivityBinding;
import com.cxincx.jz.entity.AppConfigEntity;

/* JADX INFO: loaded from: classes3.dex */
public class ChartHomeSettingActivity extends XxSettingActivity<BaseViewModel> {
    public SettingChartActivityBinding mBinding;
    public String mInitOrder;
    public void initContentView() {
        SettingChartActivityBinding settingChartActivityBindingInflate = SettingChartActivityBinding.inflate(LayoutInflater.from(this));
        this.mBinding = settingChartActivityBindingInflate;
        setContentView(settingChartActivityBindingInflate.getRoot());
    }
    public void initView(BaseViewModel baseViewModel) {
        this.mBinding.layoutSummary.getSwitch().setChecked(com.cxincx.jz.core.state.d.f9444b0);
        this.mBinding.layoutSummary.getSwitch().setOnCheckedChangeListener(new com.cxincx.jz.detail.setting.f(5));
        this.mBinding.layoutTag.getSwitch().setChecked(!AppConfigEntity.a("hide_tag_none", false));
        this.mBinding.layoutTag.getSwitch().setOnCheckedChangeListener(new com.cxincx.jz.detail.setting.f(6));
        this.mBinding.layoutShop.getSwitch().setChecked(!AppConfigEntity.a("hide_shop_none", false));
        this.mBinding.layoutShop.getSwitch().setOnCheckedChangeListener(new com.cxincx.jz.detail.setting.f(7));
        int trendStyle = com.cxincx.jz.chart.ChartStyleConfig.getTrendStyle();
        int trendBtnId;
        if (trendStyle == com.cxincx.jz.chart.ChartStyleConfig.TREND_CAPSULE) {
            trendBtnId = com.cxincx.jz.R.id.btn_setting_trend_capsule;
        } else if (trendStyle == com.cxincx.jz.chart.ChartStyleConfig.TREND_COMBO) {
            trendBtnId = com.cxincx.jz.R.id.btn_setting_trend_combo;
        } else if (trendStyle == com.cxincx.jz.chart.ChartStyleConfig.TREND_SHARP_LINE) {
            trendBtnId = com.cxincx.jz.R.id.btn_setting_trend_sharp;
        } else {
            trendBtnId = com.cxincx.jz.R.id.btn_setting_trend_curve;
        }
        this.mBinding.tgChartTrendStyle.check(trendBtnId);
        this.mBinding.tgChartTrendStyle.addOnButtonCheckedListener((group, checkedId, isChecked) -> {
            if (!isChecked) {
                return;
            }
            int next;
            if (checkedId == com.cxincx.jz.R.id.btn_setting_trend_capsule) {
                next = com.cxincx.jz.chart.ChartStyleConfig.TREND_CAPSULE;
            } else if (checkedId == com.cxincx.jz.R.id.btn_setting_trend_combo) {
                next = com.cxincx.jz.chart.ChartStyleConfig.TREND_COMBO;
            } else if (checkedId == com.cxincx.jz.R.id.btn_setting_trend_sharp) {
                next = com.cxincx.jz.chart.ChartStyleConfig.TREND_SHARP_LINE;
            } else {
                next = com.cxincx.jz.chart.ChartStyleConfig.TREND_CURVE;
            }
            com.cxincx.jz.chart.ChartStyleConfig.setTrendStyle(next);
        });
        int breakdownStyle = com.cxincx.jz.chart.ChartStyleConfig.getBreakdownStyle();
        int breakdownBtnId;
        if (breakdownStyle == com.cxincx.jz.chart.ChartStyleConfig.BREAKDOWN_BAR) {
            breakdownBtnId = com.cxincx.jz.R.id.btn_setting_breakdown_bar;
        } else if (breakdownStyle == com.cxincx.jz.chart.ChartStyleConfig.BREAKDOWN_BUBBLE) {
            breakdownBtnId = com.cxincx.jz.R.id.btn_setting_breakdown_bubble;
        } else {
            breakdownBtnId = com.cxincx.jz.R.id.btn_setting_breakdown_pie;
        }
        this.mBinding.tgChartBreakdownStyle.check(breakdownBtnId);
        this.mBinding.tgChartBreakdownStyle.addOnButtonCheckedListener((group, checkedId, isChecked) -> {
            if (!isChecked) {
                return;
            }
            int next;
            if (checkedId == com.cxincx.jz.R.id.btn_setting_breakdown_bar) {
                next = com.cxincx.jz.chart.ChartStyleConfig.BREAKDOWN_BAR;
            } else if (checkedId == com.cxincx.jz.R.id.btn_setting_breakdown_bubble) {
                next = com.cxincx.jz.chart.ChartStyleConfig.BREAKDOWN_BUBBLE;
            } else {
                next = com.cxincx.jz.chart.ChartStyleConfig.BREAKDOWN_PIE;
            }
            com.cxincx.jz.chart.ChartStyleConfig.setBreakdownStyle(next);
        });
        HomeDataSettingActivity.ItemOrderAdapter itemOrderAdapter = new HomeDataSettingActivity.ItemOrderAdapter(this, com.cxincx.jz.core.state.d.s().c().list, 0);
        this.mBinding.rvList.setLayoutManager(new LinearLayoutManager(this));
        this.mBinding.rvList.addItemDecoration(o1.a.f(this, 8.0f));
        this.mBinding.rvList.setLongPressDragEnabled(true, new v(itemOrderAdapter));
        this.mBinding.rvList.setAdapter(itemOrderAdapter);
    }
    public BaseViewModel initViewModel(Bundle bundle) {
        this.mInitOrder = com.cxincx.jz.utils.a.f(com.cxincx.jz.core.state.d.s().c());
        return null;
    }
    public boolean onBackPressedCompat() {
        String str = this.mInitOrder;
        if (str == null || str.equals(com.cxincx.jz.utils.a.f(com.cxincx.jz.core.state.d.s().c()))) {
            return false;
        }
        da.e.b().e(new com.cxincx.jz.core.event.f());
        return false;
    }
}
