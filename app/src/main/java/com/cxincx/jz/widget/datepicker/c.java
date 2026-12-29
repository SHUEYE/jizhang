package com.cxincx.jz.widget.datepicker;

import android.view.View;

/* JADX INFO: loaded from: classes3.dex */
public final class c implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f2455a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f2456b;
    public final /* synthetic */ e c;

    public c(e eVar, String str, int i10) {
        this.c = eVar;
        this.f2455a = str;
        this.f2456b = i10;
    }
    public final void onClick(View view) {
        e eVar = this.c;
        String str = this.f2455a;
        eVar.d = str;
        eVar.c.l(this.f2456b, str);
    }
}
