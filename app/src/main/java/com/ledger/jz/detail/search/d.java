package com.ledger.jz.detail.search;

import android.text.Editable;
import android.text.TextUtils;
import com.ledger.jz.detail.search.vm.SearchViewModel;

/* JADX INFO: loaded from: classes3.dex */
public final class d extends v2.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ SearchViewModel f1430a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ SearchActivity f1431b;

    public d(SearchActivity searchActivity, SearchViewModel searchViewModel) {
        this.f1431b = searchActivity;
        this.f1430a = searchViewModel;
    }
    public final void afterTextChanged(Editable editable) {
        String string = editable.toString();
        this.f1431b.mBinding.imgClear.setVisibility(TextUtils.isEmpty(string) ? 8 : 0);
        this.f1430a.setKeyWord(string);
    }
}
