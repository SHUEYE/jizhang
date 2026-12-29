package com.ledger.base.adapter;

import android.content.Context;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.ViewHolder;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public abstract class GroupRecyclerAdapter<G, GVH extends RecyclerView.ViewHolder, CVH extends RecyclerView.ViewHolder> extends RecyclerView.Adapter {
    public static final int INVALID_POSITION = -1;
    public static final int TYPE_CHILD = 2;
    public static final int TYPE_GROUP = 1;
    public Context mContext;
    public List<G> mGroups;
    public int mHeaderCount = 0;
    public int mItemCount;
    public k mOnChildClickListener;
    public k mOnChildLongClickListener;
    public l mOnGroupClickListener;

    public enum ItemType {
        GROUP_TITLE,
        FIRST_CHILD,
        NOT_FIRST_CHILD
    }

    public GroupRecyclerAdapter(Context context, List<G> list) {
        this.mContext = context;
        this.mGroups = list == null ? new ArrayList<>() : list;
        updateItemCount();
    }

    public void addGroups(List<G> list) {
        if (list != null) {
            this.mGroups.addAll(list);
        }
    }

    public void updateItemCount() {
        Iterator<G> it = this.mGroups.iterator();
        int childCount = 0;
        while (it.hasNext()) {
            childCount += getChildCount(it.next()) + 1;
        }
        this.mItemCount = childCount;
    }

    public void add(List<G> list) {
        int itemCount = getItemCount();
        addGroups(list);
        updateItemCount();
        notifyItemRangeInserted(itemCount, this.mItemCount - itemCount);
    }

    public abstract int getChildCount(G g);

    public G getGroup(int i10) {
        return this.mGroups.get(i10);
    }

    public j getGroupChildPosition(int i10) {
        j jVar = new j();
        jVar.f1107b = -1;
        int i11 = 0;
        for (G g : this.mGroups) {
            if (i10 == i11) {
                jVar.f1107b = -1;
                return jVar;
            }
            i11++;
            int childCount = getChildCount(g);
            if (childCount > 0) {
                int i12 = i10 - i11;
                jVar.f1107b = i12;
                if (i12 < childCount) {
                    break;
                }
                i11 += childCount;
            }
            jVar.f1106a++;
        }
        return jVar;
    }

    public int getGroupCount() {
        return this.mGroups.size();
    }

    public List<G> getGroupList() {
        return this.mGroups;
    }
    public int getItemCount() {
        return this.mItemCount;
    }

    public ItemType getItemType(int i10) {
        int i11 = 0;
        for (G g : this.mGroups) {
            if (i10 == i11) {
                return ItemType.GROUP_TITLE;
            }
            int childCount = getChildCount(g);
            int i12 = i11 + 1;
            if (i10 == i12 && childCount != 0) {
                return ItemType.FIRST_CHILD;
            }
            i11 = i12 + childCount;
            if (i10 < i11) {
                return ItemType.NOT_FIRST_CHILD;
            }
        }
        throw new IllegalStateException(androidx.appcompat.app.f.g(i10, "Could not find item type for item position "));
    }
    public int getItemViewType(int i10) {
        return getItemType(i10) == ItemType.GROUP_TITLE ? 1 : 2;
    }

    public k getOnChildClickListener() {
        return this.mOnChildClickListener;
    }

    public l getOnGroupClickListener() {
        return null;
    }

    public abstract void onBindChildViewHolder(CVH cvh, int i10, int i11);

    public abstract void onBindGroupViewHolder(GVH gvh, int i10);
    public void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i10) {
        j groupChildPosition = getGroupChildPosition(i10);
        int i11 = groupChildPosition.f1107b;
        if (i11 == -1) {
            onBindGroupViewHolder((GVH) viewHolder, groupChildPosition.f1106a);
        } else {
            onBindChildViewHolder((CVH) viewHolder, groupChildPosition.f1106a, i11);
        }
    }

    public abstract CVH onCreateChildViewHolder(ViewGroup viewGroup);

    public abstract GVH onCreateGroupViewHolder(ViewGroup viewGroup);
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i10) {
        if (i10 == 1) {
            return onCreateGroupViewHolder(viewGroup);
        }
        RecyclerView.ViewHolder viewHolderOnCreateChildViewHolder = onCreateChildViewHolder(viewGroup);
        if (this.mOnChildClickListener != null) {
            viewHolderOnCreateChildViewHolder.itemView.setOnClickListener(new h(this, viewHolderOnCreateChildViewHolder));
        }
        if (this.mOnChildLongClickListener != null) {
            viewHolderOnCreateChildViewHolder.itemView.setOnLongClickListener(new i(this, viewHolderOnCreateChildViewHolder));
        }
        return viewHolderOnCreateChildViewHolder;
    }

    public void setHeaderCount(int i10) {
        this.mHeaderCount = i10;
    }

    public void setOnChildClickListener(k kVar) {
        this.mOnChildClickListener = kVar;
    }

    public void setOnChildLongClickListener(k kVar) {
        this.mOnChildLongClickListener = kVar;
    }

    public void setOnGroupClickListener(l lVar) {
    }

    public void updateData(List<G> list) {
        List<G> list2 = this.mGroups;
        if (list2 != list) {
            list2.clear();
            addGroups(list);
        }
        updateItemCount();
        notifyDataSetChanged();
    }
}
