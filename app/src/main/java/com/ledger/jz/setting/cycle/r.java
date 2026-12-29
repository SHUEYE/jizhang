package com.ledger.jz.setting.cycle;

import android.view.View;
import com.ledger.jz.entity.CycleEntity;
import com.ledger.jz.widget.keyboard.KeyboardDialog;
import java.util.Calendar;

/* JADX INFO: loaded from: classes3.dex */
public final class r implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2190a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ CycleEntity f2191b;
    public final /* synthetic */ InstallmentCreateActivity c;

    public /* synthetic */ r(InstallmentCreateActivity installmentCreateActivity, CycleEntity cycleEntity, int i10) {
        this.f2190a = i10;
        this.c = installmentCreateActivity;
        this.f2191b = cycleEntity;
    }
    public final void onClick(View view) {
        switch (this.f2190a) {
            case 0:
                InstallmentCreateActivity installmentCreateActivity = this.c;
                com.ledger.jz.widget.dialog.d.l(installmentCreateActivity.getActivity(), installmentCreateActivity.mHandleFeeType, new q(this));
                break;
            case 1:
                InstallmentCreateActivity installmentCreateActivity2 = this.c;
                com.ledger.jz.widget.dialog.d.l(installmentCreateActivity2.getActivity(), installmentCreateActivity2.mRecentType, new s(this));
                break;
            case 2:
                Calendar calendar = Calendar.getInstance();
                calendar.setTimeInMillis(this.f2191b.startTime);
                com.ledger.jz.widget.dialog.d.c(this.c.getActivity(), calendar, new com.ledger.jz.detail.widget.a(4, this));
                break;
            case 3:
                com.ledger.jz.widget.dialog.d.p(this.c.getActivity(), com.ledger.jz.R.string.cycle_installment_count, -1, com.ledger.jz.R.string.cycle_installment_count_hint, 3, new v(this));
                break;
            case 4:
                com.ledger.jz.widget.dialog.d.p(this.c.getActivity(), com.ledger.jz.R.string.cycle_installment_count_add, -1, com.ledger.jz.R.string.cycle_installment_count_add_hint, 3, new com.ledger.jz.main.home.f(24, this));
                break;
            default:
                InstallmentCreateActivity installmentCreateActivity3 = this.c;
                KeyboardDialog keyboardDialog = new KeyboardDialog(installmentCreateActivity3.getActivity());
                keyboardDialog.setSupportNegative(false);
                keyboardDialog.setInitValue(installmentCreateActivity3.mBinding.tvHandlingFee.getText().toString());
                keyboardDialog.setKbOnTextChangeListener(new com.ledger.jz.main.home.f(25, this));
                keyboardDialog.setKbOnConfirmListener(new w(this));
                keyboardDialog.show();
                break;
        }
    }
}
