package com.ledger.jz.widget.datepicker;

import android.view.View;
import com.ledger.jz.setting.cycle.m;
import com.ledger.jz.setting.export.p;
import com.hjq.toast.Toaster;
import java.util.Calendar;
import java.util.Date;

/* JADX INFO: loaded from: classes3.dex */
public final class a implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2449a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ b f2450b;

    public /* synthetic */ a(b bVar, int i10) {
        this.f2449a = i10;
        this.f2450b = bVar;
    }
    public final void onClick(View view) {
        switch (this.f2449a) {
            case 0:
                b bVar = this.f2450b;
                com.ledger.jz.widget.dialog.d.d(bVar.c, com.ledger.jz.R.string.date_picker_date_end, bVar.f2454f, new p(8, this));
                break;
            case 1:
                b bVar2 = this.f2450b;
                if (bVar2.f2453e == null && bVar2.f2454f == null) {
                    Toaster.show(com.ledger.jz.R.string.date_picker_date_tip);
                } else {
                    o1.a.w(bVar2.c, 34, new com.ledger.jz.setting.recycle.j(1, this), null, true);
                }
                break;
            case 2:
                b.a(this.f2450b, 1);
                break;
            case 3:
                b.a(this.f2450b, 7);
                break;
            case 4:
                b.a(this.f2450b, 30);
                break;
            case 5:
                b.a(this.f2450b, 90);
                break;
            case 6:
                b.a(this.f2450b, 180);
                break;
            case 7:
                b.a(this.f2450b, 365);
                break;
            case 8:
                b bVar3 = this.f2450b;
                o1.a.w(bVar3.c, 34, new com.ledger.jz.setting.recycle.j(2, this), null, true);
                break;
            case 9:
                this.f2450b.f2451a.dismiss();
                Date date = new Date();
                da.e eVarB = da.e.b();
                Date dateT = m.t(date);
                Calendar calendar = Calendar.getInstance();
                calendar.setTime(m.t(date));
                calendar.add(7, 6);
                eVarB.e(new h(dateT, m.n(calendar.getTime())));
                break;
            default:
                b bVar4 = this.f2450b;
                com.ledger.jz.widget.dialog.d.d(bVar4.c, com.ledger.jz.R.string.date_picker_date_start, bVar4.f2453e, new p(9, this));
                break;
        }
    }
}
