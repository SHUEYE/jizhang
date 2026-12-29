package com.haibin.calendarview;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes4.dex */
public abstract class a extends BaseView {
    public a(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }
    public int A;
    public int B;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public MonthViewPager f4055w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f4056x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f4057y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public int f4058z;
    public final void e() {
        super.e();
        int i10 = this.f4056x;
        int i11 = this.f4057y;
        int i12 = this.f4010p;
        v vVar = this.f3998a;
        this.A = a0.k(i10, i11, i12, vVar.f4091b, vVar.c);
    }

    public final void g() {
        v vVar;
        k kVar;
        int i10 = this.f4056x;
        int i11 = this.f4057y;
        this.B = a0.i(i10, i11, a0.h(i10, i11), this.f3998a.f4091b);
        int iL = a0.l(this.f4056x, this.f4057y, this.f3998a.f4091b);
        int iH = a0.h(this.f4056x, this.f4057y);
        int i12 = this.f4056x;
        int i13 = this.f4057y;
        v vVar2 = this.f3998a;
        ArrayList arrayListS = a0.s(i12, i13, vVar2.h0, vVar2.f4091b);
        this.f4009o = arrayListS;
        if (arrayListS.contains(this.f3998a.h0)) {
            this.v = this.f4009o.indexOf(this.f3998a.h0);
        } else {
            this.v = this.f4009o.indexOf(this.f3998a.f4117r0);
        }
        if (this.v > 0 && (kVar = (vVar = this.f3998a).f4109n0) != null) {
            if (((com.cxincx.jz.detail.h) kVar).b(vVar.f4117r0)) {
                this.v = -1;
            }
        }
        if (this.f3998a.c == 0) {
            this.f4058z = 6;
        } else {
            this.f4058z = ((iL + iH) + this.B) / 7;
        }
        a();
        invalidate();
    }

    /* JADX WARN: Code duplicated, block: B:21:0x004d  */
    public Calendar getIndex() {
        if (this.f4011q != 0 && this.f4010p != 0) {
            float f3 = this.f4013s;
            if (f3 > this.f3998a.f4124w) {
                int width = getWidth();
                v vVar = this.f3998a;
                if (f3 >= width - vVar.f4126x) {
                    this.f3998a.getClass();
                } else {
                    int i10 = ((int) (this.f4013s - vVar.f4124w)) / this.f4011q;
                    if (i10 >= 7) {
                        i10 = 6;
                    }
                    int i11 = ((((int) this.f4014t) / this.f4010p) * 7) + i10;
                    if (i11 >= 0 && i11 < this.f4009o.size()) {
                        return (Calendar) this.f4009o.get(i11);
                    }
                }
            } else {
                this.f3998a.getClass();
            }
        }
        return null;
    }
    public final void onMeasure(int i10, int i11) {
        if (this.f4058z != 0) {
            i11 = View.MeasureSpec.makeMeasureSpec(this.A, 1073741824);
        }
        super.onMeasure(i10, i11);
    }

    public final void setSelectedCalendar(Calendar calendar) {
        this.v = this.f4009o.indexOf(calendar);
    }
}
