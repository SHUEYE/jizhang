package com.ledger.jz.setting.auto;

import android.content.DialogInterface;
import com.ledger.jz.entity.AutoDraftEntity;

/* JADX INFO: loaded from: classes3.dex */
public final class n implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2049a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ m f2050b;

    public n(m mVar, int i10) {
        this.f2050b = mVar;
        this.f2049a = i10;
    }
    public final void onClick(DialogInterface dialogInterface, int i10) {
        m mVar = this.f2050b;
        AutoDraftActivity.Adapter adapter = mVar.f2048a.mAdapter;
        int i11 = this.f2049a;
        AutoDraftEntity item = adapter.getItem(i11);
        com.ledger.jz.core.db.h.n(AutoDraftEntity.class).p(item);
        AutoDraftActivity autoDraftActivity = mVar.f2048a;
        autoDraftActivity.mAdapter.getData().remove(i11);
        autoDraftActivity.mAdapter.notifyItemRemoved(i11);
        if (item.read) {
            return;
        }
        da.e.b().e(new z3.a(0));
    }
}
