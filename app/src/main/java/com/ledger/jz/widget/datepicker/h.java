package com.ledger.jz.widget.datepicker;

import java.util.Calendar;
import java.util.Date;

/* JADX INFO: loaded from: classes3.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Date f2467a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Date f2468b;
    public final boolean c;
    public final boolean d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f2469e;

    public h(Calendar calendar, boolean z4) {
        this.c = z4;
        this.d = false;
        this.f2469e = false;
        if (z4) {
            this.f2467a = com.ledger.jz.core.util.d.w(calendar, true);
            this.f2468b = com.ledger.jz.core.util.d.u(calendar, true);
        } else {
            this.f2467a = com.ledger.jz.core.util.d.o(calendar, true);
            this.f2468b = com.ledger.jz.core.util.d.l(calendar, true);
        }
    }

    public h(Date date, Date date2) {
        this.d = true;
        this.f2467a = date;
        this.f2468b = date2;
        long time = date2.getTime();
        long time2 = date.getTime();
        this.f2469e = time2 == 0;
        this.c = time - time2 > 2678400000L;
    }

    public static String a(Date date, Date date2) {
        long time = date2 == null ? 0L : date2.getTime();
        long time2 = date == null ? 0L : date.getTime();
        String strJ = o1.h.j(time, "yyyy.MM.dd");
        if (time2 == 0) {
            return androidx.appcompat.app.f.C("截止", strJ);
        }
        String strJ2 = o1.h.j(time2, "yyyy.MM.dd");
        if (strJ2.substring(0, 4).equals(strJ.substring(0, 4))) {
            strJ = strJ.substring(5);
        }
        return androidx.appcompat.app.f.n(strJ2, " - ", strJ);
    }
}
