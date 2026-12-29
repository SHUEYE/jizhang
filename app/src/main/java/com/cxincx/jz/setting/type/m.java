package com.cxincx.jz.setting.type;

import android.view.View;

/* JADX INFO: loaded from: classes3.dex */
public final class m implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ v2.a f2387a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ TypeManageActivity.ViewHolder f2388b;

    public m(TypeManageActivity.ViewHolder viewHolder, v2.a aVar) {
        this.f2388b = viewHolder;
        this.f2387a = aVar;
    }
    public final void onClick(View view) {
        this.f2387a.l(this.f2388b.getAdapterPosition(), null);
    }
}
