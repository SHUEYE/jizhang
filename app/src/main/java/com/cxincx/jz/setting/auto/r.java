package com.cxincx.jz.setting.auto;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import com.cxincx.jz.setting.HelpActivity;
import com.cxincx.jz.setting.currency.CurrencyManageActivity;

/* JADX INFO: loaded from: classes3.dex */
public final class r implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2060a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f2061b;

    public /* synthetic */ r(Context context, int i10) {
        this.f2060a = i10;
        this.f2061b = context;
    }

    /* JADX DEBUG: Class process forced to load method for inline: com.cxincx.jz.setting.auto.AutoSettingActivity.l():void */
    public final void onClick(DialogInterface dialogInterface, int i10) {
        switch (this.f2060a) {
            case 0:
                AutoSettingActivity.sHasShownOverlayDialog = true;
                kotlin.collections.c0.k(this.f2061b);
                break;
            case 1:
                kotlin.collections.c0.h(this.f2061b);
                break;
            case 2:
                HelpActivity.start(this.f2061b, "file:///android_asset/support/auto/16.html");
                break;
            case 3:
                com.cxincx.jz.utils.a.d(this.f2061b, true);
                break;
            default:
                Context context = this.f2061b;
                Intent intent = new Intent(context, (Class<?>) CurrencyManageActivity.class);
                if (!(context instanceof Activity)) {
                    intent.addFlags(268435456);
                }
                context.startActivity(intent);
                break;
        }
    }
}
