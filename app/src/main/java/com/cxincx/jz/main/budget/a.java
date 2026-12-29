package com.cxincx.jz.main.budget;

/* JADX INFO: loaded from: classes3.dex */
public final class a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1967a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ BudgetActivity f1968b;

    public /* synthetic */ a(BudgetActivity budgetActivity, int i10) {
        this.f1967a = i10;
        this.f1968b = budgetActivity;
    }
    public final void run() {
        switch (this.f1967a) {
            case 0:
                BudgetActivity budgetActivity = this.f1968b;
                budgetActivity.startActivity(BudgetEditActivity.create(budgetActivity, -1L, 2));
                break;
            default:
                BudgetActivity budgetActivity2 = this.f1968b;
                budgetActivity2.startActivity(BudgetEditActivity.create(budgetActivity2, -1L, 1));
                break;
        }
    }
}
