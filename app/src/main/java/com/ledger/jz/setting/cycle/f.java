package com.ledger.jz.setting.cycle;

import android.view.View;
import com.ledger.jz.entity.CycleEntity;
import com.ledger.jz.setting.cycle.vm.CycleViewModel;

/* JADX INFO: loaded from: classes3.dex */
public final class f implements com.yanzhenjie.recyclerview.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ CycleActivity f2174a;

    public f(CycleActivity cycleActivity) {
        this.f2174a = cycleActivity;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v2, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public final void b(int i10, View view) {
        CycleActivity cycleActivity = this.f2174a;
        if (cycleActivity.mAdapter.isParentItem(i10) || ((CycleViewModel) cycleActivity.getViewModel()).isSortMode()) {
            return;
        }
        CycleEntity item = cycleActivity.mAdapter.getItem(i10);
        if (item.cycleType != 3) {
            com.ledger.jz.widget.dialog.d.k(cycleActivity.getActivity(), com.ledger.jz.R.array.cycle_op, new d(this, item));
        } else {
            com.ledger.jz.widget.dialog.d.k(cycleActivity.getActivity(), com.ledger.jz.R.array.cycle_op2, new e(this, item));
        }
    }
}
