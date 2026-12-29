package com.ledger.jz.setting.auto;

import android.view.View;
import com.ledger.jz.entity.AccountBookEntity;

/* JADX INFO: loaded from: classes3.dex */
public final class j implements View.OnClickListener {
    public AutoDefaultTypeActivity _outer() { return this.f2042a._outer(); }

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AutoDefaultTypeActivity.ViewHolder f2042a;

    public j(AutoDefaultTypeActivity.ViewHolder viewHolder) {
        this.f2042a = viewHolder;
    }
    public final void onClick(View view) {
        AutoDefaultTypeActivity.ViewHolder viewHolder = this.f2042a;
        int adapterPosition = viewHolder.getAdapterPosition();
        AccountBookEntity item = this.f2042a._outer().mAdapter.getItem(adapterPosition);
        if (item.defSpeeding.getTarget() == null) {
            this.f2042a._outer().showSpeeding(adapterPosition, item);
        } else {
            com.ledger.jz.widget.dialog.d.k(this.f2042a._outer().getActivity(), com.ledger.jz.R.array.auto_def_type, new i(this, item, adapterPosition));
        }
    }
}
