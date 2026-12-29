package com.ledger.jz.detail.search;

import android.content.DialogInterface;
import com.ledger.jz.detail.search.vm.SearchViewModel;

/* JADX INFO: loaded from: classes3.dex */
public final class g implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ f f1436a;

    public g(f fVar) {
        this.f1436a = fVar;
    }
    public final void onClick(DialogInterface dialogInterface, int i10) {
        f fVar = this.f1436a;
        ((SearchViewModel) fVar.f1435b).setSortByAmount(i10);
        fVar.c.mHeaderBinding.tvSort.setText(((SearchViewModel) fVar.f1435b).getSortText());
    }
}
