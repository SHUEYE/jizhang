package com.ledger.jz.setting;

import android.content.DialogInterface;
import android.widget.TextView;
import com.ledger.jz.entity.ConfigEntity;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes3.dex */
public final class m implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e f2297a;

    public m(e eVar) {
        this.f2297a = eVar;
    }
    public final void onClick(DialogInterface dialogInterface, int i10) {
        int iJ = ConfigEntity.j(i10);
        if (iJ != -1) {
            AppWidgetDataSettingActivity appWidgetDataSettingActivity = this.f2297a.f2235b;
            ConfigEntity.DataConfig dataConfig = appWidgetDataSettingActivity.mDataConfig;
            if (iJ != dataConfig.f1789a1) {
                dataConfig.f1789a1 = iJ;
                TextView textView = appWidgetDataSettingActivity.mBinding.tvLeftTitle;
                LinkedHashMap<Integer, String> linkedHashMap = ConfigEntity.TYPE;
                textView.setText(linkedHashMap.get(Integer.valueOf(iJ)));
                appWidgetDataSettingActivity.mBinding.tvType1.setText(linkedHashMap.get(Integer.valueOf(iJ)));
                new l(this).f(new Void[0]);
            }
        }
    }
}
