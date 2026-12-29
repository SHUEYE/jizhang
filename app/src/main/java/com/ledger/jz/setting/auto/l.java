package com.ledger.jz.setting.auto;

import android.view.View;
import com.ledger.jz.entity.AccountBookEntity;

/* JADX INFO: loaded from: classes3.dex */
public final class l implements View.OnClickListener {
    public AutoDefaultTypeActivity _outer() { return this.f2047a._outer(); }

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AutoDefaultTypeActivity.ViewHolder f2047a;

    public l(AutoDefaultTypeActivity.ViewHolder viewHolder) {
        this.f2047a = viewHolder;
    }
    public final void onClick(View view) {
        AutoDefaultTypeActivity.ViewHolder viewHolder = this.f2047a;
        int adapterPosition = viewHolder.getAdapterPosition();
        AccountBookEntity item = this.f2047a._outer().mAdapter.getItem(adapterPosition);
        if (item.defIncome.getTarget() == null) {
            this.f2047a._outer().showIncome(adapterPosition, item);
        } else {
            com.ledger.jz.widget.dialog.d.k(this.f2047a._outer().getActivity(), com.ledger.jz.R.array.auto_def_type, new k(this, item, adapterPosition));
        }
    }
}
