package com.cxincx.jz.detail.search;

import android.view.View;
import com.cxincx.jz.detail.adapter.DetailMonthListAdapter;
import com.cxincx.jz.detail.selector.BookSelectDialog;
import com.cxincx.jz.detail.selector.base.SelectDialogWrapActivity;

/* JADX INFO: loaded from: classes3.dex */
public final class a implements com.cxincx.jz.detail.base.k, com.yanzhenjie.recyclerview.f, com.yanzhenjie.recyclerview.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ SearchActivity f1425a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [com.cxincx.jz.detail.search.SearchActivity.initView(com.cxincx.jz.detail.search.vm.SearchViewModel):void] */
    public /* synthetic */ a(SearchActivity searchActivity) {
        this.f1425a = searchActivity;
    }
    public void a(boolean z4) {
    }
    public void b(int i10, View view) {
        this.f1425a.onListItemLongClick(view, i10);
    }
    public void e(int i10, View view) {
        this.f1425a.onListItemClick(i10);
    }
    public void f() {
    }
    public void h(boolean z4) {
        SearchActivity searchActivity = this.f1425a;
        DetailMonthListAdapter detailMonthListAdapter = searchActivity.mAdapter;
        if (detailMonthListAdapter != null) {
            detailMonthListAdapter.setSelectMode(z4);
            searchActivity.mAdapter.notifyDataSetChanged();
        }
    }
    public void k(BookSelectDialog bookSelectDialog) {
        ((SelectDialogWrapActivity) this.f1425a).mSelectDialog = bookSelectDialog;
    }
}
