package com.cxincx.jz.detail.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import androidx.core.view.ViewCompat;
import com.cxincx.base.activity.BaseApplication;
import com.cxincx.jz.widget.AmountTextView;
import com.haibin.calendarview.Calendar;
import com.haibin.calendarview.MonthView;

/* JADX INFO: loaded from: classes3.dex */
public class DetailCalendarMonthView extends MonthView {
    public final b C;

    public DetailCalendarMonthView(Context context) {
        super(context);
        this.C = new b(context, this.f4003i, this.f4004j, this.f4001f, this.f3999b, this.f4006l, this.f4000e);
    }
    public final void b() {
        b bVar = this.C;
        bVar.getClass();
        bVar.g.setTextSize(f1.b.j(BaseApplication.f1092a, 9.0f));
        Paint.Style style = Paint.Style.STROKE;
        Paint paint = bVar.f1636b;
        paint.setStyle(style);
        paint.setStrokeWidth(f1.b.i(1.8f));
        Paint paint2 = bVar.f1641j;
        paint2.setAntiAlias(true);
        paint2.setStyle(Paint.Style.FILL);
        Paint paint3 = bVar.f1642k;
        paint3.setAntiAlias(true);
        paint3.setTextAlign(Paint.Align.CENTER);
        paint3.setTextSize(bVar.c.getTextSize());
        paint3.setTypeface(AmountTextView.getFont());
    }
    public final void h(Canvas canvas, Calendar calendar, int i10, int i11) {
    }
    public final void i(Canvas canvas, int i10, int i11) {
    }

    /* JADX WARN: Code duplicated, block: B:18:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:19:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:29:0x0182  */
    /* JADX WARN: Code duplicated, block: B:31:0x0186  */
    /* JADX WARN: Code duplicated, block: B:39:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:41:0x01d6  */
    /* JADX WARN: Code duplicated, block: B:44:0x0206  */
    /* JADX WARN: Code duplicated, block: B:45:0x020c  */
    public final void j(Canvas canvas, Calendar calendar, int i10, int i11, boolean z4, boolean z7) {
        if (canvas == null || calendar == null) {
            return;
        }
        float f10 = this.f4012r;
        int i15 = this.f4011q;
        int i16 = this.f4010p;
        float centerX = (i15 / 2.0f) + i10;
        float topY = i11;
        b bVar = this.C;
        int pad = bVar.f1639h;
        float padF = pad;
        float subTextY = f10 + topY + padF;
        Paint bgPaint = bVar.f1641j;
        int radius = bVar.f1640i;
        float radiusF = radius;
        Context context = bVar.f1635a;

        int schemeStartIdx = 0;
        boolean drewCustomBg = false;
        boolean hasSchemes = z4 && k0.a.C(calendar.getSchemes());
        if (hasSchemes && "bg".equals(calendar.getSchemes().get(0).getScheme())) {
            schemeStartIdx = 1;
            int bgColor = calendar.getSchemes().get(0).getShcemeColor();
            if (bgColor != 0) {
                bgPaint.setColor(bgColor);
                canvas.drawRoundRect(i10 + pad, i11 + pad, (i10 + i15) - pad, (i11 + i16) - pad, radiusF, radiusF, bgPaint);
                drewCustomBg = true;
            }
        }
        if (!drewCustomBg) {
            bgPaint.setColor(f6.e.b(context, a6.c.colorSurfaceContainer, ViewCompat.MEASURED_STATE_MASK));
            canvas.drawRoundRect(i10 + pad, i11 + pad, (i10 + i15) - pad, (i11 + i16) - pad, radiusF, radiusF, bgPaint);
        }

        Paint amountPaint = bVar.f1642k;
        boolean drewAmount = false;
        if (hasSchemes) {
            int size = calendar.getSchemes().size();
            int secondIdx = schemeStartIdx + 1;
            if (size == secondIdx) {
                Calendar.Scheme s1 = calendar.getSchemes().get(schemeStartIdx);
                if (s1 != null && s1.getScheme() != null) {
                    amountPaint.setColor(s1.getShcemeColor());
                    canvas.drawText(s1.getScheme(), centerX, subTextY, amountPaint);
                    drewAmount = true;
                }
            } else if (size > secondIdx) {
                Calendar.Scheme s1 = calendar.getSchemes().get(schemeStartIdx);
                Calendar.Scheme s2 = calendar.getSchemes().get(secondIdx);
                Paint.FontMetrics fontMetrics = bVar.c.getFontMetrics();
                float lineH = fontMetrics.descent - fontMetrics.ascent;
                if (s1 != null && s1.getScheme() != null) {
                    amountPaint.setColor(s1.getShcemeColor());
                    canvas.drawText(s1.getScheme(), centerX, subTextY, amountPaint);
                    drewAmount = true;
                }
                if (s2 != null && s2.getScheme() != null) {
                    amountPaint.setColor(s2.getShcemeColor());
                    canvas.drawText(s2.getScheme(), centerX, subTextY + lineH, amountPaint);
                    drewAmount = true;
                }
            }
        }

        if (z7) {
            int borderColor = (com.cxincx.jz.core.state.l.o() == 0 || !drewAmount) ? com.cxincx.jz.core.util.c.g(context) : amountPaint.getColor();
            Paint borderPaint = bVar.f1636b;
            borderPaint.setColor(borderColor);
            canvas.drawRoundRect(i10 + pad, i11 + pad, (i10 + i15) - pad, (i11 + i16) - pad, radiusF, radiusF, borderPaint);
        }

        if (z4 && calendar.getScheme() != null && !"#".equals(calendar.getScheme())) {
            Paint badgePaint = bVar.g;
            badgePaint.setColor(calendar.getSchemeColor());
            Paint.FontMetrics fm = badgePaint.getFontMetrics();
            float badgeH = fm.descent - fm.ascent;
            canvas.drawText(calendar.getScheme(), ((i10 + i15) - badgePaint.measureText(calendar.getScheme())) - padF, i11 + pad + badgeH + padF, badgePaint);
        }

        float dayY = (topY - (i16 / 5.0f)) + f10;
        String dayStr = String.valueOf(calendar.getDay());
        canvas.drawText(dayStr, centerX, dayY, calendar.isCurrentDay() ? bVar.d : bVar.f1637e);

        if (!drewAmount && com.cxincx.jz.core.state.d.f9446d0 && calendar.getLunar() != null) {
            canvas.drawText(calendar.getLunar(), centerX, subTextY, bVar.f1638f);
        }
    }
}
