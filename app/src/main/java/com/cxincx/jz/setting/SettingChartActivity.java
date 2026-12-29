package com.cxincx.jz.setting;

import android.os.Bundle;
import androidx.annotation.Nullable;
import com.cxincx.base.activity.BaseViewModel;
import com.cxincx.jz.base.XxSettingActivity;
import com.cxincx.jz.databinding.ChartSettingActivityBinding;
import org.greenrobot.eventbus.ThreadMode;

/* JADX INFO: loaded from: classes3.dex */
public class SettingChartActivity extends XxSettingActivity<BaseViewModel> {
    public ChartSettingActivityBinding mBinding;
    public void initContentView() {
        ChartSettingActivityBinding chartSettingActivityBindingInflate = ChartSettingActivityBinding.inflate(getLayoutInflater());
        this.mBinding = chartSettingActivityBindingInflate;
        setContentView(chartSettingActivityBindingInflate.getRoot());
    }
    public void initView(BaseViewModel baseViewModel) {
        this.mBinding.layoutChart.setOnClickListener(new u0(this, 0));
        this.mBinding.tvMonthStart.setText(getString(com.cxincx.jz.R.string.setting_month_start_day, Integer.valueOf(com.cxincx.jz.core.state.d.s().d())));
        this.mBinding.tvMonthStart.setOnClickListener(new u0(this, 1));
        this.mBinding.tvWeekStart.setText(getResources().getStringArray(com.cxincx.jz.R.array.week_arr)[com.cxincx.jz.core.state.d.s().e()]);
        this.mBinding.tvWeekStart.setOnClickListener(new u0(this, 2));
    }
    public BaseViewModel initViewModel(Bundle bundle) {
        return null;
    }
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        da.e.b().i(this);
    }
    public void onDestroy() {
        super.onDestroy();
        da.e.b().k(this);
    }

    @da.k(threadMode = ThreadMode.MAIN)
    public void onEventMonthStartDayChangedEvent(com.cxincx.jz.core.event.u uVar) {
        this.mBinding.tvMonthStart.setText(getString(com.cxincx.jz.R.string.setting_month_start_day, Integer.valueOf(com.cxincx.jz.core.state.d.s().d())));
        this.mBinding.tvWeekStart.setText(getResources().getStringArray(com.cxincx.jz.R.array.week_arr)[com.cxincx.jz.core.state.d.s().e()]);
    }
}
