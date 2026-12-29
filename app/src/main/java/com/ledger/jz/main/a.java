package com.ledger.jz.main;

import android.content.DialogInterface;
import android.content.Intent;
import com.ledger.jz.setting.SettingFontScaleActivity;

/* JADX INFO: loaded from: classes3.dex */
public final class a implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1961a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ MainActivity f1962b;

    public /* synthetic */ a(MainActivity mainActivity, int i10) {
        this.f1961a = i10;
        this.f1962b = mainActivity;
    }
    public final void onClick(DialogInterface dialogInterface, int i10) {
        switch (this.f1961a) {
            case 0:
                try {
                    this.f1962b.getActivity().startActivity(new Intent("android.settings.DATE_SETTINGS"));
                } catch (Exception e2) {
                    e2.printStackTrace();
                    return;
                }
                break;
            default:
                MainActivity mainActivity = this.f1962b;
                mainActivity.startActivity(new Intent(mainActivity.getActivity(), (Class<?>) SettingFontScaleActivity.class));
                break;
        }
    }
}
