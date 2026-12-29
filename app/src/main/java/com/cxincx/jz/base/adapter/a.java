package com.cxincx.jz.base.adapter;

import androidx.recyclerview.widget.RecyclerView;
import com.cxincx.jz.account.adapter.AccountExpandListAdapter;
import com.cxincx.jz.setting.base.h;
import com.yanzhenjie.recyclerview.SwipeRecyclerView;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public abstract class a implements com.yanzhenjie.recyclerview.touch.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SwipeRecyclerView f1242a;

    public a(SwipeRecyclerView swipeRecyclerView) {
        this.f1242a = swipeRecyclerView;
    }
    public final boolean a(RecyclerView.ViewHolder viewHolder, RecyclerView.ViewHolder viewHolder2) {
        int adapterPosition = viewHolder.getAdapterPosition();
        SwipeRecyclerView swipeRecyclerView = this.f1242a;
        int position = swipeRecyclerView.getPosition(adapterPosition);
        int position2 = swipeRecyclerView.getPosition(viewHolder2.getAdapterPosition());
        AccountExpandListAdapter accountExpandListAdapterC = c();
        int parentItemPosition = accountExpandListAdapterC.getParentItemPosition(position);
        int childItemPosition = accountExpandListAdapterC.getChildItemPosition(position);
        int parentItemPosition2 = accountExpandListAdapterC.getParentItemPosition(position2);
        int childItemPosition2 = accountExpandListAdapterC.getChildItemPosition(position2);
        if (parentItemPosition < 0 || childItemPosition < 0 || childItemPosition2 < 0 || parentItemPosition != parentItemPosition2) {
            return false;
        }
        List list = ((com.cxincx.base.adapter.a) accountExpandListAdapterC.getGroupList().get(parentItemPosition)).f1093a;
        long jC = ((h) list.get(childItemPosition)).c();
        ((h) list.get(childItemPosition)).e(((h) list.get(childItemPosition2)).c());
        ((h) list.get(childItemPosition2)).e(jC);
        Collections.swap(list, childItemPosition, childItemPosition2);
        accountExpandListAdapterC.notifyItemMoved(position, position2);
        accountExpandListAdapterC.notifyItemChanged(position);
        accountExpandListAdapterC.notifyItemChanged(position2);
        return true;
    }
    public final void b(RecyclerView.ViewHolder viewHolder, int i10) {
        if (i10 == 0) {
            d(((com.cxincx.base.adapter.a) c().getGroupList().get(c().getParentItemPosition(this.f1242a.getPosition(viewHolder.getAdapterPosition())))).f1093a);
        }
    }

    public abstract AccountExpandListAdapter c();

    public abstract void d(List list);
}
