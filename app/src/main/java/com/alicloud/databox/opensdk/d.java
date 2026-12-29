package com.alicloud.databox.opensdk;

import android.content.Context;
import android.content.IntentFilter;
import android.os.Handler;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class d implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f508a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f509b;
    public final /* synthetic */ Object c;

    public /* synthetic */ d(int i10, Object obj, Object obj2) {
        this.f508a = i10;
        this.f509b = obj;
        this.c = obj2;
    }
    public final void accept(Object obj) {
        Object obj2 = this.c;
        Object obj3 = this.f509b;
        switch (this.f508a) {
            case 0:
                Context context = (Context) obj2;
                try {
                    ((com.alicloud.databox.opensdk.auth.a) obj3).a(((k) obj).f548b.b());
                    IntentFilter intentFilter = a.f498a;
                    a.a(context, AliyunpanAction.NOTIFY_LOGIN_SUCCESS, null);
                } catch (Exception e2) {
                    IntentFilter intentFilter2 = a.f498a;
                    a.a(context, AliyunpanAction.NOTIFY_LOGIN_FAILED, e2.getMessage());
                    return;
                }
                break;
            default:
                final Exception t10 = (Exception) obj;
                kotlin.jvm.internal.k.d(t10, "t");
                final e4.e callback = (e4.e) obj2;
                ((Handler) ((com.alicloud.databox.opensdk.io.e) obj3).f45b).post(new Runnable() {
                    @Override
                    public void run() {
                        callback.accept(t10);
                    }
                });
                break;
        }
    }
}
