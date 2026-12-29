package com.cxincx.jz.detail.search;

import android.app.Dialog;
import com.cxincx.jz.detail.search.vm.SearchFilterViewModel;
import com.cxincx.jz.entity.CommonFilterEntity;
import com.google.android.material.textfield.TextInputLayout;

/* JADX INFO: loaded from: classes3.dex */
public final class i implements com.cxincx.jz.widget.dialog.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ SearchFilterActivity f1439a;

    public i(SearchFilterActivity searchFilterActivity) {
        this.f1439a = searchFilterActivity;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r3v1, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r3v4, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public final void e(Dialog dialog, TextInputLayout textInputLayout, String str) {
        SearchFilterActivity searchFilterActivity = this.f1439a;
        if (((SearchFilterViewModel) searchFilterActivity.getViewModel()).isSameName(str)) {
            textInputLayout.setError(searchFilterActivity.getString(com.cxincx.jz.R.string.detail_filter_save_common_error));
            return;
        }
        dialog.dismiss();
        CommonFilterEntity commonFilterEntityAddCommonFilter = ((SearchFilterViewModel) searchFilterActivity.getViewModel()).addCommonFilter(str);
        if (searchFilterActivity.mAdapter == null) {
            ((SearchFilterViewModel) searchFilterActivity.getViewModel()).loadData();
        } else {
            searchFilterActivity.mAdapter.getData().add(0, commonFilterEntityAddCommonFilter);
            searchFilterActivity.mAdapter.notifyDataSetChanged();
        }
    }
}
