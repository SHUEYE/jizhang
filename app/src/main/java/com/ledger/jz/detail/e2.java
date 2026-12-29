package com.ledger.jz.detail;

import android.view.View;
import com.ledger.jz.detail.vm.PreIncomeConfirmViewModel;
import java.util.Calendar;

/* JADX INFO: loaded from: classes3.dex */
public final class e2 implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1353a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ PreIncomeConfirmViewModel f1354b;
    public final /* synthetic */ PreIncomeConfirmActivity c;

    public /* synthetic */ e2(PreIncomeConfirmActivity preIncomeConfirmActivity, PreIncomeConfirmViewModel preIncomeConfirmViewModel, int i10) {
        this.f1353a = i10;
        this.c = preIncomeConfirmActivity;
        this.f1354b = preIncomeConfirmViewModel;
    }
    public final void onClick(View view) {
        switch (this.f1353a) {
            case 0:
                Calendar calendar = Calendar.getInstance();
                calendar.setTime(this.f1354b.getDate());
                com.ledger.jz.widget.dialog.d.c(this.c.getActivity(), calendar, new v0(this, calendar, 1));
                break;
            default:
                Calendar calendar2 = Calendar.getInstance();
                calendar2.setTime(this.f1354b.getDate());
                com.ledger.jz.widget.dialog.d.r(this.c.getActivity(), calendar2, new w0(this, calendar2, 1));
                break;
        }
    }
}
