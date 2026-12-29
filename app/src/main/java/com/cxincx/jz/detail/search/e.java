package com.cxincx.jz.detail.search;

import android.view.KeyEvent;
import android.widget.TextView;
import com.cxincx.jz.detail.search.vm.SearchViewModel;
import kotlin.collections.z;

/* JADX INFO: loaded from: classes3.dex */
public final class e implements TextView.OnEditorActionListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ SearchViewModel f1432a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ SearchActivity f1433b;

    public e(SearchActivity searchActivity, SearchViewModel searchViewModel) {
        this.f1433b = searchActivity;
        this.f1432a = searchViewModel;
    }
    public final boolean onEditorAction(TextView textView, int i10, KeyEvent keyEvent) {
        if (i10 != 3 && i10 != 6 && (keyEvent == null || 66 != keyEvent.getKeyCode() || keyEvent.getAction() != 0)) {
            return false;
        }
        SearchActivity searchActivity = this.f1433b;
        this.f1432a.addHistory(searchActivity.mBinding.edt.getText().toString().trim());
        z.i(searchActivity.mBinding.edt, searchActivity.getActivity());
        return true;
    }
}
