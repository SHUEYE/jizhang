package com.haibin.calendarview;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;

/* JADX INFO: loaded from: classes4.dex */
public abstract class MonthView extends a {
    public MonthView(Context context) {
        super(context, null);
    }

    public abstract void h(Canvas canvas, Calendar calendar, int i10, int i11);

    public abstract void i(Canvas canvas, int i10, int i11);

    public abstract void j(Canvas canvas, Calendar calendar, int i10, int i11, boolean z4, boolean z7);
    public final void onClick(View view) {
        Calendar index;
        MonthViewPager monthViewPager;
        if (this.f4015u && (index = getIndex()) != null) {
            if (this.f3998a.c != 1 || index.isCurrentMonth()) {
                k kVar = this.f3998a.f4109n0;
                if (kVar != null && ((com.ledger.jz.detail.h) kVar).b(index)) {
                    this.f3998a.f4109n0.getClass();
                    return;
                }
                if (!c(index)) {
                    o oVar = this.f3998a.f4111o0;
                    return;
                }
                this.v = this.f4009o.indexOf(index);
                if (!index.isCurrentMonth() && (monthViewPager = this.f4055w) != null) {
                    int currentItem = monthViewPager.getCurrentItem();
                    this.f4055w.setCurrentItem(this.v < 7 ? currentItem - 1 : currentItem + 1);
                }
                i iVar = this.f3998a.f4113p0;
                if (iVar != null) {
                    iVar.a(index, true);
                }
                if (this.f4008n != null) {
                    if (index.isCurrentMonth()) {
                        this.f4008n.g(this.f4009o.indexOf(index));
                    } else {
                        this.f4008n.h(a0.q(index, this.f3998a.f4091b));
                    }
                }
                o oVar2 = this.f3998a.f4111o0;
                if (oVar2 != null) {
                    ((com.ledger.jz.detail.h) oVar2).c(index);
                }
            }
        }
    }
    public final void onDraw(Canvas canvas) {
        if (canvas == null || this.f4058z == 0 || this.f4009o == null || this.f4009o.isEmpty()) {
            return;
        }
        int width = getWidth();
        v vVar = this.f3998a;
        this.f4011q = ((width - vVar.f4124w) - vVar.f4126x) / 7;
        int i10 = this.f4058z * 7;
        int i11 = 0;
        for (int i12 = 0; i12 < this.f4058z; i12++) {
            for (int i13 = 0; i13 < 7; i13++) {
                if (i11 >= this.f4009o.size()) {
                    return;
                }
                Calendar calendar = (Calendar) this.f4009o.get(i11);
                int i14 = this.f3998a.c;
                if (i14 == 1) {
                    if (i11 > this.f4009o.size() - this.B) {
                        return;
                    }
                    if (!calendar.isCurrentMonth()) {
                        i11++;
                        continue;
                    }
                } else if (i14 == 2 && i11 >= i10) {
                    return;
                }
                int i15 = (this.f4011q * i13) + this.f3998a.f4124w;
                int i16 = i12 * this.f4010p;
                boolean z4 = i11 == this.v;
                boolean zHasScheme = calendar.hasScheme();
                if (zHasScheme) {
                    if (z4) {
                        i(canvas, i15, i16);
                    }
                    this.f4002h.setColor(calendar.getSchemeColor() != 0 ? calendar.getSchemeColor() : this.f3998a.O);
                    h(canvas, calendar, i15, i16);
                } else if (z4) {
                    i(canvas, i15, i16);
                }
                j(canvas, calendar, i15, i16, zHasScheme, z4);
                i11++;
            }
        }
    }
    public final boolean onLongClick(View view) {
        this.f3998a.getClass();
        return false;
    }
}
