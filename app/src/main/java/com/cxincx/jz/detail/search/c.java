package com.cxincx.jz.detail.search;

import android.view.View;
import com.cxincx.jz.detail.search.vm.SearchViewModel;
import com.cxincx.jz.entity.SearchHistoryEntity;

/* JADX INFO: loaded from: classes3.dex */
public final class c implements View.OnLongClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ SearchHistoryEntity f1428a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ SearchActivity f1429b;

    public c(SearchActivity searchActivity, SearchHistoryEntity searchHistoryEntity) {
        this.f1429b = searchActivity;
        this.f1428a = searchHistoryEntity;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r2v2, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public final boolean onLongClick(View view) {
        ((SearchViewModel) this.f1429b.getViewModel()).removeHistory(this.f1428a);
        return true;
    }
}
