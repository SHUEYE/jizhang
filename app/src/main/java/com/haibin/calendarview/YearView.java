package com.haibin.calendarview;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.Nullable;
import androidx.core.internal.view.SupportMenu;
import com.umeng.commonsdk.statistics.SdkVersion;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes4.dex */
public abstract class YearView extends View {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public v f4039a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Paint f4040b;
    public final Paint c;
    public final Paint d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Paint f4041e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Paint f4042f;
    public final Paint g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Paint f4043h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Paint f4044i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public ArrayList f4045j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f4046k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f4047l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f4048m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public float f4049n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public float f4050o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f4051p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f4052q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f4053r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f4054s;

    public YearView(Context context) {
        this(context, null);
    }

    public YearView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        Paint paint = new Paint();
        this.f4040b = paint;
        Paint paint2 = new Paint();
        this.c = paint2;
        Paint paint3 = new Paint();
        Paint paint4 = new Paint();
        Paint paint5 = new Paint();
        Paint paint6 = new Paint();
        Paint paint7 = new Paint();
        this.d = paint7;
        Paint paint8 = new Paint();
        Paint paint9 = new Paint();
        this.f4041e = paint9;
        Paint paint10 = new Paint();
        this.f4042f = paint10;
        Paint paint11 = new Paint();
        this.g = paint11;
        Paint paint12 = new Paint();
        Paint paint13 = new Paint();
        this.f4043h = paint13;
        Paint paint14 = new Paint();
        this.f4044i = paint14;
        paint.setAntiAlias(true);
        Paint.Align align = Paint.Align.CENTER;
        paint.setTextAlign(align);
        paint.setColor(-15658735);
        paint.setFakeBoldText(true);
        paint2.setAntiAlias(true);
        paint2.setTextAlign(align);
        paint2.setColor(-1973791);
        paint2.setFakeBoldText(true);
        paint3.setAntiAlias(true);
        paint3.setTextAlign(align);
        paint4.setAntiAlias(true);
        paint4.setTextAlign(align);
        paint5.setAntiAlias(true);
        paint5.setTextAlign(align);
        paint13.setAntiAlias(true);
        paint13.setFakeBoldText(true);
        paint14.setAntiAlias(true);
        paint14.setFakeBoldText(true);
        paint14.setTextAlign(align);
        paint6.setAntiAlias(true);
        paint6.setTextAlign(align);
        paint9.setAntiAlias(true);
        Paint.Style style = Paint.Style.FILL;
        paint9.setStyle(style);
        paint9.setTextAlign(align);
        paint9.setColor(-1223853);
        paint9.setFakeBoldText(true);
        paint10.setAntiAlias(true);
        paint10.setStyle(style);
        paint10.setTextAlign(align);
        paint10.setColor(-1223853);
        paint10.setFakeBoldText(true);
        paint7.setAntiAlias(true);
        paint7.setStyle(style);
        paint7.setStrokeWidth(2.0f);
        paint7.setColor(-1052689);
        paint11.setAntiAlias(true);
        paint11.setTextAlign(align);
        paint11.setColor(SupportMenu.CATEGORY_MASK);
        paint11.setFakeBoldText(true);
        paint12.setAntiAlias(true);
        paint12.setTextAlign(align);
        paint12.setColor(SupportMenu.CATEGORY_MASK);
        paint12.setFakeBoldText(true);
        paint8.setAntiAlias(true);
        paint8.setStyle(style);
        paint8.setStrokeWidth(2.0f);
    }

    private int getMonthViewTop() {
        v vVar = this.f4039a;
        return vVar.f4120t + vVar.B + vVar.f4122u + vVar.C;
    }

    public final void a(int i10, int i11) {
        Rect rect = new Rect();
        Paint paint = this.f4040b;
        paint.getTextBounds(SdkVersion.MINI_VERSION, 0, 1, rect);
        int iHeight = (rect.height() * 12) + getMonthViewTop();
        if (i11 < iHeight) {
            i11 = iHeight;
        }
        getLayoutParams().width = i10;
        getLayoutParams().height = i11;
        this.f4046k = (i11 - getMonthViewTop()) / 6;
        Paint.FontMetrics fontMetrics = paint.getFontMetrics();
        this.f4048m = androidx.appcompat.app.f.B(fontMetrics.bottom, fontMetrics.top, 2.0f, (this.f4046k / 2) - fontMetrics.descent);
        Paint.FontMetrics fontMetrics2 = this.f4043h.getFontMetrics();
        this.f4049n = androidx.appcompat.app.f.B(fontMetrics2.bottom, fontMetrics2.top, 2.0f, (this.f4039a.B / 2) - fontMetrics2.descent);
        Paint.FontMetrics fontMetrics3 = this.f4044i.getFontMetrics();
        this.f4050o = androidx.appcompat.app.f.B(fontMetrics3.bottom, fontMetrics3.top, 2.0f, (this.f4039a.C / 2) - fontMetrics3.descent);
        invalidate();
    }

    public abstract void b(Canvas canvas, int i10, int i11, int i12);

    public abstract void c(Canvas canvas, Calendar calendar, int i10, int i11, boolean z4, boolean z7);

    public abstract void d(Canvas canvas, int i10, int i11, int i12, int i13);

    public final void e() {
        v vVar = this.f4039a;
        if (vVar == null) {
            return;
        }
        Paint paint = this.f4040b;
        paint.setTextSize(vVar.f4130z);
        Paint paint2 = this.f4041e;
        paint2.setTextSize(this.f4039a.f4130z);
        Paint paint3 = this.c;
        paint3.setTextSize(this.f4039a.f4130z);
        Paint paint4 = this.g;
        paint4.setTextSize(this.f4039a.f4130z);
        Paint paint5 = this.f4042f;
        paint5.setTextSize(this.f4039a.f4130z);
        paint2.setColor(this.f4039a.F);
        paint.setColor(this.f4039a.E);
        paint3.setColor(this.f4039a.E);
        paint4.setColor(this.f4039a.H);
        paint5.setColor(this.f4039a.G);
        Paint paint6 = this.f4043h;
        paint6.setTextSize(this.f4039a.f4128y);
        paint6.setColor(this.f4039a.D);
        Paint paint7 = this.f4044i;
        paint7.setColor(this.f4039a.I);
        paint7.setTextSize(this.f4039a.A);
    }
    public final void onDraw(Canvas canvas) {
        int width = getWidth();
        v vVar = this.f4039a;
        int i10 = vVar.f4116r;
        this.f4047l = ((width - i10) - vVar.f4118s) / 7;
        int i11 = this.f4052q;
        getWidth();
        int i12 = this.f4039a.f4118s;
        b(canvas, i11, i10, vVar.f4120t);
        v vVar2 = this.f4039a;
        if (vVar2.C > 0) {
            int i13 = vVar2.f4091b;
            if (i13 > 0) {
                i13--;
            }
            int width2 = getWidth();
            v vVar3 = this.f4039a;
            int i14 = ((width2 - vVar3.f4116r) - vVar3.f4118s) / 7;
            int i15 = i13;
            for (int i16 = 0; i16 < 7; i16++) {
                v vVar4 = this.f4039a;
                d(canvas, i15, vVar4.f4116r + (i16 * i14), vVar4.B + vVar4.f4120t + vVar4.f4122u, i14);
                i15++;
                if (i15 >= 7) {
                    i15 = 0;
                }
            }
        }
        int i17 = 0;
        int i18 = 0;
        while (i18 < this.f4054s) {
            int i19 = i17;
            for (int i20 = 0; i20 < 7; i20++) {
                Calendar calendar = (Calendar) this.f4045j.get(i19);
                if (i19 > this.f4045j.size() - this.f4053r) {
                    return;
                }
                if (calendar.isCurrentMonth()) {
                    int i21 = this.f4039a.f4116r + (this.f4047l * i20);
                    int monthViewTop = getMonthViewTop() + (this.f4046k * i18);
                    boolean zEquals = calendar.equals(this.f4039a.f4117r0);
                    boolean zHasScheme = calendar.hasScheme();
                    if (zHasScheme && !zEquals) {
                        this.d.setColor(calendar.getSchemeColor() != 0 ? calendar.getSchemeColor() : this.f4039a.O);
                    }
                    c(canvas, calendar, i21, monthViewTop, zHasScheme, zEquals);
                }
                i19++;
            }
            i18++;
            i17 = i19;
        }
    }

    public final void setup(v vVar) {
        this.f4039a = vVar;
        e();
    }
}
