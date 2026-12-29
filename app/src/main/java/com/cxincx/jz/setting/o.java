package com.cxincx.jz.setting;

import android.content.DialogInterface;
import android.widget.TextView;
import com.cxincx.jz.entity.ConfigEntity;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes3.dex */
public final class o implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e f2303a;

    public o(e eVar) {
        this.f2303a = eVar;
    }
    public final void onClick(DialogInterface dialogInterface, int i10) {
        int iJ = ConfigEntity.j(i10);
        if (iJ != -1) {
            AppWidgetDataSettingActivity appWidgetDataSettingActivity = this.f2303a.f2235b;
            ConfigEntity.DataConfig dataConfig = appWidgetDataSettingActivity.mDataConfig;
            if (iJ != dataConfig.f1790a2) {
                dataConfig.f1790a2 = iJ;
                TextView textView = appWidgetDataSettingActivity.mBinding.tvCenterTitle;
                LinkedHashMap<Integer, String> linkedHashMap = ConfigEntity.TYPE;
                textView.setText(linkedHashMap.get(Integer.valueOf(iJ)));
                appWidgetDataSettingActivity.mBinding.tvType2.setText(linkedHashMap.get(Integer.valueOf(iJ)));
                new n(this).f(new Void[0]);
            }
        }
    }
}
