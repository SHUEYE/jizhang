package com.haibin.calendarview;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;

/* JADX INFO: loaded from: classes4.dex */
public abstract class WeekView extends e {
    public WeekView(Context context) {
        super(context, null);
    }

    public abstract void h(Canvas canvas, Calendar calendar, int i10);

    public abstract void i(Canvas canvas, int i10);

    public abstract void j(Canvas canvas, Calendar calendar, int i10, boolean z4, boolean z7);
    public final void onClick(View view) {
        Calendar index;
        if (this.f4015u && (index = getIndex()) != null) {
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
            i iVar = this.f3998a.f4113p0;
            if (iVar != null) {
                iVar.b(index, true);
            }
            if (this.f4008n != null) {
                this.f4008n.h(a0.q(index, this.f3998a.f4091b));
            }
            o oVar2 = this.f3998a.f4111o0;
            if (oVar2 != null) {
                ((com.ledger.jz.detail.h) oVar2).c(index);
            }
            invalidate();
        }
    }
    public final void onDraw(Canvas canvas) {
        if (this.f4009o.size() == 0) {
            return;
        }
        int width = getWidth();
        v vVar = this.f3998a;
        this.f4011q = ((width - vVar.f4124w) - vVar.f4126x) / 7;
        int i10 = 0;
        while (i10 < this.f4009o.size()) {
            int i11 = (this.f4011q * i10) + this.f3998a.f4124w;
            Calendar calendar = (Calendar) this.f4009o.get(i10);
            boolean z4 = i10 == this.v;
            boolean zHasScheme = calendar.hasScheme();
            if (zHasScheme) {
                if (z4) {
                    i(canvas, i11);
                } else if (!z4) {
                }
                this.f4002h.setColor(calendar.getSchemeColor() != 0 ? calendar.getSchemeColor() : this.f3998a.O);
                h(canvas, calendar, i11);
            } else if (z4) {
                i(canvas, i11);
            }
            Canvas canvas2 = canvas;
            j(canvas2, calendar, i11, zHasScheme, z4);
            i10++;
            canvas = canvas2;
        }
    }
    public final boolean onLongClick(View view) {
        this.f3998a.getClass();
        return false;
    }
}
