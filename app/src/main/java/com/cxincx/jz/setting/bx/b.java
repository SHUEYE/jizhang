package com.cxincx.jz.setting.bx;

import android.app.DatePickerDialog;
import android.widget.DatePicker;
import java.util.Calendar;
import o1.h;

/* JADX INFO: loaded from: classes3.dex */
public final class b implements DatePickerDialog.OnDateSetListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Calendar f2131a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ c f2132b;

    public b(c cVar, Calendar calendar) {
        this.f2132b = cVar;
        this.f2131a = calendar;
    }
    public final void onDateSet(DatePicker datePicker, int i10, int i11, int i12) {
        Calendar calendar = this.f2131a;
        calendar.set(i10, i11, i12);
        c cVar = this.f2132b;
        cVar.f2134b.setDate(calendar.getTime());
        cVar.c.mBinding.tvDate.setText(h.v(calendar.getTimeInMillis()));
    }
}
