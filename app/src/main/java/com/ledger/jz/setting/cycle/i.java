package com.ledger.jz.setting.cycle;

import android.view.View;
import com.ledger.jz.entity.CycleEntity;

/* JADX INFO: loaded from: classes3.dex */
public final class i implements View.OnClickListener {
    public CycleActivity _outer() { return this.f2177a._outer(); }

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ CycleActivity.ViewHolder f2177a;

    public i(CycleActivity.ViewHolder viewHolder) {
        this.f2177a = viewHolder;
    }
    public final void onClick(View view) {
        CycleActivity.ViewHolder viewHolder = this.f2177a;
        int adapterPosition = viewHolder.getAdapterPosition();
        CycleEntity cycleEntity = (CycleEntity) this.f2177a._outer().mAdapter.getGroup(this.f2177a._outer().mAdapter.getParentItemPosition(adapterPosition)).f1093a.get(this.f2177a._outer().mAdapter.getChildItemPosition(adapterPosition));
        cycleEntity.isPause = !cycleEntity.isPause;
        com.ledger.jz.core.db.h.n(CycleEntity.class).j(cycleEntity);
        this.f2177a._outer().mAdapter.notifyItemChanged(adapterPosition);
        da.e eVarB = da.e.b();
        o4.a aVar = new o4.a();
        aVar.f7900a = true;
        eVarB.e(aVar);
    }
}
