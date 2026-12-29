package com.ledger.jz.setting.cycle;

import android.view.View;
import com.ledger.base.widget.DayPickerDialog;
import com.ledger.jz.setting.cycle.vm.FamilyCardViewModel;

/* JADX INFO: loaded from: classes3.dex */
public final class n implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2184a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ FamilyCardViewModel f2185b;
    public final /* synthetic */ FamilyCardActivity c;

    public /* synthetic */ n(FamilyCardActivity familyCardActivity, FamilyCardViewModel familyCardViewModel, int i10) {
        this.f2184a = i10;
        this.c = familyCardActivity;
        this.f2185b = familyCardViewModel;
    }
    public final void onClick(View view) {
        switch (this.f2184a) {
            case 0:
                com.ledger.jz.widget.dialog.d.k(this.c.getActivity(), com.ledger.jz.R.array.cycle_family_type, new com.ledger.jz.setting.auto.s(13, this));
                break;
            default:
                DayPickerDialog.showDialog(this.c, new com.ledger.jz.main.home.f(21, this));
                break;
        }
    }
}
