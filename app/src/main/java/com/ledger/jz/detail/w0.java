package com.ledger.jz.detail;

import android.app.TimePickerDialog;
import android.view.View;
import android.widget.TimePicker;
import java.util.Calendar;

/* JADX INFO: loaded from: classes3.dex */
public final class w0 implements TimePickerDialog.OnTimeSetListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1609a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Calendar f1610b;
    public final /* synthetic */ View.OnClickListener c;

    public /* synthetic */ w0(View.OnClickListener onClickListener, Calendar calendar, int i10) {
        this.f1609a = i10;
        this.c = onClickListener;
        this.f1610b = calendar;
    }
    public final void onTimeSet(TimePicker timePicker, int i10, int i11) {
        switch (this.f1609a) {
            case 0:
                Calendar calendar = this.f1610b;
                calendar.set(11, i10);
                calendar.set(12, i11);
                t0 t0Var = (t0) this.c;
                t0Var.f1525b.setDate(calendar.getTime());
                t0Var.c.mBinding.tvTime.setText(o1.h.n(calendar.getTimeInMillis()));
                break;
            default:
                Calendar calendar2 = this.f1610b;
                calendar2.set(11, i10);
                calendar2.set(12, i11);
                e2 e2Var = (e2) this.c;
                e2Var.f1354b.setDate(calendar2.getTime());
                e2Var.c.mBinding.tvTime.setText(o1.h.n(calendar2.getTimeInMillis()));
                break;
        }
    }
}
