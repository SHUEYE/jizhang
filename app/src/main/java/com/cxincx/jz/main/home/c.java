package com.cxincx.jz.main.home;

import android.content.Context;
import android.view.View;
import com.cxincx.jz.entity.BudgetItemEntity;
import com.cxincx.jz.main.budget.BudgetActivity;

/* JADX INFO: loaded from: classes3.dex */
public final class c implements com.yanzhenjie.recyclerview.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ HomeFragment f1996a;

    public c(HomeFragment homeFragment) {
        this.f1996a = homeFragment;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r5v2, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public final void b(int i10, View view) {
        HomeFragment homeFragment = this.f1996a;
        BudgetItemEntity item = homeFragment.mBudgetListAdapter.getItem(i10);
        if (item != null) {
            Context context = homeFragment.getContext();
            if (((HomeViewModel) homeFragment.getViewModel()).isHideBudgetMore()) {
                BudgetActivity.start(context);
            } else {
                com.cxincx.jz.widget.dialog.d.l(context, context.getResources().getStringArray(com.cxincx.jz.R.array.budget_op), new com.cxincx.jz.book.f(7, item));
            }
        }
    }
}
