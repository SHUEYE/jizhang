package com.cxincx.jz.setting.base;

import android.content.Context;
import android.widget.CheckBox;
import com.cxincx.base.adapter.FootRecyclerViewAdapter;
import com.cxincx.base.adapter.FootRecyclerViewAdapter.FootViewHolder;
import com.cxincx.jz.setting.base.h;
import com.cxincx.jz.setting.base.i;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public abstract class BaseManageGroupAdapter<GroupModel extends i, ChildModel extends h, VH extends FootRecyclerViewAdapter.FootViewHolder> extends FootRecyclerViewAdapter<GroupModel, VH> {
    public static final int GROUP_SELECT_ALL = 1;
    public static final int GROUP_SELECT_NONE = 0;
    public static final int GROUP_SELECT_PART = 2;
    public boolean mSelectMode;
    public int mSelectPosition;
    public HashSet<ChildModel> mSelectSet;

    public BaseManageGroupAdapter(Context context, List<GroupModel> list, int i10) {
        super(context, list, i10);
        this.mSelectPosition = 0;
    }

    public GroupModel getCurrent() {
        if (this.mSelectPosition >= this.mData.size()) {
            this.mSelectPosition = this.mData.size() - 1;
        }
        if (this.mSelectPosition < 0) {
            this.mSelectPosition = 0;
        }
        return getItem(this.mSelectPosition);
    }

    public int getSelectPosition() {
        return this.mSelectPosition;
    }

    public int isGroupSelected(List<ChildModel> list) {
        HashSet<ChildModel> hashSet = this.mSelectSet;
        if (hashSet != null && hashSet.size() != 0 && !k0.a.B(list)) {
            if (this.mSelectSet.containsAll(list)) {
                return 1;
            }
            Iterator<ChildModel> it = list.iterator();
            while (it.hasNext()) {
                if (this.mSelectSet.contains(it.next())) {
                    return 2;
                }
            }
        }
        return 0;
    }

    public boolean isSelectMode() {
        return this.mSelectMode;
    }

    public void setSelectMode(boolean z4) {
        this.mSelectMode = z4;
    }

    public void setSelectPosition(int i10) {
        this.mSelectPosition = i10;
    }

    public void setSelectSet(HashSet<ChildModel> hashSet) {
        this.mSelectSet = hashSet;
    }

    public void updateGroupCheckBox(CheckBox checkBox, GroupModel groupmodel) {
        if (!this.mSelectMode) {
            checkBox.setVisibility(8);
            return;
        }
        checkBox.setVisibility(0);
        int iIsGroupSelected = isGroupSelected(groupmodel.f());
        if (iIsGroupSelected == 1) {
            checkBox.setChecked(true);
            checkBox.setAlpha(1.0f);
        } else if (iIsGroupSelected == 2) {
            checkBox.setChecked(true);
            checkBox.setAlpha(0.5f);
        } else {
            checkBox.setChecked(false);
            checkBox.setAlpha(1.0f);
        }
    }
}
