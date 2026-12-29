package com.cxincx.jz.main.entry;

import android.view.View;
import com.hjq.toast.Toaster;
import com.yanzhenjie.recyclerview.e;

/* JADX INFO: loaded from: classes3.dex */
public final class a implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ QuickEntryActivity f1986a;

    public a(QuickEntryActivity quickEntryActivity) {
        this.f1986a = quickEntryActivity;
    }
    public final void e(int i10, View view) {
        if (i10 == -1) {
            return;
        }
        QuickEntryActivity quickEntryActivity = this.f1986a;
        if (!quickEntryActivity.mEditMode) {
            t3.c item = quickEntryActivity.mQuickEntryAdapter.getItem(i10);
            if (item != null) {
                item.g();
                return;
            }
            return;
        }
        if (quickEntryActivity.mQuickEntryAdapter != null) {
            if (quickEntryActivity.mQuickEntryAdapter.getItemCount() < 2) {
                Toaster.show(com.cxincx.jz.R.string.quick_entry_count_tip);
                return;
            }
            t3.c item2 = quickEntryActivity.mQuickEntryAdapter.getItem(i10);
            if (item2 != null) {
                quickEntryActivity.mQuickEntryAdapter.getData().remove(item2);
                quickEntryActivity.mQuickEntryAdapter.notifyItemRemoved(i10);
                quickEntryActivity.mAdapter.notifyDataSetChanged();
            }
        }
    }
}
