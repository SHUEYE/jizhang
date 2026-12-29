package com.ledger.jz.detail.search;

import com.ledger.jz.detail.search.vm.SearchFilterViewModel;

/* JADX INFO: loaded from: classes3.dex */
public final class p implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ l f1451a;

    public p(l lVar) {
        this.f1451a = lVar;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public final void run() {
        SearchFilterActivity searchFilterActivity = (SearchFilterActivity) this.f1451a.f1445b;
        searchFilterActivity.save(((SearchFilterViewModel) searchFilterActivity.getViewModel()).getFilterModel());
    }
}
