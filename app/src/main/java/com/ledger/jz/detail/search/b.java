package com.ledger.jz.detail.search;

import com.ledger.jz.detail.search.vm.SearchViewModel;
import com.ledger.jz.entity.DetailEntity;

/* JADX INFO: loaded from: classes3.dex */
public final class b implements com.ledger.jz.detail.widget.s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ DetailEntity f1426a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ SearchActivity f1427b;

    public b(SearchActivity searchActivity, DetailEntity detailEntity) {
        this.f1427b = searchActivity;
        this.f1426a = detailEntity;
    }
    public final void j() {
        this.f1427b.mBatchUiHelper.d(this.f1426a);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v1, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public final void onDelete() {
        ((SearchViewModel) this.f1427b.getViewModel()).deleteEntity(this.f1426a);
    }
}
