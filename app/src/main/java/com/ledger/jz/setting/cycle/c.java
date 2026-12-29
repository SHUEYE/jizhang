package com.ledger.jz.setting.cycle;

import android.view.View;
import com.ledger.jz.entity.CycleEntity;

/* JADX INFO: loaded from: classes3.dex */
public final class c implements com.yanzhenjie.recyclerview.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ CycleActivity f2164a;

    public c(CycleActivity cycleActivity) {
        this.f2164a = cycleActivity;
    }
    public final void e(int i10, View view) {
        CycleActivity cycleActivity = this.f2164a;
        if (cycleActivity.mAdapter.isParentItem(i10)) {
            cycleActivity.mAdapter.handleOnClickParent(i10);
            return;
        }
        int parentItemPosition = cycleActivity.mAdapter.getParentItemPosition(i10);
        CycleEntity cycleEntity = (CycleEntity) cycleActivity.mAdapter.getGroupList().get(parentItemPosition).f1093a.get(cycleActivity.mAdapter.getChildItemPosition(i10));
        if (cycleEntity.disable) {
            o1.a.w(cycleActivity, 8, new a8.e(12, this, cycleEntity), null, true);
        } else {
            cycleActivity.startListActivityOrEditActivity(cycleEntity);
        }
    }
}
