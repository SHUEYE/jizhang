package com.cxincx.jz.detail;

import android.view.View;
import com.cxincx.jz.widget.keyboard.KeyboardDialog;

/* JADX INFO: loaded from: classes3.dex */
public final class l1 implements View.OnClickListener {
    public DetailSplitActivity _outer() { return this.f1392a._outer(); }

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ DetailSplitActivity.ViewHolder f1392a;

    public l1(DetailSplitActivity.ViewHolder viewHolder) {
        this.f1392a = viewHolder;
    }
    public final void onClick(View view) {
        DetailSplitActivity.ViewHolder viewHolder = this.f1392a;
        int adapterPosition = viewHolder.getAdapterPosition();
        com.cxincx.jz.detail.vm.k item = this.f1392a._outer().mAdapter.getItem(adapterPosition);
        if (item != null) {
            KeyboardDialog keyboardDialog = new KeyboardDialog(this.f1392a._outer().getActivity());
            keyboardDialog.setInitValue(item.f1601a);
            keyboardDialog.setSupportNegative(false);
            keyboardDialog.setKbOnTextChangeListener(new j1(this, item, adapterPosition));
            keyboardDialog.setKbOnConfirmListener(new k1(this));
            keyboardDialog.show();
        }
    }
}
