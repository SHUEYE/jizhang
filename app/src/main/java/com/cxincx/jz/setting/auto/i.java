package com.cxincx.jz.setting.auto;

import android.content.DialogInterface;
import com.cxincx.jz.entity.AccountBookEntity;

/* JADX INFO: loaded from: classes3.dex */
public final class i implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AccountBookEntity f2039a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f2040b;
    public final /* synthetic */ j c;

    public i(j jVar, AccountBookEntity accountBookEntity, int i10) {
        this.c = jVar;
        this.f2039a = accountBookEntity;
        this.f2040b = i10;
    }
    public final void onClick(DialogInterface dialogInterface, int i10) {
        j jVar = this.c;
        AccountBookEntity accountBookEntity = this.f2039a;
        int i11 = this.f2040b;
        AutoDefaultTypeActivity.ViewHolder viewHolder = jVar.f2042a;
        if (i10 != 0) {
            this.c._outer().showSpeeding(i11, accountBookEntity);
            return;
        }
        accountBookEntity.defSpeeding.setTarget(null);
        this.c._outer().save(accountBookEntity);
        this.c._outer().mAdapter.notifyItemChanged(i11);
    }
}
