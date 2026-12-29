package com.cxincx.jz.setting.auto.accessibility;

import com.cxincx.jz.setting.auto.AutoWidget;
import com.cxincx.jz.setting.auto.parser.ParserModel;
import com.cxincx.jz.setting.auto.service.AutoService;

/* JADX INFO: loaded from: classes3.dex */
public final class d implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ParserModel f253a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f254b;
    public final /* synthetic */ String c;
    public final /* synthetic */ String d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ AutoService f255e;

    public d(AutoService autoService, ParserModel parserModel, long j3, String str, String str2) {
        this.f255e = autoService;
        this.f253a = parserModel;
        this.f254b = j3;
        this.c = str;
        this.d = str2;
    }
    public final void run() {
        if (AutoService.f2065s || !com.cxincx.jz.core.state.d.g) {
            AutoWidget.sShowing = false;
        } else {
            new AutoWidget(com.cxincx.jz.utils.a.g(this.f255e), this.f253a, this.f254b, 0, this.c, this.d).show();
        }
    }
}
