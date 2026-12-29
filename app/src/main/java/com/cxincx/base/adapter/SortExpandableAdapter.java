package com.cxincx.base.adapter;

import android.content.Context;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.cxincx.base.adapter.a;
import com.yanzhenjie.recyclerview.ExpandableAdapter;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public abstract class SortExpandableAdapter<GroupModel extends a, ChildModel> extends BaseExpandableAdapter<GroupModel, ChildModel> {
    public final n mChildItemSortTouchListener;

    public SortExpandableAdapter(Context context, List<GroupModel> list, n nVar) {
        super(context, list);
        this.mChildItemSortTouchListener = nVar;
    }
    public ExpandableAdapter.ExpandableViewHolder createChildHolder(@NonNull ViewGroup viewGroup, int i10) {
        ExpandableAdapter.ExpandableViewHolder viewHolderCreateChildHolder2 = createChildHolder2(viewGroup, i10);
        if (this.mChildItemSortTouchListener != null) {
            viewHolderCreateChildHolder2.itemView.setOnLongClickListener(new m(this, viewHolderCreateChildHolder2));
        }
        return viewHolderCreateChildHolder2;
    }

    public abstract ExpandableAdapter.ExpandableViewHolder createChildHolder2(@NonNull ViewGroup viewGroup, int i10);
}
