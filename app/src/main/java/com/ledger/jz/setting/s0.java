package com.ledger.jz.setting;

import android.content.DialogInterface;
import android.widget.TextView;
import com.ledger.jz.entity.ConfigEntity;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes3.dex */
public final class s0 implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ m0 f2332a;

    public s0(m0 m0Var) {
        this.f2332a = m0Var;
    }
    public final void onClick(DialogInterface dialogInterface, int i10) {
        int iJ = ConfigEntity.j(i10);
        if (iJ != -1) {
            HomeDataSettingActivity homeDataSettingActivity = this.f2332a.f2299b;
            if (iJ != homeDataSettingActivity.mDataConfig.f1792h3) {
                homeDataSettingActivity.mDataConfig.f1792h3 = iJ;
                TextView textView = homeDataSettingActivity.mBinding.tvTitle3;
                LinkedHashMap<Integer, String> linkedHashMap = ConfigEntity.TYPE;
                textView.setText(linkedHashMap.get(Integer.valueOf(iJ)));
                homeDataSettingActivity.mBinding.layout3.setText(linkedHashMap.get(Integer.valueOf(iJ)));
                new r0(this).f(new Void[0]);
            }
        }
    }
}
