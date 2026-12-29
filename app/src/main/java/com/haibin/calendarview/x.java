package com.haibin.calendarview;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;

/* JADX INFO: loaded from: classes4.dex */
public final class x extends WeekView {
    public final float A;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final Paint f4131w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final Paint f4132x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final float f4133y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final int f4134z;

    public x(Context context) {
        super(context);
        Paint paint = new Paint();
        this.f4131w = paint;
        Paint paint2 = new Paint();
        this.f4132x = paint2;
        paint.setTextSize(a0.d(context, 8.0f));
        paint.setColor(-1);
        paint.setAntiAlias(true);
        paint.setFakeBoldText(true);
        paint2.setAntiAlias(true);
        paint2.setStyle(Paint.Style.FILL);
        paint2.setTextAlign(Paint.Align.CENTER);
        paint2.setColor(-1223853);
        paint2.setFakeBoldText(true);
        float fD = a0.d(getContext(), 7.0f);
        this.f4133y = fD;
        this.f4134z = a0.d(getContext(), 4.0f);
        Paint.FontMetrics fontMetrics = paint2.getFontMetrics();
        this.A = androidx.appcompat.app.f.B(fontMetrics.bottom, fontMetrics.top, 2.0f, fD - fontMetrics.descent) + a0.d(getContext(), 1.0f);
    }
    public final void h(Canvas canvas, Calendar calendar, int i10) {
        Paint paint = this.f4132x;
        paint.setColor(calendar.getSchemeColor());
        int i11 = this.f4011q + i10;
        int i12 = this.f4134z;
        float f3 = this.f4133y;
        float f7 = f3 / 2.0f;
        float f10 = i12;
        canvas.drawCircle((i11 - i12) - f7, f10 + f3, f3, paint);
        String scheme = calendar.getScheme();
        float f11 = ((i10 + this.f4011q) - i12) - f7;
        String scheme2 = calendar.getScheme();
        Paint paint2 = this.f4131w;
        canvas.drawText(scheme, f11 - (paint2.measureText(scheme2) / 2.0f), f10 + this.A, paint2);
    }
    public final void i(Canvas canvas, int i10) {
        Paint paint = this.f4003i;
        paint.setStyle(Paint.Style.FILL);
        int i11 = this.f4134z;
        canvas.drawRect(i10 + i11, i11, (i10 + this.f4011q) - i11, this.f4010p - i11, paint);
    }
    public final void j(Canvas canvas, Calendar calendar, int i10, boolean z4, boolean z7) {
        int i11 = (this.f4011q / 2) + i10;
        int i12 = (-this.f4010p) / 6;
        if (z7) {
            float f3 = i11;
            canvas.drawText(String.valueOf(calendar.getDay()), f3, this.f4012r + i12, this.f4005k);
            canvas.drawText(calendar.getLunar(), f3, this.f4012r + (this.f4010p / 10), this.f4000e);
            return;
        }
        Paint paint = this.f4007m;
        Paint paint2 = this.c;
        Paint paint3 = this.f4006l;
        if (z4) {
            String strValueOf = String.valueOf(calendar.getDay());
            float f7 = i11;
            float f10 = this.f4012r + i12;
            if (calendar.isCurrentDay()) {
                paint2 = paint3;
            } else if (calendar.isCurrentMonth()) {
                paint2 = this.f4004j;
            }
            canvas.drawText(strValueOf, f7, f10, paint2);
            String lunar = calendar.getLunar();
            float f11 = this.f4012r + (this.f4010p / 10);
            if (!calendar.isCurrentDay()) {
                paint = this.g;
            }
            canvas.drawText(lunar, f7, f11, paint);
            return;
        }
        String strValueOf2 = String.valueOf(calendar.getDay());
        float f12 = i11;
        float f13 = this.f4012r + i12;
        if (calendar.isCurrentDay()) {
            paint2 = paint3;
        } else if (calendar.isCurrentMonth()) {
            paint2 = this.f3999b;
        }
        canvas.drawText(strValueOf2, f12, f13, paint2);
        String lunar2 = calendar.getLunar();
        float f14 = this.f4012r + (this.f4010p / 10);
        if (!calendar.isCurrentDay()) {
            paint = calendar.isCurrentMonth() ? this.d : this.f4001f;
        }
        canvas.drawText(lunar2, f12, f14, paint);
    }
}
