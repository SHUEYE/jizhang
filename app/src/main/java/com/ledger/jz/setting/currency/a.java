package com.ledger.jz.setting.currency;

import com.ledger.jz.setting.currency.vm.CurrencyEditViewModel;

/* JADX INFO: loaded from: classes3.dex */
public final class a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ CurrencyEditViewModel f2149a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f2150b;
    public final /* synthetic */ String c;
    public final /* synthetic */ float d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ CurrencyEditActivity f2151e;

    public a(CurrencyEditActivity currencyEditActivity, CurrencyEditViewModel currencyEditViewModel, String str, String str2, float f3) {
        this.f2151e = currencyEditActivity;
        this.f2149a = currencyEditViewModel;
        this.f2150b = str;
        this.c = str2;
        this.d = f3;
    }
    public final void run() {
        this.f2149a.save(this.f2150b, this.c, this.d);
        CurrencyEditActivity currencyEditActivity = this.f2151e;
        currencyEditActivity.setResult(-1);
        currencyEditActivity.finish();
    }
}
