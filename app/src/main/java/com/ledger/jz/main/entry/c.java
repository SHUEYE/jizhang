package com.ledger.jz.main.entry;

import android.view.View;
import com.ledger.base.adapter.j;
import com.hjq.toast.Toaster;
import com.yanzhenjie.recyclerview.e;

/* JADX INFO: loaded from: classes3.dex */
public final class c implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ QuickEntryActivity f1988a;

    public c(QuickEntryActivity quickEntryActivity) {
        this.f1988a = quickEntryActivity;
    }
    public final void e(int i10, View view) {
        if (i10 == -1) {
            return;
        }
        QuickEntryActivity quickEntryActivity = this.f1988a;
        j groupChildPosition = quickEntryActivity.mAdapter.getGroupChildPosition(i10);
        if (groupChildPosition.f1106a == -1 || groupChildPosition.f1107b == -1) {
            return;
        }
        t3.c cVar = (t3.c) quickEntryActivity.mAdapter.getGroup(groupChildPosition.f1106a).f9031b.get(groupChildPosition.f1107b);
        if (!quickEntryActivity.mEditMode) {
            cVar.g();
            return;
        }
        if (quickEntryActivity.isAdded(cVar)) {
            Toaster.show(com.ledger.jz.R.string.quick_entry_add_tip);
            return;
        }
        quickEntryActivity.mQuickEntryAdapter.getData().add(cVar);
        quickEntryActivity.mQuickEntryAdapter.notifyItemInserted(quickEntryActivity.mQuickEntryAdapter.getItemCount() - 1);
        quickEntryActivity.mBinding.layoutTop.rvList.smoothScrollToPosition(quickEntryActivity.mQuickEntryAdapter.getItemCount() - 1);
        quickEntryActivity.mAdapter.notifyItemChanged(i10);
    }
}
