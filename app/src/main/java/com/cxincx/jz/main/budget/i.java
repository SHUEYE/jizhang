package com.cxincx.jz.main.budget;

import androidx.recyclerview.widget.RecyclerView;
import com.cxincx.jz.entity.BudgetItemEntity;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class i implements com.yanzhenjie.recyclerview.touch.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ BudgetFragment f1982a;

    public i(BudgetFragment budgetFragment) {
        this.f1982a = budgetFragment;
    }
    public final boolean a(RecyclerView.ViewHolder viewHolder, RecyclerView.ViewHolder viewHolder2) {
        BudgetFragment budgetFragment = this.f1982a;
        int position = budgetFragment.mBinding.rvList.getPosition(viewHolder.getAdapterPosition());
        int position2 = budgetFragment.mBinding.rvList.getPosition(viewHolder2.getAdapterPosition());
        int parentItemPosition = budgetFragment.mAdapter.getParentItemPosition(position);
        int childItemPosition = budgetFragment.mAdapter.getChildItemPosition(position);
        int parentItemPosition2 = budgetFragment.mAdapter.getParentItemPosition(position2);
        int childItemPosition2 = budgetFragment.mAdapter.getChildItemPosition(position2);
        if (parentItemPosition < 0 || childItemPosition < 0 || childItemPosition2 < 0 || parentItemPosition != parentItemPosition2) {
            return false;
        }
        List list = budgetFragment.mAdapter.getGroupList().get(parentItemPosition).f1093a;
        long j3 = ((BudgetItemEntity) list.get(childItemPosition)).order;
        ((BudgetItemEntity) list.get(childItemPosition)).order = ((BudgetItemEntity) list.get(childItemPosition2)).order;
        ((BudgetItemEntity) list.get(childItemPosition2)).order = j3;
        Collections.swap(list, childItemPosition, childItemPosition2);
        budgetFragment.mAdapter.notifyItemMoved(position, position2);
        budgetFragment.mAdapter.notifyItemChanged(position);
        budgetFragment.mAdapter.notifyItemChanged(position2);
        return true;
    }
    public final void b(RecyclerView.ViewHolder viewHolder, int i10) {
        if (i10 == 0) {
            BudgetFragment budgetFragment = this.f1982a;
            com.cxincx.jz.core.db.h.n(BudgetItemEntity.class).k(budgetFragment.mAdapter.getGroupList().get(budgetFragment.mAdapter.getParentItemPosition(budgetFragment.mBinding.rvList.getPosition(viewHolder.getAdapterPosition()))).f1093a);
            da.e eVarB = da.e.b();
            r3.a aVar = new r3.a();
            aVar.f8859a = true;
            eVarB.e(aVar);
        }
    }
}
