package com.haibin.calendarview;

import android.content.Context;
import android.graphics.Paint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import androidx.annotation.Nullable;
import androidx.core.internal.view.SupportMenu;
import java.util.ArrayList;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public abstract class BaseView extends View implements View.OnClickListener, View.OnLongClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public v f3998a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Paint f3999b;
    public final Paint c;
    public final Paint d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Paint f4000e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Paint f4001f;
    public final Paint g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Paint f4002h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Paint f4003i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Paint f4004j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Paint f4005k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Paint f4006l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Paint f4007m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public CalendarLayout f4008n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public ArrayList<Calendar> f4009o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f4010p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f4011q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public float f4012r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public float f4013s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public float f4014t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f4015u;
    public int v;

    public BaseView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        Paint paint = new Paint();
        this.f3999b = paint;
        Paint paint2 = new Paint();
        this.c = paint2;
        Paint paint3 = new Paint();
        this.d = paint3;
        Paint paint4 = new Paint();
        this.f4000e = paint4;
        Paint paint5 = new Paint();
        this.f4001f = paint5;
        Paint paint6 = new Paint();
        this.g = paint6;
        Paint paint7 = new Paint();
        this.f4002h = paint7;
        Paint paint8 = new Paint();
        this.f4003i = paint8;
        Paint paint9 = new Paint();
        this.f4004j = paint9;
        Paint paint10 = new Paint();
        this.f4005k = paint10;
        Paint paint11 = new Paint();
        this.f4006l = paint11;
        Paint paint12 = new Paint();
        this.f4007m = paint12;
        this.f4015u = true;
        this.v = -1;
        paint.setAntiAlias(true);
        Paint.Align align = Paint.Align.CENTER;
        paint.setTextAlign(align);
        paint.setColor(-15658735);
        paint.setFakeBoldText(true);
        paint.setTextSize(a0.d(context, 14.0f));
        paint2.setAntiAlias(true);
        paint2.setTextAlign(align);
        paint2.setColor(-1973791);
        paint2.setFakeBoldText(true);
        paint2.setTextSize(a0.d(context, 14.0f));
        paint3.setAntiAlias(true);
        paint3.setTextAlign(align);
        paint4.setAntiAlias(true);
        paint4.setTextAlign(align);
        paint5.setAntiAlias(true);
        paint5.setTextAlign(align);
        paint6.setAntiAlias(true);
        paint6.setTextAlign(align);
        paint9.setAntiAlias(true);
        Paint.Style style = Paint.Style.FILL;
        paint9.setStyle(style);
        paint9.setTextAlign(align);
        paint9.setColor(-1223853);
        paint9.setFakeBoldText(true);
        paint9.setTextSize(a0.d(context, 14.0f));
        paint10.setAntiAlias(true);
        paint10.setStyle(style);
        paint10.setTextAlign(align);
        paint10.setColor(-1223853);
        paint10.setFakeBoldText(true);
        paint10.setTextSize(a0.d(context, 14.0f));
        paint7.setAntiAlias(true);
        paint7.setStyle(style);
        paint7.setStrokeWidth(2.0f);
        paint7.setColor(-1052689);
        paint11.setAntiAlias(true);
        paint11.setTextAlign(align);
        paint11.setColor(SupportMenu.CATEGORY_MASK);
        paint11.setFakeBoldText(true);
        paint11.setTextSize(a0.d(context, 14.0f));
        paint12.setAntiAlias(true);
        paint12.setTextAlign(align);
        paint12.setColor(SupportMenu.CATEGORY_MASK);
        paint12.setFakeBoldText(true);
        paint12.setTextSize(a0.d(context, 14.0f));
        paint8.setAntiAlias(true);
        paint8.setStyle(style);
        paint8.setStrokeWidth(2.0f);
        setOnClickListener(this);
        setOnLongClickListener(this);
    }

    public final void a() {
        Map map = this.f3998a.f4107m0;
        if (map == null || map.size() == 0) {
            return;
        }
        for (Calendar calendar : this.f4009o) {
            if (this.f3998a.f4107m0.containsKey(calendar.toString())) {
                Calendar calendar2 = (Calendar) this.f3998a.f4107m0.get(calendar.toString());
                if (calendar2 != null) {
                    calendar.setScheme(TextUtils.isEmpty(calendar2.getScheme()) ? this.f3998a.V : calendar2.getScheme());
                    calendar.setSchemeColor(calendar2.getSchemeColor());
                    calendar.setSchemes(calendar2.getSchemes());
                }
            } else {
                calendar.setScheme("");
                calendar.setSchemeColor(0);
                calendar.setSchemes(null);
            }
        }
    }

    public void b() {
    }

    public final boolean c(Calendar calendar) {
        v vVar = this.f3998a;
        return vVar != null && a0.u(calendar, vVar);
    }

    public final void d() {
        Map map = this.f3998a.f4107m0;
        if (map != null && map.size() != 0) {
            a();
            invalidate();
            return;
        }
        for (Calendar calendar : this.f4009o) {
            calendar.setScheme("");
            calendar.setSchemeColor(0);
            calendar.setSchemes(null);
        }
        invalidate();
    }

    public void e() {
        this.f4010p = this.f3998a.f4096e0;
        Paint.FontMetrics fontMetrics = this.f3999b.getFontMetrics();
        this.f4012r = androidx.appcompat.app.f.B(fontMetrics.bottom, fontMetrics.top, 2.0f, (this.f4010p / 2) - fontMetrics.descent);
    }

    public final void f() {
        v vVar = this.f3998a;
        if (vVar == null) {
            return;
        }
        Paint paint = this.f4006l;
        paint.setColor(vVar.f4095e);
        Paint paint2 = this.f4007m;
        paint2.setColor(this.f3998a.f4097f);
        Paint paint3 = this.f3999b;
        paint3.setColor(this.f3998a.f4103k);
        Paint paint4 = this.c;
        paint4.setColor(this.f3998a.f4101j);
        Paint paint5 = this.d;
        paint5.setColor(this.f3998a.f4108n);
        Paint paint6 = this.f4000e;
        paint6.setColor(this.f3998a.f4106m);
        Paint paint7 = this.f4005k;
        paint7.setColor(this.f3998a.f4105l);
        Paint paint8 = this.f4001f;
        paint8.setColor(this.f3998a.f4110o);
        Paint paint9 = this.g;
        paint9.setColor(this.f3998a.f4099i);
        this.f4002h.setColor(this.f3998a.O);
        Paint paint10 = this.f4004j;
        paint10.setColor(this.f3998a.f4098h);
        paint3.setTextSize(this.f3998a.f4093c0);
        paint4.setTextSize(this.f3998a.f4093c0);
        paint.setTextSize(this.f3998a.f4093c0);
        paint10.setTextSize(this.f3998a.f4093c0);
        paint7.setTextSize(this.f3998a.f4093c0);
        paint5.setTextSize(this.f3998a.f4094d0);
        paint6.setTextSize(this.f3998a.f4094d0);
        paint2.setTextSize(this.f3998a.f4094d0);
        paint8.setTextSize(this.f3998a.f4094d0);
        paint9.setTextSize(this.f3998a.f4094d0);
        Paint paint11 = this.f4003i;
        paint11.setStyle(Paint.Style.FILL);
        paint11.setColor(this.f3998a.P);
    }

    public int getCalendarPaddingLeft() {
        v vVar = this.f3998a;
        if (vVar != null) {
            return vVar.f4124w;
        }
        return 0;
    }

    public int getCalendarPaddingRight() {
        v vVar = this.f3998a;
        if (vVar != null) {
            return vVar.f4126x;
        }
        return 0;
    }

    public int getWeekStartWith() {
        v vVar = this.f3998a;
        if (vVar != null) {
            return vVar.f4091b;
        }
        return 1;
    }
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getPointerCount() > 1) {
            return false;
        }
        int action = motionEvent.getAction();
        if (action == 0) {
            this.f4013s = motionEvent.getX();
            this.f4014t = motionEvent.getY();
            this.f4015u = true;
        } else if (action == 1) {
            this.f4013s = motionEvent.getX();
            this.f4014t = motionEvent.getY();
        } else if (action == 2 && this.f4015u) {
            this.f4015u = Math.abs(motionEvent.getY() - this.f4014t) <= 50.0f;
        }
        return super.onTouchEvent(motionEvent);
    }

    public final void setup(v vVar) {
        this.f3998a = vVar;
        vVar.getClass();
        f();
        e();
        b();
    }
}
