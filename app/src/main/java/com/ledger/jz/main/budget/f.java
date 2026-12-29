package com.ledger.jz.main.budget;

import android.widget.CompoundButton;
import com.ledger.jz.main.budget.vm.BudgetEditViewModel;

/* JADX INFO: loaded from: classes3.dex */
public final class f implements CompoundButton.OnCheckedChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1977a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ BudgetEditActivity f1978b;

    public /* synthetic */ f(BudgetEditActivity budgetEditActivity, int i10) {
        this.f1977a = i10;
        this.f1978b = budgetEditActivity;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v3, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r1v7, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public final void onCheckedChanged(CompoundButton compoundButton, boolean z4) {
        switch (this.f1977a) {
            case 0:
                ((BudgetEditViewModel) this.f1978b.getViewModel()).getEntity().showHome = z4;
                break;
            default:
                ((BudgetEditViewModel) this.f1978b.getViewModel()).getEntity().isHide = z4;
                break;
        }
    }
}
