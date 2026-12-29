package com.haibin.calendarview;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;

/* JADX INFO: loaded from: classes4.dex */
public final class y extends YearView {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final int f4135t;

    public y(Context context) {
        super(context);
        this.f4135t = a0.d(context, 3.0f);
    }
    public final void b(Canvas canvas, int i10, int i11, int i12) {
        canvas.drawText(getContext().getResources().getStringArray(b0.month_string_array)[i10 - 1], ((this.f4047l / 2) + i11) - this.f4135t, i12 + this.f4049n, this.f4043h);
    }
    public final void c(Canvas canvas, Calendar calendar, int i10, int i11, boolean z4, boolean z7) {
        float f3 = this.f4048m + i11;
        int i12 = (this.f4047l / 2) + i10;
        Paint paint = this.f4041e;
        if (z7) {
            String strValueOf = String.valueOf(calendar.getDay());
            float f7 = i12;
            if (!z4) {
                paint = this.f4042f;
            }
            canvas.drawText(strValueOf, f7, f3, paint);
            return;
        }
        Paint paint2 = this.c;
        Paint paint3 = this.g;
        if (z4) {
            String strValueOf2 = String.valueOf(calendar.getDay());
            float f10 = i12;
            if (calendar.isCurrentDay()) {
                paint = paint3;
            } else if (!calendar.isCurrentMonth()) {
                paint = paint2;
            }
            canvas.drawText(strValueOf2, f10, f3, paint);
            return;
        }
        String strValueOf3 = String.valueOf(calendar.getDay());
        float f11 = i12;
        if (calendar.isCurrentDay()) {
            paint2 = paint3;
        } else if (calendar.isCurrentMonth()) {
            paint2 = this.f4040b;
        }
        canvas.drawText(strValueOf3, f11, f3, paint2);
    }
    public final void d(Canvas canvas, int i10, int i11, int i12, int i13) {
        canvas.drawText(getContext().getResources().getStringArray(b0.year_view_week_string_array)[i10], (i13 / 2) + i11, i12 + this.f4050o, this.f4044i);
    }
}
