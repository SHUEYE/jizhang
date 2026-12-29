package com.cxincx.jz.detail.selector.base;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.cxincx.jz.setting.base.BaseManageChildAdapter;
import com.cxincx.jz.setting.base.BaseManageGroupAdapter;
import com.cxincx.jz.setting.base.BaseManageViewModel;
import com.cxincx.jz.setting.base.h;
import com.cxincx.jz.setting.base.i;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public abstract class BaseManageEntitySelectDialog<ViewModel extends BaseManageViewModel<GroupModel, ChildModel>, GroupModel extends i, ChildModel extends h> extends BaseSelectDialog<ViewModel> {
    public BaseManageChildAdapter<ChildModel, ?> mAdapter;
    public BaseManageGroupAdapter<GroupModel, ChildModel, ?> mGroupAdapter;
    public b mListener;
    public a mListener2;

    public BaseManageEntitySelectDialog(@NonNull Context context, Bundle bundle, e eVar) {
        super(context, bundle, eVar);
    }

    public abstract RecyclerView getChildView();

    public abstract RecyclerView getGroupView();
    public void handleQueryTextChange(String str) {
        if (TextUtils.isEmpty(str)) {
            if (getViewModel().hasGroup()) {
                getGroupView().setVisibility(0);
            }
            getViewModel().loadData();
            return;
        }
        String strTrim = str.trim();
        if (getViewModel().hasGroup()) {
            getGroupView().setVisibility(8);
        }
        List<ChildModel> listSearchKeyword = getViewModel().searchKeyword(strTrim);
        getViewModel().getChildLiveData().setValue(listSearchKeyword);
        if (getViewModel().getChildLiveData().hasObservers()) {
            return;
        }
        updateChildView(listSearchKeyword);
    }

    public void setListener(b bVar) {
        this.mListener = bVar;
    }

    public void setListener2(a aVar) {
        this.mListener2 = aVar;
    }

    public abstract void updateChildView(List<ChildModel> list);

    public abstract void updateGroupView(List<GroupModel> list);
}
