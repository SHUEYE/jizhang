package com.cxincx.jz.setting.base;

import android.widget.CompoundButton;
import com.cxincx.base.adapter.BaseObjectRecyclerViewAdapter;

/* JADX INFO: loaded from: classes3.dex */
public final class g implements CompoundButton.OnCheckedChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ BaseManageViewModel f2128a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ BaseManageActivity f2129b;

    public g(BaseManageActivity baseManageActivity, BaseManageViewModel baseManageViewModel) {
        this.f2129b = baseManageActivity;
        this.f2128a = baseManageViewModel;
    }
    public final void onCheckedChanged(CompoundButton compoundButton, boolean z4) {
        BaseManageViewModel baseManageViewModel = this.f2128a;
        if (z4) {
            baseManageViewModel.selectAll();
        } else {
            baseManageViewModel.selectNone();
        }
        BaseManageActivity baseManageActivity = this.f2129b;
        BaseObjectRecyclerViewAdapter baseObjectRecyclerViewAdapter = baseManageActivity.mAdapter;
        if (baseObjectRecyclerViewAdapter != null) {
            baseObjectRecyclerViewAdapter.notifyDataSetChanged();
        }
        BaseObjectRecyclerViewAdapter baseObjectRecyclerViewAdapter2 = baseManageActivity.mGroupAdapter;
        if (baseObjectRecyclerViewAdapter2 != null) {
            baseObjectRecyclerViewAdapter2.notifyDataSetChanged();
        }
    }
}
