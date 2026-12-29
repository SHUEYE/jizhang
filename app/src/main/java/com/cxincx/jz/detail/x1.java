package com.cxincx.jz.detail;

import androidx.recyclerview.widget.RecyclerView;
import com.cxincx.jz.entity.TemplateEntity;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class x1 implements com.yanzhenjie.recyclerview.touch.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ DetailTemplateFragment f1678a;

    public x1(DetailTemplateFragment detailTemplateFragment) {
        this.f1678a = detailTemplateFragment;
    }
    public final boolean a(RecyclerView.ViewHolder viewHolder, RecyclerView.ViewHolder viewHolder2) {
        if (viewHolder.getItemViewType() != viewHolder2.getItemViewType()) {
            return false;
        }
        int adapterPosition = viewHolder.getAdapterPosition();
        int adapterPosition2 = viewHolder2.getAdapterPosition();
        DetailTemplateFragment detailTemplateFragment = this.f1678a;
        List<TemplateEntity> data = detailTemplateFragment.mAdapter.getData();
        long j3 = data.get(adapterPosition).order;
        data.get(adapterPosition).order = data.get(adapterPosition2).order;
        data.get(adapterPosition2).order = j3;
        Collections.swap(data, adapterPosition, adapterPosition2);
        detailTemplateFragment.mAdapter.notifyItemMoved(adapterPosition, adapterPosition2);
        detailTemplateFragment.mAdapter.notifyItemChanged(adapterPosition);
        detailTemplateFragment.mAdapter.notifyItemChanged(adapterPosition2);
        return true;
    }
    public final void b(RecyclerView.ViewHolder viewHolder) {
    }
}
