package com.cxincx.jz.widget.datepicker;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import com.google.android.material.card.MaterialCardView;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public final class e extends com.cxincx.base.adapter.b {
    public final v2.a c;
    public String d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f2459e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f2460f;
    public boolean g;

    public e(Context context, ArrayList arrayList, v2.a aVar) {
        super(context, arrayList);
        this.f2460f = true;
        this.g = true;
        this.c = aVar;
    }
    public final View getView(int i10, View view, ViewGroup viewGroup) {
        d dVar;
        Context context = this.f1095a;
        if (view == null) {
            view = LayoutInflater.from(context).inflate(com.cxincx.jz.R.layout.date_picker_month_grid_item, viewGroup, false);
            dVar = new d();
            dVar.f2457a = (TextView) view.findViewById(com.cxincx.jz.R.id.tv_name);
            dVar.f2458b = (MaterialCardView) view.findViewById(com.cxincx.jz.R.id.img_selected);
            view.setTag(dVar);
        } else {
            dVar = (d) view.getTag();
        }
        String str = (String) getItem(i10);
        dVar.f2457a.setText(str);
        dVar.f2457a.setOnClickListener(new c(this, str, i10));
        if (this.f2460f && str.equals(this.d)) {
            dVar.f2457a.setTextColor(f6.e.b(context, a6.c.colorOnPrimary, ViewCompat.MEASURED_STATE_MASK));
            dVar.f2458b.setCardBackgroundColor(com.cxincx.jz.core.util.c.g(context));
            return view;
        }
        if (this.g && str.equals(this.f2459e)) {
            dVar.f2457a.setTextColor(com.cxincx.jz.core.util.c.g(context));
        } else {
            dVar.f2457a.setTextColor(com.cxincx.jz.core.util.c.d(context));
        }
        dVar.f2458b.setCardBackgroundColor(0);
        return view;
    }
}
