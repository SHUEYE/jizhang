package com.cxincx.jz.setting.cycle;

import androidx.recyclerview.widget.RecyclerView;
import com.cxincx.jz.entity.CycleEntity;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class g implements com.yanzhenjie.recyclerview.touch.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ CycleActivity f2175a;

    public g(CycleActivity cycleActivity) {
        this.f2175a = cycleActivity;
    }
    public final boolean a(RecyclerView.ViewHolder viewHolder, RecyclerView.ViewHolder viewHolder2) {
        int adapterPosition = viewHolder.getAdapterPosition();
        int adapterPosition2 = viewHolder2.getAdapterPosition();
        CycleActivity cycleActivity = this.f2175a;
        int parentItemPosition = cycleActivity.mAdapter.getParentItemPosition(adapterPosition);
        int childItemPosition = cycleActivity.mAdapter.getChildItemPosition(adapterPosition);
        int parentItemPosition2 = cycleActivity.mAdapter.getParentItemPosition(adapterPosition2);
        int childItemPosition2 = cycleActivity.mAdapter.getChildItemPosition(adapterPosition2);
        if (parentItemPosition < 0 || childItemPosition < 0 || childItemPosition2 < 0 || parentItemPosition != parentItemPosition2) {
            return false;
        }
        List list = cycleActivity.mAdapter.getGroupList().get(parentItemPosition).f1093a;
        long j3 = ((CycleEntity) list.get(childItemPosition)).order;
        ((CycleEntity) list.get(childItemPosition)).order = ((CycleEntity) list.get(childItemPosition2)).order;
        ((CycleEntity) list.get(childItemPosition2)).order = j3;
        Collections.swap(list, childItemPosition, childItemPosition2);
        cycleActivity.mAdapter.notifyItemMoved(adapterPosition, adapterPosition2);
        cycleActivity.mAdapter.notifyItemChanged(adapterPosition);
        cycleActivity.mAdapter.notifyItemChanged(adapterPosition2);
        return true;
    }
    public final void b(RecyclerView.ViewHolder viewHolder) {
    }
}
