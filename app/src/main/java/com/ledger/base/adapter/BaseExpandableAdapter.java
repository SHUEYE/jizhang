package com.ledger.base.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import com.ledger.base.adapter.a;
import com.yanzhenjie.recyclerview.ExpandableAdapter;
import java.util.HashSet;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public abstract class BaseExpandableAdapter<GroupType extends a, ChildType> extends ExpandableAdapter<ExpandableAdapter.ExpandableViewHolder> {
    public final Context mContext;
    public List<GroupType> mGroupList;
    public final LayoutInflater mInflater;

    public BaseExpandableAdapter(Context context, List<GroupType> list) {
        this.mGroupList = list;
        this.mContext = context;
        this.mInflater = LayoutInflater.from(context);
    }
    public int childItemCount(int i10) {
        List list;
        if (i10 < this.mGroupList.size() && (list = this.mGroupList.get(i10).f1093a) != null) {
            return list.size();
        }
        return 0;
    }

    public void expandFirstParent() {
        if (k0.a.C(this.mGroupList)) {
            expandParent(0);
            this.mGroupList.get(0).f1094b = true;
            notifyParentChanged(0);
        }
    }

    public GroupType getGroup(int i10) {
        return this.mGroupList.get(i10);
    }

    public List<GroupType> getGroupList() {
        return this.mGroupList;
    }

    public ChildType getItem(int i10) {
        return getItem(getParentItemPosition(i10), getChildItemPosition(i10));
    }

    public ChildType getItem(int i10, int i11) {
        List list;
        List<GroupType> list2 = this.mGroupList;
        if (list2 == null || i10 >= list2.size() || (list = this.mGroupList.get(i10).f1093a) == null || i11 >= list.size()) {
            return null;
        }
        return (ChildType) list.get(i11);
    }

    public GroupType handleOnClickParent(int i10) {
        int parentItemPosition = getParentItemPosition(i10);
        GroupType grouptype = getGroupList().get(parentItemPosition);
        if (isExpanded(parentItemPosition)) {
            grouptype.f1094b = false;
            notifyParentChanged(parentItemPosition);
            collapseParent(parentItemPosition);
            return grouptype;
        }
        grouptype.f1094b = true;
        notifyParentChanged(parentItemPosition);
        expandParent(parentItemPosition);
        return grouptype;
    }
    public int parentItemCount() {
        List<GroupType> list = this.mGroupList;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    public void setGroupList(List<GroupType> list) {
        this.mGroupList = list;
    }

    public void toggleAll() {
        boolean z4;
        if (k0.a.C(this.mGroupList)) {
            int i10 = 0;
            while (true) {
                if (i10 >= this.mGroupList.size()) {
                    z4 = true;
                    break;
                } else {
                    if (this.mGroupList.get(i10).f1094b) {
                        z4 = false;
                        break;
                    }
                    i10++;
                }
            }
            for (int i11 = 0; i11 < this.mGroupList.size(); i11++) {
                this.mGroupList.get(i11).f1094b = z4;
            }
            updateExpand();
        }
    }

    public void updateData(List<GroupType> list) {
        updateData(list, true);
    }

    public void updateData(List<GroupType> list, boolean z4) {
        List<GroupType> list2 = this.mGroupList;
        if (list2 == list) {
            notifyDataSetChanged();
            return;
        }
        if (list2 == null || list == null) {
            this.mGroupList = list;
        } else {
            if (z4) {
                HashSet hashSet = new HashSet();
                for (GroupType grouptype : this.mGroupList) {
                    if (grouptype.f1094b) {
                        hashSet.add(grouptype.c);
                    }
                }
                if (hashSet.size() > 0) {
                    for (GroupType grouptype2 : list) {
                        if (hashSet.contains(grouptype2.c)) {
                            grouptype2.f1094b = true;
                        }
                    }
                }
            }
            this.mGroupList.clear();
            this.mGroupList.addAll(list);
        }
        notifyDataSetChanged();
        updateExpand();
    }

    public void updateExpand() {
        if (k0.a.C(this.mGroupList)) {
            for (int i10 = 0; i10 < this.mGroupList.size(); i10++) {
                if (this.mGroupList.get(i10).f1094b) {
                    expandParent(i10);
                } else {
                    collapseParent(i10);
                }
                notifyParentChanged(i10);
            }
        }
    }
}
