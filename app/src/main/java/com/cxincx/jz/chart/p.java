package com.cxincx.jz.chart;

import android.content.DialogInterface;
import com.cxincx.jz.chart.vm.ChartListViewModel;
import com.cxincx.jz.entity.AppConfigEntity;
import com.cxincx.jz.widget.CommonSettingTextView;

/* JADX INFO: loaded from: classes3.dex */
public final class p implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ q f1287a;

    public p(q qVar) {
        this.f1287a = qVar;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r4v7, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public final void onClick(DialogInterface dialogInterface, int i10) {
        q qVar = this.f1287a;
        ChartListActivity.SettingDialog settingDialog = qVar.f1289b;
        CommonSettingTextView commonSettingTextView = settingDialog.binding.layoutCount2;
        String[] strArr = qVar.f1288a;
        commonSettingTextView.setText(strArr[i10]);
        AppConfigEntity.d(Integer.valueOf(Integer.parseInt(strArr[i10])), "chart_pie_item_count");
        ((ChartListViewModel) settingDialog._outer().getViewModel()).loadData();
    }
}
