package com.alicloud.databox.opensdk.io;

import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class f implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f535a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ d f536b;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [com.alicloud.databox.opensdk.io.e.c(com.alicloud.databox.opensdk.io.d, java.io.File, java.util.LinkedHashSet, java.util.ArrayList):void] */
    public /* synthetic */ f(d dVar, long j3, long j4) {
        this.f536b = dVar;
    }
    public final void run() {
        switch (this.f535a) {
            case 0:
                d task = this.f536b;
                kotlin.jvm.internal.k.e(task, "$task");
                Iterator it = task.f525b.iterator();
                while (it.hasNext()) {
                    ((com.alicloud.databox.opensdk.i) it.next()).accept(m.f544a);
                }
                break;
            default:
                d task2 = this.f536b;
                kotlin.jvm.internal.k.e(task2, "$task");
                Iterator it2 = task2.f525b.iterator();
                while (it2.hasNext()) {
                    ((com.alicloud.databox.opensdk.i) it2.next()).accept(new m());
                }
                break;
        }
    }
}
