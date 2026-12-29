package com.cxincx.jz.setting.auto;

import android.content.DialogInterface;
import com.cxincx.jz.entity.AccountBookEntity;

/* JADX INFO: loaded from: classes3.dex */
public final class k implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AccountBookEntity f2045a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f2046b;
    public final /* synthetic */ l c;

    public k(l lVar, AccountBookEntity accountBookEntity, int i10) {
        this.c = lVar;
        this.f2045a = accountBookEntity;
        this.f2046b = i10;
    }
    public final void onClick(DialogInterface dialogInterface, int i10) {
        l lVar = this.c;
        AccountBookEntity accountBookEntity = this.f2045a;
        int i11 = this.f2046b;
        AutoDefaultTypeActivity.ViewHolder viewHolder = lVar.f2047a;
        if (i10 != 0) {
            this.c._outer().showIncome(i11, accountBookEntity);
            return;
        }
        accountBookEntity.defIncome.setTarget(null);
        this.c._outer().save(accountBookEntity);
        this.c._outer().mAdapter.notifyItemChanged(i11);
    }
}
