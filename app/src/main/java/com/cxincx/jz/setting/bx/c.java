package com.cxincx.jz.setting.bx;

import android.view.View;
import com.cxincx.jz.setting.bx.vm.BxConfirmViewModel;
import java.util.Calendar;

/* JADX INFO: loaded from: classes3.dex */
public final class c implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2133a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ BxConfirmViewModel f2134b;
    public final /* synthetic */ BxConfirmActivity c;

    public /* synthetic */ c(BxConfirmActivity bxConfirmActivity, BxConfirmViewModel bxConfirmViewModel, int i10) {
        this.f2133a = i10;
        this.c = bxConfirmActivity;
        this.f2134b = bxConfirmViewModel;
    }
    public final void onClick(View view) {
        switch (this.f2133a) {
            case 0:
                Calendar calendar = Calendar.getInstance();
                calendar.setTime(this.f2134b.getDate());
                com.cxincx.jz.widget.dialog.d.c(this.c.getActivity(), calendar, new b(this, calendar));
                break;
            default:
                Calendar calendar2 = Calendar.getInstance();
                calendar2.setTime(this.f2134b.getDate());
                com.cxincx.jz.widget.dialog.d.r(this.c.getActivity(), calendar2, new d(this, calendar2));
                break;
        }
    }
}
