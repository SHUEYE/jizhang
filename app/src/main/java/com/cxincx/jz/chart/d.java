package com.cxincx.jz.chart;

import android.view.View;
import com.cxincx.jz.chart.vm.ChartViewModel;
import com.cxincx.jz.entity.AppConfigEntity;
import com.cxincx.jz.main.MainActivity;

/* JADX INFO: loaded from: classes3.dex */
public final class d implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1269a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ChartFragment f1270b;

    public /* synthetic */ d(ChartFragment chartFragment, int i10) {
        this.f1269a = i10;
        this.f1270b = chartFragment;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v18, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r0v4, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public final void onClick(View view) {
        switch (this.f1269a) {
            case 0:
                this.f1270b.selectBook();
                break;
            case 1:
                ChartFragment chartFragment = this.f1270b;
                if (chartFragment.mSpeedingBinding.layoutTip.getRoot().getVisibility() == 0) {
                    AppConfigEntity.d(Boolean.TRUE, "chart_click_tip");
                    chartFragment.mSpeedingBinding.layoutTip.getRoot().setVisibility(8);
                }
                int speedingTypePosition = ((ChartViewModel) chartFragment.getViewModel()).getSpeedingTypePosition();
                if (speedingTypePosition == 1) {
                    chartFragment.startListActivity(com.cxincx.jz.R.string.chart_type_speeding);
                } else if (speedingTypePosition == 2) {
                    chartFragment.startListActivity(com.cxincx.jz.R.string.chart_type_speeding_tag);
                } else if (speedingTypePosition == 3) {
                    chartFragment.startListActivity(com.cxincx.jz.R.string.chart_type_speeding_member);
                } else if (speedingTypePosition == 4) {
                    chartFragment.startListActivity(com.cxincx.jz.R.string.chart_type_speeding_shop);
                } else if (speedingTypePosition == 5) {
                    chartFragment.startListActivity(com.cxincx.jz.R.string.chart_type_speeding_account);
                } else {
                    chartFragment.startListActivity(com.cxincx.jz.R.string.chart_type_speeding_item);
                }
                break;
            case 2:
                this.f1270b.startListActivity(com.cxincx.jz.R.string.chart_type_speeding_month);
                break;
            case 3:
                ChartFragment chartFragment2 = this.f1270b;
                int incomeTypePosition = ((ChartViewModel) chartFragment2.getViewModel()).getIncomeTypePosition();
                if (incomeTypePosition == 1) {
                    chartFragment2.startListActivity(com.cxincx.jz.R.string.chart_type_income_big);
                } else if (incomeTypePosition == 2) {
                    chartFragment2.startListActivity(com.cxincx.jz.R.string.chart_type_income_tag);
                } else if (incomeTypePosition == 3) {
                    chartFragment2.startListActivity(com.cxincx.jz.R.string.chart_type_income_member);
                } else if (incomeTypePosition == 4) {
                    chartFragment2.startListActivity(com.cxincx.jz.R.string.chart_type_income_shop);
                } else if (incomeTypePosition == 5) {
                    chartFragment2.startListActivity(com.cxincx.jz.R.string.chart_type_income_account);
                } else {
                    chartFragment2.startListActivity(com.cxincx.jz.R.string.chart_type_income);
                }
                break;
            case 4:
                this.f1270b.startListActivity(com.cxincx.jz.R.string.chart_type_income_month);
                break;
            case 5:
                this.f1270b.startListActivity(com.cxincx.jz.R.string.chart_type_balance_day);
                break;
            case 6:
                this.f1270b.startListActivity(com.cxincx.jz.R.string.chart_type_balance);
                break;
            default:
                ((MainActivity) this.f1270b.getActivity()).openDrawer();
                break;
        }
    }
}
