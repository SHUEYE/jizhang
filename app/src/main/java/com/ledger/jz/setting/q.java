package com.ledger.jz.setting;

import android.content.DialogInterface;
import android.widget.TextView;
import com.ledger.jz.entity.ConfigEntity;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes3.dex */
public final class q implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e f2305a;

    public q(e eVar) {
        this.f2305a = eVar;
    }
    public final void onClick(DialogInterface dialogInterface, int i10) {
        int iJ = ConfigEntity.j(i10);
        if (iJ != -1) {
            AppWidgetDataSettingActivity appWidgetDataSettingActivity = this.f2305a.f2235b;
            ConfigEntity.DataConfig dataConfig = appWidgetDataSettingActivity.mDataConfig;
            if (iJ != dataConfig.a3) {
                dataConfig.a3 = iJ;
                TextView textView = appWidgetDataSettingActivity.mBinding.tvRightTitle;
                LinkedHashMap<Integer, String> linkedHashMap = ConfigEntity.TYPE;
                textView.setText(linkedHashMap.get(Integer.valueOf(iJ)));
                appWidgetDataSettingActivity.mBinding.tvType3.setText(linkedHashMap.get(Integer.valueOf(iJ)));
                new p(this).f(new Void[0]);
            }
        }
    }
}
