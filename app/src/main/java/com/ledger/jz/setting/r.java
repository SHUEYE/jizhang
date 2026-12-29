package com.ledger.jz.setting;

import android.content.DialogInterface;
import com.ledger.jz.entity.AccountBookEntity;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class r implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String[] f2307a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ List f2308b;
    public final /* synthetic */ e c;

    public r(e eVar, String[] strArr, List list) {
        this.c = eVar;
        this.f2307a = strArr;
        this.f2308b = list;
    }
    public final void onClick(DialogInterface dialogInterface, int i10) {
        e eVar = this.c;
        eVar.f2235b.mBinding.layoutBook.setText(this.f2307a[i10]);
        if (i10 == 0) {
            eVar.f2235b.mDataConfig.book = 0L;
            return;
        }
        eVar.f2235b.mDataConfig.book = ((AccountBookEntity) this.f2308b.get(i10 - 1)).id;
    }
}
