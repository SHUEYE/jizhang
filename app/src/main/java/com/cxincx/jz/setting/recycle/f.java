package com.cxincx.jz.setting.recycle;

import android.widget.CompoundButton;
import com.cxincx.jz.setting.recycle.vm.RecycleForBookViewModel;

/* JADX INFO: loaded from: classes3.dex */
public final class f implements CompoundButton.OnCheckedChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ RecycleForBookActivity f2317a;

    public f(RecycleForBookActivity recycleForBookActivity) {
        this.f2317a = recycleForBookActivity;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r2v1, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r2v4, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public final void onCheckedChanged(CompoundButton compoundButton, boolean z4) {
        RecycleForBookActivity recycleForBookActivity = this.f2317a;
        if (z4) {
            ((RecycleForBookViewModel) recycleForBookActivity.getViewModel()).selectAll();
        } else {
            ((RecycleForBookViewModel) recycleForBookActivity.getViewModel()).selectNone();
        }
        if (recycleForBookActivity.mAdapter != null) {
            recycleForBookActivity.mAdapter.notifyDataSetChanged();
        }
    }
}
