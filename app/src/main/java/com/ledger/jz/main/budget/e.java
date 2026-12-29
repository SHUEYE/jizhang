package com.ledger.jz.main.budget;

import android.content.Intent;
import android.view.View;
import com.ledger.jz.setting.type.TypeIconActivity;
import com.ledger.jz.widget.keyboard.KeyboardDialog;
import kotlin.collections.z;

/* JADX INFO: loaded from: classes3.dex */
public final class e implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1975a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ BudgetEditActivity f1976b;

    public /* synthetic */ e(BudgetEditActivity budgetEditActivity, int i10) {
        this.f1975a = i10;
        this.f1976b = budgetEditActivity;
    }
    public final void onClick(View view) {
        switch (this.f1975a) {
            case 0:
                BudgetEditActivity budgetEditActivity = this.f1976b;
                z.h(budgetEditActivity.getActivity());
                KeyboardDialog keyboardDialog = new KeyboardDialog(budgetEditActivity.getActivity());
                keyboardDialog.setInitValue(budgetEditActivity.mBinding.tvAmountOver.getText().toString());
                keyboardDialog.setSupportNegative(true);
                keyboardDialog.setKbOnTextChangeListener(new a2.a(25, this));
                keyboardDialog.show();
                break;
            case 1:
                this.f1976b.save();
                break;
            default:
                BudgetEditActivity budgetEditActivity2 = this.f1976b;
                budgetEditActivity2.startActivityForResult(new Intent(budgetEditActivity2.getActivity(), (Class<?>) TypeIconActivity.class), 1);
                break;
        }
    }
}
