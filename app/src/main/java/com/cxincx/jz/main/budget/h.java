package com.cxincx.jz.main.budget;

import android.view.View;
import com.cxincx.jz.entity.BudgetItemEntity;
import kotlin.collections.z;

/* JADX INFO: loaded from: classes3.dex */
public final class h implements com.yanzhenjie.recyclerview.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ BudgetFragment f1981a;

    public h(BudgetFragment budgetFragment) {
        this.f1981a = budgetFragment;
    }
    public final void e(int i10, View view) {
        BudgetFragment budgetFragment = this.f1981a;
        if (budgetFragment.mAdapter.isParentItem(i10)) {
            budgetFragment.mAdapter.handleOnClickParent(i10);
            return;
        }
        int parentItemPosition = budgetFragment.mAdapter.getParentItemPosition(i10);
        z.l(budgetFragment.getXxActivity(), (BudgetItemEntity) budgetFragment.mAdapter.getGroup(parentItemPosition).f1093a.get(budgetFragment.mAdapter.getChildItemPosition(i10)));
    }
}
