package com.ledger.jz.widget.dialog;

import android.app.DatePickerDialog;
import com.google.android.material.datepicker.MaterialPickerOnPositiveButtonClickListener;
import java.util.Calendar;
import java.util.TimeZone;

/* JADX INFO: loaded from: classes3.dex */
public final class a implements MaterialPickerOnPositiveButtonClickListener<Long> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ DatePickerDialog.OnDateSetListener f2475a;

    public a(DatePickerDialog.OnDateSetListener onDateSetListener) {
        this.f2475a = onDateSetListener;
    }

    @Override
    public void onPositiveButtonClick(Long selection) {
        if (this.f2475a != null && selection != null) {
            Calendar cal = Calendar.getInstance(TimeZone.getTimeZone("UTC"));
            cal.setTimeInMillis(selection);
            this.f2475a.onDateSet(null, cal.get(Calendar.YEAR), cal.get(Calendar.MONTH), cal.get(Calendar.DAY_OF_MONTH));
        }
    }
}
