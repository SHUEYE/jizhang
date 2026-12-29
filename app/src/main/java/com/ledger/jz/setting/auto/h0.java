package com.ledger.jz.setting.auto;

import android.content.DialogInterface;
import com.ledger.jz.entity.SmsEntity;

/* JADX INFO: loaded from: classes3.dex */
public final class h0 implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2037a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ i0 f2038b;

    public h0(i0 i0Var, int i10) {
        this.f2038b = i0Var;
        this.f2037a = i10;
    }
    public final void onClick(DialogInterface dialogInterface, int i10) {
        i0 i0Var = this.f2038b;
        SmsActivity.Adapter adapter = i0Var.f2041a.mAdapter;
        int i11 = this.f2037a;
        SmsEntity item = adapter.getItem(i11);
        com.ledger.jz.core.db.h.n(SmsEntity.class).p(item);
        SmsActivity smsActivity = i0Var.f2041a;
        smsActivity.mAdapter.getData().remove(i11);
        smsActivity.mAdapter.notifyItemRemoved(i11);
        if (item.read) {
            return;
        }
        da.e.b().e(new z3.b(0));
    }
}
