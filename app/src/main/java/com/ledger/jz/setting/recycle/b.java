package com.ledger.jz.setting.recycle;

import android.widget.CompoundButton;
import com.ledger.jz.setting.recycle.vm.RecycleForAccountViewModel;

/* JADX INFO: loaded from: classes3.dex */
public final class b implements CompoundButton.OnCheckedChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ RecycleForAccountActivity f2311a;

    public b(RecycleForAccountActivity recycleForAccountActivity) {
        this.f2311a = recycleForAccountActivity;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r2v1, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r2v4, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public final void onCheckedChanged(CompoundButton compoundButton, boolean z4) {
        RecycleForAccountActivity recycleForAccountActivity = this.f2311a;
        if (z4) {
            ((RecycleForAccountViewModel) recycleForAccountActivity.getViewModel()).selectAll();
        } else {
            ((RecycleForAccountViewModel) recycleForAccountActivity.getViewModel()).selectNone();
        }
        if (recycleForAccountActivity.mAdapter != null) {
            recycleForAccountActivity.mAdapter.notifyDataSetChanged();
        }
    }
}
