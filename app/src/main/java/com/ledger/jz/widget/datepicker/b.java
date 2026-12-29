package com.ledger.jz.widget.datepicker;

import android.os.Bundle;
import com.ledger.jz.base.XXBaseActivity;
import com.ledger.jz.databinding.DatePickerCustomFragmentBinding;
import com.ledger.jz.setting.cycle.m;
import java.util.Calendar;
import java.util.Date;

/* JADX INFO: loaded from: classes3.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final DetailDatePickerDialog f2451a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Bundle f2452b;
    public final XXBaseActivity c;
    public DatePickerCustomFragmentBinding d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Date f2453e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Date f2454f;

    public b(DetailDatePickerDialog detailDatePickerDialog, XXBaseActivity xXBaseActivity, Bundle bundle) {
        this.f2452b = bundle;
        this.c = xXBaseActivity;
        this.f2451a = detailDatePickerDialog;
    }

    public static void a(b bVar, int i10) {
        Date date;
        bVar.f2451a.dismiss();
        Calendar calendarP = m.p(new Date(), Boolean.FALSE);
        Date time = calendarP.getTime();
        if (i10 != -1) {
            if (i10 == 365) {
                calendarP.add(1, -1);
            } else if (i10 == 90) {
                calendarP.add(2, -3);
            } else if (i10 == 180) {
                calendarP.add(2, -6);
            } else {
                calendarP.add(5, (-i10) + 1);
            }
            date = m.o(calendarP.getTime());
        } else {
            date = new Date(0L);
        }
        da.e.b().e(new h(date, time));
    }
}
