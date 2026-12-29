package com.alicloud.databox.opensdk;

import android.content.Context;
import android.content.IntentFilter;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class c implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f506a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f507b;

    public /* synthetic */ c(int i10, Object obj) {
        this.f506a = i10;
        this.f507b = obj;
    }
    public final void accept(Object obj) {
        Object obj2 = this.f507b;
        Exception it = (Exception) obj;
        switch (this.f506a) {
            case 0:
                kotlin.jvm.internal.k.d(it, "it");
                ((e4.c) obj2).accept(it);
                break;
            default:
                kotlin.jvm.internal.k.d(it, "it");
                IntentFilter intentFilter = a.f498a;
                a.a((Context) obj2, AliyunpanAction.NOTIFY_LOGIN_FAILED, it.getMessage());
                break;
        }
    }
}
