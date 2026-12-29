package com.ledger.jz.widget.datepicker;

import android.content.Context;
import android.view.View;

/* JADX INFO: loaded from: classes3.dex */
public final class i implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2470a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ View f2471b;
    public final /* synthetic */ j c;

    public /* synthetic */ i(j jVar, View view, int i10) {
        this.f2470a = i10;
        this.c = jVar;
        this.f2471b = view;
    }
    public final void onClick(View view) {
        switch (this.f2470a) {
            case 0:
                j jVar = this.c;
                int i10 = Integer.parseInt((String) jVar.d.getItem(0));
                if (i10 > 1970) {
                    jVar.a(this.f2471b.getContext(), i10 - 1);
                }
                break;
            default:
                Context context = this.f2471b.getContext();
                j jVar2 = this.c;
                e eVar = jVar2.d;
                jVar2.a(context, Integer.parseInt((String) eVar.getItem(eVar.getCount() - 1)) + 10);
                break;
        }
    }
}
