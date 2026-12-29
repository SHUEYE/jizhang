package com.cxincx.jz.widget.datepicker;

import android.view.View;
import java.util.Calendar;

/* JADX INFO: loaded from: classes3.dex */
public final class f implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2461a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Calendar f2462b;
    public final /* synthetic */ View c;
    public final /* synthetic */ e d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ g f2463e;

    public /* synthetic */ f(g gVar, Calendar calendar, View view, e eVar, int i10) {
        this.f2461a = i10;
        this.f2463e = gVar;
        this.f2462b = calendar;
        this.c = view;
        this.d = eVar;
    }
    public final void onClick(View view) {
        e eVar = this.d;
        View view2 = this.c;
        g gVar = this.f2463e;
        Calendar calendar = this.f2462b;
        switch (this.f2461a) {
            case 0:
                if (calendar.get(1) > 1970) {
                    calendar.add(1, -1);
                    int i10 = calendar.get(1);
                    String strValueOf = String.valueOf(i10);
                    gVar.c.setText(view2.getContext().getString(com.cxincx.jz.R.string.date_picker_item_year, strValueOf));
                    eVar.g = i10 == gVar.f2466e;
                    eVar.f2460f = strValueOf.equals(gVar.d);
                    eVar.notifyDataSetChanged();
                }
                break;
            default:
                calendar.add(1, 1);
                int i11 = calendar.get(1);
                String strValueOf2 = String.valueOf(i11);
                gVar.c.setText(view2.getContext().getString(com.cxincx.jz.R.string.date_picker_item_year, strValueOf2));
                eVar.g = i11 == gVar.f2466e;
                eVar.f2460f = strValueOf2.equals(gVar.d);
                eVar.notifyDataSetChanged();
                break;
        }
    }
}
