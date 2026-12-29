package com.ledger.jz.setting;

import android.content.Intent;
import android.view.View;
import androidx.core.content.pm.ShortcutManagerCompat;
import com.ledger.jz.base.XXBaseActivity;
import com.hjq.toast.Toaster;

/* JADX INFO: loaded from: classes3.dex */
public final class c1 implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2147a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ SettingMoreActivity f2148b;

    public /* synthetic */ c1(SettingMoreActivity settingMoreActivity, int i10) {
        this.f2147a = i10;
        this.f2148b = settingMoreActivity;
    }
    public final void onClick(View view) {
        switch (this.f2147a) {
            case 0:
                SettingMoreActivity settingMoreActivity = this.f2148b;
                settingMoreActivity.startActivity(new Intent(settingMoreActivity.getActivity(), (Class<?>) AppWidgetDataSettingActivity.class));
                break;
            case 1:
                HelpActivity.start(this.f2148b.getActivity(), "file:///android_asset/support/scheme.html");
                break;
            default:
                XXBaseActivity<?> activity = this.f2148b.getActivity();
                boolean zRequestPinShortcut = false;
                try {
                    if (ShortcutManagerCompat.isRequestPinShortcutSupported(activity)) {
                        zRequestPinShortcut = ShortcutManagerCompat.requestPinShortcut(activity, com.ledger.jz.detail.widget.c.a(activity), null);
                    }
                } catch (Exception e2) {
                    kotlin.reflect.w.H(e2);
                }
                if (!zRequestPinShortcut) {
                    d3.b.b("dc_shortcut", "value", "fail");
                    Toaster.show(com.ledger.jz.R.string.setting_shortcut_failure);
                } else {
                    d3.b.b("dc_shortcut", "value", "success");
                    com.ledger.jz.widget.dialog.d.u(activity, com.ledger.jz.R.string.setting_shortcut_success);
                }
                break;
        }
    }
}
