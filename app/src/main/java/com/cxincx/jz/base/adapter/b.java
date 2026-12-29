package com.cxincx.jz.base.adapter;

import androidx.recyclerview.widget.RecyclerView;
import com.cxincx.base.adapter.BaseObjectRecyclerViewAdapter;
import com.cxincx.jz.setting.base.h;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public abstract class b implements com.yanzhenjie.recyclerview.touch.a {
    public final boolean a(RecyclerView.ViewHolder viewHolder, RecyclerView.ViewHolder viewHolder2) {
        if (viewHolder.getItemViewType() != viewHolder2.getItemViewType()) {
            return false;
        }
        int adapterPosition = viewHolder.getAdapterPosition() - c().getHeaderCount();
        int adapterPosition2 = viewHolder2.getAdapterPosition() - c().getHeaderCount();
        e(adapterPosition, adapterPosition2);
        c().notifyItemMoved(adapterPosition, adapterPosition2);
        return true;
    }
    public final void b(RecyclerView.ViewHolder viewHolder, int i10) {
        if (i10 == 0) {
            d(c().getData());
        }
    }

    public abstract BaseObjectRecyclerViewAdapter c();

    public abstract void d(List list);

    public void e(int i10, int i11) {
        List data = c().getData();
        long jC = ((h) data.get(i10)).c();
        ((h) data.get(i10)).e(((h) data.get(i11)).c());
        ((h) data.get(i11)).e(jC);
        Collections.swap(data, i10, i11);
    }
}
