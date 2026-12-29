package com.ledger.jz.setting.base;

import android.content.Context;
import android.widget.CheckBox;
import android.widget.ImageView;
import com.ledger.base.adapter.FootRecyclerViewAdapter;
import com.ledger.base.adapter.FootRecyclerViewAdapter.FootViewHolder;
import com.ledger.jz.setting.base.h;
import java.util.HashSet;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public abstract class BaseManageChildAdapter<Type extends h, VH extends FootRecyclerViewAdapter.FootViewHolder> extends FootRecyclerViewAdapter<Type, VH> {
    public boolean mMoveMode;
    public boolean mSelectMode;
    public HashSet<Type> mSelectSet;

    public BaseManageChildAdapter(Context context, List<Type> list, int i10) {
        super(context, list, i10);
    }

    public boolean isSelectMode() {
        return this.mSelectMode;
    }

    public void setMoveMode(boolean z4) {
        this.mMoveMode = z4;
    }

    public void setSelectMode(boolean z4) {
        this.mSelectMode = z4;
    }

    public void setSelectSet(HashSet<Type> hashSet) {
        this.mSelectSet = hashSet;
    }

    public void updateCheckBox(CheckBox checkBox, Type type) {
        if (!this.mSelectMode) {
            checkBox.setVisibility(8);
            return;
        }
        boolean z4 = false;
        checkBox.setVisibility(0);
        HashSet<Type> hashSet = this.mSelectSet;
        if (hashSet != null && hashSet.contains(type)) {
            z4 = true;
        }
        checkBox.setChecked(z4);
    }

    public void updateMoveIcon(ImageView imageView) {
        if (this.mMoveMode) {
            imageView.setVisibility(0);
        } else {
            imageView.setVisibility(8);
        }
    }
}
