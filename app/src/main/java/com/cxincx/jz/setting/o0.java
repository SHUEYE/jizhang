package com.cxincx.jz.setting;

import android.content.DialogInterface;
import android.widget.TextView;
import com.cxincx.jz.entity.ConfigEntity;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes3.dex */
public final class o0 implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ m0 f2304a;

    public o0(m0 m0Var) {
        this.f2304a = m0Var;
    }
    public final void onClick(DialogInterface dialogInterface, int i10) {
        int iJ = ConfigEntity.j(i10);
        if (iJ != -1) {
            HomeDataSettingActivity homeDataSettingActivity = this.f2304a.f2299b;
            if (iJ != homeDataSettingActivity.mDataConfig.f1791h1) {
                homeDataSettingActivity.mDataConfig.f1791h1 = iJ;
                TextView textView = homeDataSettingActivity.mBinding.tvTitle1;
                LinkedHashMap<Integer, String> linkedHashMap = ConfigEntity.TYPE;
                textView.setText(linkedHashMap.get(Integer.valueOf(iJ)));
                homeDataSettingActivity.mBinding.layout1.setText(linkedHashMap.get(Integer.valueOf(iJ)));
                new n0(this).f(new Void[0]);
            }
        }
    }
}
