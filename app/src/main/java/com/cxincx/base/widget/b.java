package com.cxincx.base.widget;

import android.widget.CompoundButton;
import com.cxincx.jz.detail.widget.l;

/* JADX INFO: loaded from: classes3.dex */
public final class b implements CompoundButton.OnCheckedChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1114a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ v0.b f1115b;

    public b(v0.b bVar, int i10) {
        this.f1115b = bVar;
        this.f1114a = i10;
    }
    public final void onCheckedChanged(CompoundButton compoundButton, boolean z4) {
        ((l) this.f1115b.g).onClick(null, this.f1114a, z4);
    }
}
