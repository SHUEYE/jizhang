package com.ledger.jz.setting.bx;

import android.app.TimePickerDialog;
import android.widget.TimePicker;
import java.util.Calendar;
import o1.h;

/* JADX INFO: loaded from: classes3.dex */
public final class d implements TimePickerDialog.OnTimeSetListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Calendar f2135a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ c f2136b;

    public d(c cVar, Calendar calendar) {
        this.f2136b = cVar;
        this.f2135a = calendar;
    }
    public final void onTimeSet(TimePicker timePicker, int i10, int i11) {
        Calendar calendar = this.f2135a;
        calendar.set(11, i10);
        calendar.set(12, i11);
        c cVar = this.f2136b;
        cVar.f2134b.setDate(calendar.getTime());
        cVar.c.mBinding.tvTime.setText(h.n(calendar.getTimeInMillis()));
    }
}
