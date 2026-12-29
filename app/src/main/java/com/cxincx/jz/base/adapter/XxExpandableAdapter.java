package com.cxincx.jz.base.adapter;

import android.content.Context;
import android.view.View;
import androidx.annotation.NonNull;
import com.cxincx.base.adapter.BaseExpandableAdapter;
import com.cxincx.base.adapter.a;
import com.google.android.material.card.MaterialCardView;
import com.yanzhenjie.recyclerview.ExpandableAdapter;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public abstract class XxExpandableAdapter<GroupModel extends com.cxincx.base.adapter.a, ChildModel> extends BaseExpandableAdapter<GroupModel, ChildModel> {

    public static class ChildViewHolder extends ExpandableAdapter.ExpandableViewHolder {
        public MaterialCardView bgCard;

        public ChildViewHolder(@NonNull View view, ExpandableAdapter<?> expandableAdapter) {
            super(view, expandableAdapter);
            this.bgCard = (MaterialCardView) view.findViewById(com.cxincx.jz.R.id.root);
        }
    }

    public XxExpandableAdapter(Context context, List<GroupModel> list) {
        super(context, list);
    }
    public void bindChildHolder(@NonNull ExpandableAdapter.ExpandableViewHolder viewHolder, int i10, int i11) {
        XxGroupAdapter.updateItemCardWithLine(((ChildViewHolder) viewHolder).bgCard, ((com.cxincx.base.adapter.a) this.mGroupList.get(i10)).f1093a.size(), i11);
    }
    public void bindParentHolder(@NonNull ExpandableAdapter.ExpandableViewHolder viewHolder, int i10) {
        XxGroupAdapter.updateGroupCardWithLine((MaterialCardView) viewHolder.itemView, isExpanded(i10));
    }
}
