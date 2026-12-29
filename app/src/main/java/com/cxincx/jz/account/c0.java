package com.cxincx.jz.account;

import android.app.DatePickerDialog;
import android.widget.DatePicker;
import java.util.Calendar;

/* JADX INFO: loaded from: classes3.dex */
public final class c0 implements DatePickerDialog.OnDateSetListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b0 f1142a;

    public c0(b0 b0Var) {
        this.f1142a = b0Var;
    }
    public final void onDateSet(DatePicker datePicker, int i10, int i11, int i12) {
        Calendar calendar = Calendar.getInstance();
        calendar.set(i10, i11, i12, 0, 0, 0);
        b0 b0Var = this.f1142a;
        b0Var.f1139b.getEntity().expireDate = calendar.getTime();
        b0Var.c.updateTime();
    }
}
