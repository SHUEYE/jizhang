package com.cxincx.jz.detail;

import android.app.DatePickerDialog;
import android.view.View;
import android.widget.DatePicker;
import java.util.Calendar;

/* JADX INFO: loaded from: classes3.dex */
public final class v0 implements DatePickerDialog.OnDateSetListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1535a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Calendar f1536b;
    public final /* synthetic */ View.OnClickListener c;

    public /* synthetic */ v0(View.OnClickListener onClickListener, Calendar calendar, int i10) {
        this.f1535a = i10;
        this.c = onClickListener;
        this.f1536b = calendar;
    }
    public final void onDateSet(DatePicker datePicker, int i10, int i11, int i12) {
        switch (this.f1535a) {
            case 0:
                Calendar calendar = this.f1536b;
                calendar.set(i10, i11, i12);
                t0 t0Var = (t0) this.c;
                t0Var.f1525b.setDate(calendar.getTime());
                t0Var.c.mBinding.tvDate.setText(o1.h.v(calendar.getTimeInMillis()));
                break;
            default:
                Calendar calendar2 = this.f1536b;
                calendar2.set(i10, i11, i12);
                e2 e2Var = (e2) this.c;
                e2Var.f1354b.setDate(calendar2.getTime());
                e2Var.c.mBinding.tvDate.setText(o1.h.v(calendar2.getTimeInMillis()));
                break;
        }
    }
}
