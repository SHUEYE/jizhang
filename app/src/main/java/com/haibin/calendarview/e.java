package com.haibin.calendarview;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes4.dex */
public abstract class e extends BaseView {
    public e(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }
    public final void g(Calendar calendar, boolean z4) {
        ArrayList arrayList;
        if (this.f4008n == null || this.f3998a.f4113p0 == null || (arrayList = this.f4009o) == null || arrayList.size() == 0) {
            return;
        }
        int iR = a0.r(calendar.getYear(), calendar.getMonth(), calendar.getDay(), this.f3998a.f4091b);
        if (this.f4009o.contains(this.f3998a.h0)) {
            v vVar = this.f3998a;
            Calendar calendar2 = vVar.h0;
            iR = a0.r(calendar2.getYear(), calendar2.getMonth(), calendar2.getDay(), vVar.f4091b);
        }
        Calendar calendar3 = (Calendar) this.f4009o.get(iR);
        v vVar2 = this.f3998a;
        if (vVar2.d != 0) {
            if (this.f4009o.contains(vVar2.f4117r0)) {
                calendar3 = this.f3998a.f4117r0;
            } else {
                this.v = -1;
            }
        }
        if (!c(calendar3)) {
            java.util.Calendar calendar4 = java.util.Calendar.getInstance();
            v vVar3 = this.f3998a;
            calendar4.set(vVar3.W, vVar3.Y - 1, vVar3.f4090a0);
            long timeInMillis = calendar4.getTimeInMillis();
            calendar4.set(calendar3.getYear(), calendar3.getMonth() - 1, calendar3.getDay());
            boolean z7 = calendar4.getTimeInMillis() < timeInMillis;
            iR = 0;
            while (true) {
                if (iR >= this.f4009o.size()) {
                    if (!z7) {
                        iR = 0;
                        break;
                    } else {
                        iR = 6;
                        break;
                    }
                }
                boolean zC = c((Calendar) this.f4009o.get(iR));
                if (!z7 || !zC) {
                    if (!z7 && !zC) {
                        iR--;
                        break;
                    }
                    iR++;
                } else {
                    break;
                }
            }
            calendar3 = (Calendar) this.f4009o.get(iR);
        }
        calendar3.setCurrentDay(calendar3.equals(this.f3998a.h0));
        this.f3998a.f4113p0.b(calendar3, false);
        this.f4008n.h(a0.q(calendar3, this.f3998a.f4091b));
        v vVar4 = this.f3998a;
        o oVar = vVar4.f4111o0;
        if (oVar != null && z4 && vVar4.d == 0) {
            ((com.ledger.jz.detail.h) oVar).c(calendar3);
        }
        this.f4008n.f();
        v vVar5 = this.f3998a;
        if (vVar5.d == 0) {
            this.v = iR;
        }
        if (vVar5.f4119s0 != null && calendar.getYear() != this.f3998a.f4119s0.getYear()) {
            this.f3998a.getClass();
        }
        this.f3998a.f4119s0 = calendar3;
        invalidate();
    }

    public Calendar getIndex() {
        float f3 = this.f4013s;
        if (f3 > this.f3998a.f4124w) {
            int width = getWidth();
            v vVar = this.f3998a;
            if (f3 < width - vVar.f4126x) {
                int i10 = ((int) (this.f4013s - vVar.f4124w)) / this.f4011q;
                if (i10 >= 7) {
                    i10 = 6;
                }
                int i11 = ((((int) this.f4014t) / this.f4010p) * 7) + i10;
                if (i11 < 0 || i11 >= this.f4009o.size()) {
                    return null;
                }
                return (Calendar) this.f4009o.get(i11);
            }
        }
        this.f3998a.getClass();
        return null;
    }
    public final void onMeasure(int i10, int i11) {
        super.onMeasure(i10, View.MeasureSpec.makeMeasureSpec(this.f4010p, 1073741824));
    }

    public final void setSelectedCalendar(Calendar calendar) {
        v vVar = this.f3998a;
        if (vVar.d != 1 || calendar.equals(vVar.f4117r0)) {
            this.v = this.f4009o.indexOf(calendar);
        }
    }

    public final void setup(Calendar calendar) {
        v vVar = this.f3998a;
        int i10 = vVar.f4091b;
        this.f4009o = a0.t(calendar, vVar);
        a();
        invalidate();
    }
}
