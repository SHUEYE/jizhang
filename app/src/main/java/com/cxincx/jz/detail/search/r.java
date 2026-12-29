package com.cxincx.jz.detail.search;

import android.view.View;
import com.cxincx.jz.detail.search.vm.SearchFilterSelectViewModel;

/* JADX INFO: loaded from: classes3.dex */
public final class r implements com.yanzhenjie.recyclerview.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ SearchFilterSelectActivity f1453a;

    public r(SearchFilterSelectActivity searchFilterSelectActivity) {
        this.f1453a = searchFilterSelectActivity;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r3v4, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public final void e(int i10, View view) {
        SearchFilterSelectActivity searchFilterSelectActivity = this.f1453a;
        if (searchFilterSelectActivity.mAdapter.isParentItem(i10)) {
            o3.a group = searchFilterSelectActivity.mAdapter.getGroup(searchFilterSelectActivity.mAdapter.getParentItemPosition(i10));
            if (k0.a.C(group.f1093a)) {
                searchFilterSelectActivity.mAdapter.handleOnClickParent(i10);
                return;
            } else {
                group.d = !group.d;
                searchFilterSelectActivity.updateCheck();
                return;
            }
        }
        int parentItemPosition = searchFilterSelectActivity.mAdapter.getParentItemPosition(i10);
        int childItemPosition = searchFilterSelectActivity.mAdapter.getChildItemPosition(i10);
        o3.a group2 = searchFilterSelectActivity.mAdapter.getGroup(parentItemPosition);
        o3.b bVar = (o3.b) group2.f1093a.get(childItemPosition);
        bVar.f7892a = !bVar.f7892a;
        ((SearchFilterSelectViewModel) searchFilterSelectActivity.getViewModel()).updateGroupCheck(group2);
        searchFilterSelectActivity.updateCheck();
    }
}
