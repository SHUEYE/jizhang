package com.cxincx.jz.chart;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import androidx.annotation.NonNull;
import com.cxincx.base.activity.BaseBottomSheetDialog;
import com.cxincx.base.activity.BaseViewModel;
import com.cxincx.jz.databinding.ChartTypePickerFragmentBinding;
import com.google.android.material.button.MaterialButton;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class ChartTypePickerDialog extends BaseBottomSheetDialog<BaseViewModel> {
    public static final int TYPE_ALL = 0;
    public static final int TYPE_ONLY_INCOME = 2;
    public static final int TYPE_ONLY_SPEEDING = 1;
    public static final int TYPE_SPEEDING_INCOME = 3;
    public ChartTypePickerFragmentBinding mBinding;
    public v2.a mClickListener;
    public int mCurrent;
    public final int mType;

    public ChartTypePickerDialog(@NonNull Context context, int i10) {
        super(context, null);
        this.mType = i10;
    }

    public void removeBalance() {
        ChartTypePickerFragmentBinding chartTypePickerFragmentBinding = this.mBinding;
        chartTypePickerFragmentBinding.layout.removeView(chartTypePickerFragmentBinding.titleBalance);
        ChartTypePickerFragmentBinding chartTypePickerFragmentBinding2 = this.mBinding;
        chartTypePickerFragmentBinding2.layout.removeView(chartTypePickerFragmentBinding2.chartTypeSpeedingMonth);
        ChartTypePickerFragmentBinding chartTypePickerFragmentBinding3 = this.mBinding;
        chartTypePickerFragmentBinding3.layout.removeView(chartTypePickerFragmentBinding3.chartTypeIncomeMonth);
        ChartTypePickerFragmentBinding chartTypePickerFragmentBinding4 = this.mBinding;
        chartTypePickerFragmentBinding4.layout.removeView(chartTypePickerFragmentBinding4.chartTypeBalance);
        ChartTypePickerFragmentBinding chartTypePickerFragmentBinding5 = this.mBinding;
        chartTypePickerFragmentBinding5.layout.removeView(chartTypePickerFragmentBinding5.chartTypeBalanceDay);
        ChartTypePickerFragmentBinding chartTypePickerFragmentBinding6 = this.mBinding;
        chartTypePickerFragmentBinding6.layout.removeView(chartTypePickerFragmentBinding6.chartTypeBalanceYear);
        ChartTypePickerFragmentBinding chartTypePickerFragmentBinding7 = this.mBinding;
        chartTypePickerFragmentBinding7.layout.removeView(chartTypePickerFragmentBinding7.chartTypeAccountChart);
    }

    public void removeIncome() {
        ChartTypePickerFragmentBinding chartTypePickerFragmentBinding = this.mBinding;
        chartTypePickerFragmentBinding.layout.removeView(chartTypePickerFragmentBinding.titleIncome);
        ChartTypePickerFragmentBinding chartTypePickerFragmentBinding2 = this.mBinding;
        chartTypePickerFragmentBinding2.layout.removeView(chartTypePickerFragmentBinding2.chartTypeIncome);
        ChartTypePickerFragmentBinding chartTypePickerFragmentBinding3 = this.mBinding;
        chartTypePickerFragmentBinding3.layout.removeView(chartTypePickerFragmentBinding3.chartTypeIncomeAccount);
        ChartTypePickerFragmentBinding chartTypePickerFragmentBinding4 = this.mBinding;
        chartTypePickerFragmentBinding4.layout.removeView(chartTypePickerFragmentBinding4.chartTypeIncomeShop);
        ChartTypePickerFragmentBinding chartTypePickerFragmentBinding5 = this.mBinding;
        chartTypePickerFragmentBinding5.layout.removeView(chartTypePickerFragmentBinding5.chartTypeIncomeBig);
        ChartTypePickerFragmentBinding chartTypePickerFragmentBinding6 = this.mBinding;
        chartTypePickerFragmentBinding6.layout.removeView(chartTypePickerFragmentBinding6.chartTypeIncomeMember);
        ChartTypePickerFragmentBinding chartTypePickerFragmentBinding7 = this.mBinding;
        chartTypePickerFragmentBinding7.layout.removeView(chartTypePickerFragmentBinding7.chartTypeIncomeTag);
    }

    public void removeSpeeding() {
        ChartTypePickerFragmentBinding chartTypePickerFragmentBinding = this.mBinding;
        chartTypePickerFragmentBinding.layout.removeView(chartTypePickerFragmentBinding.titleSpeeding);
        ChartTypePickerFragmentBinding chartTypePickerFragmentBinding2 = this.mBinding;
        chartTypePickerFragmentBinding2.layout.removeView(chartTypePickerFragmentBinding2.chartTypeSpeeding);
        ChartTypePickerFragmentBinding chartTypePickerFragmentBinding3 = this.mBinding;
        chartTypePickerFragmentBinding3.layout.removeView(chartTypePickerFragmentBinding3.chartTypeSpeedingAccount);
        ChartTypePickerFragmentBinding chartTypePickerFragmentBinding4 = this.mBinding;
        chartTypePickerFragmentBinding4.layout.removeView(chartTypePickerFragmentBinding4.chartTypeSpeedingShop);
        ChartTypePickerFragmentBinding chartTypePickerFragmentBinding5 = this.mBinding;
        chartTypePickerFragmentBinding5.layout.removeView(chartTypePickerFragmentBinding5.chartTypeSpeedingItem);
        ChartTypePickerFragmentBinding chartTypePickerFragmentBinding6 = this.mBinding;
        chartTypePickerFragmentBinding6.layout.removeView(chartTypePickerFragmentBinding6.chartTypeSpeedingMember);
        ChartTypePickerFragmentBinding chartTypePickerFragmentBinding7 = this.mBinding;
        chartTypePickerFragmentBinding7.layout.removeView(chartTypePickerFragmentBinding7.chartTypeSpeedingTag);
    }
    public View inflateLayoutView(@NonNull LayoutInflater layoutInflater) {
        ChartTypePickerFragmentBinding chartTypePickerFragmentBindingInflate = ChartTypePickerFragmentBinding.inflate(layoutInflater);
        this.mBinding = chartTypePickerFragmentBindingInflate;
        return chartTypePickerFragmentBindingInflate.getRoot();
    }
    public void initView(View view, BaseViewModel baseViewModel) {
        HashMap map = new HashMap();
        map.put(this.mBinding.chartTypeSpeeding, Integer.valueOf(com.cxincx.jz.R.string.chart_type_speeding));
        map.put(this.mBinding.chartTypeSpeedingItem, Integer.valueOf(com.cxincx.jz.R.string.chart_type_speeding_item));
        map.put(this.mBinding.chartTypeSpeedingAccount, Integer.valueOf(com.cxincx.jz.R.string.chart_type_speeding_account));
        map.put(this.mBinding.chartTypeSpeedingMember, Integer.valueOf(com.cxincx.jz.R.string.chart_type_speeding_member));
        map.put(this.mBinding.chartTypeSpeedingShop, Integer.valueOf(com.cxincx.jz.R.string.chart_type_speeding_shop));
        map.put(this.mBinding.chartTypeSpeedingTag, Integer.valueOf(com.cxincx.jz.R.string.chart_type_speeding_tag));
        map.put(this.mBinding.chartTypeSpeedingMonth, Integer.valueOf(com.cxincx.jz.R.string.chart_type_speeding_month));
        map.put(this.mBinding.chartTypeIncome, Integer.valueOf(com.cxincx.jz.R.string.chart_type_income));
        map.put(this.mBinding.chartTypeIncomeAccount, Integer.valueOf(com.cxincx.jz.R.string.chart_type_income_account));
        map.put(this.mBinding.chartTypeIncomeMember, Integer.valueOf(com.cxincx.jz.R.string.chart_type_income_member));
        map.put(this.mBinding.chartTypeIncomeTag, Integer.valueOf(com.cxincx.jz.R.string.chart_type_income_tag));
        map.put(this.mBinding.chartTypeIncomeMonth, Integer.valueOf(com.cxincx.jz.R.string.chart_type_income_month));
        map.put(this.mBinding.chartTypeIncomeShop, Integer.valueOf(com.cxincx.jz.R.string.chart_type_income_shop));
        map.put(this.mBinding.chartTypeBalance, Integer.valueOf(com.cxincx.jz.R.string.chart_type_balance));
        map.put(this.mBinding.chartTypeBalanceYear, Integer.valueOf(com.cxincx.jz.R.string.chart_type_balance_year));
        map.put(this.mBinding.chartTypeBalanceDay, Integer.valueOf(com.cxincx.jz.R.string.chart_type_balance_day));
        map.put(this.mBinding.chartTypeIncomeBig, Integer.valueOf(com.cxincx.jz.R.string.chart_type_income_big));
        if (com.cxincx.jz.core.state.d.Q) {
            this.mBinding.chartTypeIncome.setText(com.cxincx.jz.R.string.chart_type_income_item);
        }
        for (Map.Entry entry : ((java.util.Map<?, ?>) map).entrySet()) {
            MaterialButton materialButton = (MaterialButton) entry.getKey();
            materialButton.setOnClickListener(new c4.a(5, this, entry));
            if (((Integer) entry.getValue()).intValue() == this.mCurrent) {
                materialButton.setChecked(true);
            }
        }
        this.mBinding.chartTypeAccountChart.setOnClickListener(new com.cxincx.jz.book.a(5, this));
        if (com.cxincx.jz.core.state.d.M) {
            ChartTypePickerFragmentBinding chartTypePickerFragmentBinding = this.mBinding;
            chartTypePickerFragmentBinding.layout.removeView(chartTypePickerFragmentBinding.chartTypeIncomeTag);
            ChartTypePickerFragmentBinding chartTypePickerFragmentBinding2 = this.mBinding;
            chartTypePickerFragmentBinding2.layout.removeView(chartTypePickerFragmentBinding2.chartTypeSpeedingTag);
        }
        if (com.cxincx.jz.core.state.d.L) {
            ChartTypePickerFragmentBinding chartTypePickerFragmentBinding3 = this.mBinding;
            chartTypePickerFragmentBinding3.layout.removeView(chartTypePickerFragmentBinding3.chartTypeIncomeShop);
            ChartTypePickerFragmentBinding chartTypePickerFragmentBinding4 = this.mBinding;
            chartTypePickerFragmentBinding4.layout.removeView(chartTypePickerFragmentBinding4.chartTypeSpeedingShop);
        }
        if (com.cxincx.jz.core.state.d.K) {
            ChartTypePickerFragmentBinding chartTypePickerFragmentBinding5 = this.mBinding;
            chartTypePickerFragmentBinding5.layout.removeView(chartTypePickerFragmentBinding5.chartTypeIncomeMember);
            ChartTypePickerFragmentBinding chartTypePickerFragmentBinding6 = this.mBinding;
            chartTypePickerFragmentBinding6.layout.removeView(chartTypePickerFragmentBinding6.chartTypeSpeedingMember);
        }
        if (!com.cxincx.jz.core.state.d.Q) {
            ChartTypePickerFragmentBinding chartTypePickerFragmentBinding7 = this.mBinding;
            chartTypePickerFragmentBinding7.layout.removeView(chartTypePickerFragmentBinding7.chartTypeIncomeBig);
        }
        int i10 = this.mType;
        if (i10 == 1) {
            removeBalance();
            removeIncome();
        } else if (i10 == 2) {
            removeBalance();
            removeSpeeding();
        } else if (i10 == 3) {
            removeBalance();
        }
    }
    public BaseViewModel initViewModel() {
        return null;
    }

    public void setClickListener(v2.a aVar) {
        this.mClickListener = aVar;
    }

    public void setCurrent(int i10) {
        this.mCurrent = i10;
    }
}
