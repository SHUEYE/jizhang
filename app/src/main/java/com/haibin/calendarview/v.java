package com.haibin.calendarview;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class v {
    public int A;
    public int B;
    public int C;
    public int D;
    public int E;
    public int F;
    public int G;
    public int H;
    public int I;
    public int J;
    public int K;
    public int L;
    public int M;
    public int N;
    public int O;
    public int P;
    public Class Q;
    public Class R;
    public String S;
    public Class T;
    public Class U;
    public String V;
    public int W;
    public int X;
    public int Y;
    public int Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f4089a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public int f4090a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f4091b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public int f4092b0;
    public int c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public int f4093c0;
    public int d;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public int f4094d0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f4095e;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public int f4096e0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f4097f;
    public boolean f0;
    public int g;
    public int g0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f4098h;
    public Calendar h0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f4099i;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public boolean f4100i0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f4101j;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public boolean f4102j0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f4103k;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public boolean f4104k0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f4105l;
    public int l0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f4106m;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public Map f4107m0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f4108n;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public k f4109n0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f4110o;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public o f4111o0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f4112p;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public i f4113p0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f4114q;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public q f4115q0;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f4116r;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public Calendar f4117r0;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f4118s;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public Calendar f4119s0;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f4120t;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    public HashMap f4121t0;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f4122u;
    public int u0;
    public int v;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    public Calendar f4123v0;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f4124w;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    public Calendar f4125w0;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f4126x;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    public int f4127x0;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f4128y;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    public int f4129y0;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public int f4130z;

    public final void a(ArrayList arrayList) {
        Map map = this.f4107m0;
        if (map == null || map.size() == 0) {
            return;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Calendar calendar = (Calendar) it.next();
            if (this.f4107m0.containsKey(calendar.toString())) {
                Calendar calendar2 = (Calendar) this.f4107m0.get(calendar.toString());
                if (calendar2 != null) {
                    calendar.setScheme(TextUtils.isEmpty(calendar2.getScheme()) ? this.V : calendar2.getScheme());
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

    public final Calendar b() {
        Calendar calendar = new Calendar();
        calendar.setYear(this.h0.getYear());
        calendar.setWeek(this.h0.getWeek());
        calendar.setMonth(this.h0.getMonth());
        calendar.setDay(this.h0.getDay());
        calendar.setCurrentDay(true);
        z.f(calendar);
        return calendar;
    }

    public final Calendar c() {
        Calendar calendar = new Calendar();
        calendar.setYear(this.X);
        calendar.setMonth(this.Z);
        calendar.setDay(this.f4092b0);
        calendar.setCurrentDay(calendar.equals(this.h0));
        z.f(calendar);
        return calendar;
    }

    public final Calendar d() {
        Calendar calendar = new Calendar();
        calendar.setYear(this.W);
        calendar.setMonth(this.Y);
        calendar.setDay(this.f4090a0);
        calendar.setCurrentDay(calendar.equals(this.h0));
        z.f(calendar);
        return calendar;
    }

    public final void e() {
        Map map = this.f4107m0;
        if (map == null || map.size() <= 0) {
            this.f4117r0.clearScheme();
            return;
        }
        String string = this.f4117r0.toString();
        if (this.f4107m0.containsKey(string)) {
            this.f4117r0.mergeScheme((Calendar) this.f4107m0.get(string), this.V);
        }
    }
}
