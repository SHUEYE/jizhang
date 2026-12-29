package com.ledger.jz.detail.search;

import android.content.DialogInterface;
import com.ledger.jz.detail.search.vm.SearchFilterViewModel;
import com.ledger.jz.entity.CommonFilterEntity;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class o implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ CommonFilterEntity f1449a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f1450b;
    public final /* synthetic */ n c;

    public o(n nVar, CommonFilterEntity commonFilterEntity, int i10) {
        this.c = nVar;
        this.f1449a = commonFilterEntity;
        this.f1450b = i10;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r3v2, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public final void onClick(DialogInterface dialogInterface, int i10) {
        n nVar = this.c;
        ((SearchFilterViewModel) nVar.f1448a.getViewModel()).deleteCommonFilter(this.f1449a);
        SearchFilterActivity searchFilterActivity = nVar.f1448a;
        List<CommonFilterEntity> data = searchFilterActivity.mAdapter.getData();
        int i11 = this.f1450b;
        data.remove(i11);
        searchFilterActivity.mAdapter.notifyItemRemoved(i11);
    }
}
