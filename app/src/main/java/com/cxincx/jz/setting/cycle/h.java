package com.cxincx.jz.setting.cycle;

import androidx.recyclerview.widget.RecyclerView;
import com.cxincx.jz.entity.CycleEntity;

/* JADX INFO: loaded from: classes3.dex */
public final class h implements com.yanzhenjie.recyclerview.touch.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ CycleActivity f2176a;

    public h(CycleActivity cycleActivity) {
        this.f2176a = cycleActivity;
    }
    public final void b(RecyclerView.ViewHolder viewHolder, int i10) {
        if (i10 == 0) {
            CycleActivity cycleActivity = this.f2176a;
            com.cxincx.jz.core.db.h.n(CycleEntity.class).k(cycleActivity.mAdapter.getGroupList().get(cycleActivity.mAdapter.getParentItemPosition(viewHolder.getAdapterPosition())).f1093a);
        }
    }
}
