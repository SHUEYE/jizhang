package com.cxincx.jz.detail.widget;

import android.content.Context;
import com.cxincx.jz.databinding.DetailCreateHandlingFeeLayoutBinding;

/* JADX INFO: loaded from: classes3.dex */
public final class e extends v2.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Context f1645a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ double f1646b;
    public final /* synthetic */ DetailCreateHandlingFeeLayoutBinding c;

    public e(Context context, double d, DetailCreateHandlingFeeLayoutBinding detailCreateHandlingFeeLayoutBinding) {
        this.f1645a = context;
        this.f1646b = d;
        this.c = detailCreateHandlingFeeLayoutBinding;
    }
    public final void a(com.google.android.material.tabs.TabLayout.Tab gVar) {
        com.cxincx.jz.core.db.a.a(this.f1645a, this.f1646b, this.c);
        com.cxincx.jz.core.state.d.A(Integer.valueOf(gVar.getPosition()), "transfer_index");
    }
}
