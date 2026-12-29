package com.ledger.jz.setting;

import android.os.Bundle;
import android.view.LayoutInflater;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.ledger.base.activity.BaseViewModel;
import com.ledger.jz.base.XxSettingActivity;
import com.ledger.jz.databinding.SettingChartActivityBinding;
import com.ledger.jz.entity.AppConfigEntity;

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
        this.mBinding.layoutSummary.getSwitch().setChecked(com.ledger.jz.core.state.d.f9444b0);
        this.mBinding.layoutSummary.getSwitch().setOnCheckedChangeListener(new com.ledger.jz.detail.setting.f(5));
        this.mBinding.layoutTag.getSwitch().setChecked(!AppConfigEntity.a("hide_tag_none", false));
        this.mBinding.layoutTag.getSwitch().setOnCheckedChangeListener(new com.ledger.jz.detail.setting.f(6));
        this.mBinding.layoutShop.getSwitch().setChecked(!AppConfigEntity.a("hide_shop_none", false));
        this.mBinding.layoutShop.getSwitch().setOnCheckedChangeListener(new com.ledger.jz.detail.setting.f(7));
        int trendStyle = com.ledger.jz.chart.ChartStyleConfig.getTrendStyle();
        int trendBtnId;
        if (trendStyle == com.ledger.jz.chart.ChartStyleConfig.TREND_CAPSULE) {
            trendBtnId = com.ledger.jz.R.id.btn_setting_trend_capsule;
        } else if (trendStyle == com.ledger.jz.chart.ChartStyleConfig.TREND_COMBO) {
            trendBtnId = com.ledger.jz.R.id.btn_setting_trend_combo;
        } else if (trendStyle == com.ledger.jz.chart.ChartStyleConfig.TREND_SHARP_LINE) {
            trendBtnId = com.ledger.jz.R.id.btn_setting_trend_sharp;
        } else {
            trendBtnId = com.ledger.jz.R.id.btn_setting_trend_curve;
        }
        this.mBinding.tgChartTrendStyle.check(trendBtnId);
        this.mBinding.tgChartTrendStyle.addOnButtonCheckedListener((group, checkedId, isChecked) -> {
            if (!isChecked) {
                return;
            }
            int next;
            if (checkedId == com.ledger.jz.R.id.btn_setting_trend_capsule) {
                next = com.ledger.jz.chart.ChartStyleConfig.TREND_CAPSULE;
            } else if (checkedId == com.ledger.jz.R.id.btn_setting_trend_combo) {
                next = com.ledger.jz.chart.ChartStyleConfig.TREND_COMBO;
            } else if (checkedId == com.ledger.jz.R.id.btn_setting_trend_sharp) {
                next = com.ledger.jz.chart.ChartStyleConfig.TREND_SHARP_LINE;
            } else {
                next = com.ledger.jz.chart.ChartStyleConfig.TREND_CURVE;
            }
            com.ledger.jz.chart.ChartStyleConfig.setTrendStyle(next);
        });
        int breakdownStyle = com.ledger.jz.chart.ChartStyleConfig.getBreakdownStyle();
        int breakdownBtnId;
        if (breakdownStyle == com.ledger.jz.chart.ChartStyleConfig.BREAKDOWN_BAR) {
            breakdownBtnId = com.ledger.jz.R.id.btn_setting_breakdown_bar;
        } else if (breakdownStyle == com.ledger.jz.chart.ChartStyleConfig.BREAKDOWN_BUBBLE) {
            breakdownBtnId = com.ledger.jz.R.id.btn_setting_breakdown_bubble;
        } else {
            breakdownBtnId = com.ledger.jz.R.id.btn_setting_breakdown_pie;
        }
        this.mBinding.tgChartBreakdownStyle.check(breakdownBtnId);
        this.mBinding.tgChartBreakdownStyle.addOnButtonCheckedListener((group, checkedId, isChecked) -> {
            if (!isChecked) {
                return;
            }
            int next;
            if (checkedId == com.ledger.jz.R.id.btn_setting_breakdown_bar) {
                next = com.ledger.jz.chart.ChartStyleConfig.BREAKDOWN_BAR;
            } else if (checkedId == com.ledger.jz.R.id.btn_setting_breakdown_bubble) {
                next = com.ledger.jz.chart.ChartStyleConfig.BREAKDOWN_BUBBLE;
            } else {
                next = com.ledger.jz.chart.ChartStyleConfig.BREAKDOWN_PIE;
            }
            com.ledger.jz.chart.ChartStyleConfig.setBreakdownStyle(next);
        });
        HomeDataSettingActivity.ItemOrderAdapter itemOrderAdapter = new HomeDataSettingActivity.ItemOrderAdapter(this, com.ledger.jz.core.state.d.s().c().list, 0);
        this.mBinding.rvList.setLayoutManager(new LinearLayoutManager(this));
        this.mBinding.rvList.addItemDecoration(o1.a.f(this, 8.0f));
        this.mBinding.rvList.setLongPressDragEnabled(true, new v(itemOrderAdapter));
        this.mBinding.rvList.setAdapter(itemOrderAdapter);
    }
    public BaseViewModel initViewModel(Bundle bundle) {
        this.mInitOrder = com.ledger.jz.utils.a.f(com.ledger.jz.core.state.d.s().c());
        return null;
    }
    public boolean onBackPressedCompat() {
        String str = this.mInitOrder;
        if (str == null || str.equals(com.ledger.jz.utils.a.f(com.ledger.jz.core.state.d.s().c()))) {
            return false;
        }
        da.e.b().e(new com.ledger.jz.core.event.f());
        return false;
    }
}
