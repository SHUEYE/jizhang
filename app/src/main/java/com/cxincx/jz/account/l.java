package com.cxincx.jz.account;

import android.content.DialogInterface;
import com.cxincx.jz.account.vm.AccountChartViewModel;
import com.cxincx.jz.entity.AppConfigEntity;
import com.cxincx.jz.widget.CommonSettingTextView;

/* JADX INFO: loaded from: classes3.dex */
public final class l implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ m f1166a;

    public l(m mVar) {
        this.f1166a = mVar;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r4v7, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public final void onClick(DialogInterface dialogInterface, int i10) {
        m mVar = this.f1166a;
        AccountChartActivity.SettingDialog settingDialog = mVar.f1169b;
        CommonSettingTextView commonSettingTextView = settingDialog.binding.layoutCount2;
        String[] strArr = mVar.f1168a;
        commonSettingTextView.setText(strArr[i10]);
        AppConfigEntity.d(Integer.valueOf(Integer.parseInt(strArr[i10])), "account_pie_item_count");
        ((AccountChartViewModel) settingDialog._outer().getViewModel()).loadPie();
    }
}
