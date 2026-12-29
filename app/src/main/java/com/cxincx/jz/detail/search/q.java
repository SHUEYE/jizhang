package com.cxincx.jz.detail.search;

import android.view.View;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class q implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ SearchFilterSelectActivity f1452a;

    public q(SearchFilterSelectActivity searchFilterSelectActivity) {
        this.f1452a = searchFilterSelectActivity;
    }
    public final void onClick(View view) {
        SearchFilterSelectActivity searchFilterSelectActivity = this.f1452a;
        boolean z4 = !searchFilterSelectActivity.mHeaderBinding.ckbAll.isChecked();
        List<o3.a> groupList = searchFilterSelectActivity.mAdapter.getGroupList();
        if (!k0.a.C(groupList)) {
            searchFilterSelectActivity.mHeaderBinding.ckbAll.setChecked(z4);
            searchFilterSelectActivity.mAdapter.notifyItemChanged(0);
            return;
        }
        for (o3.a aVar : groupList) {
            aVar.d = z4;
            aVar.f7890e = false;
            if (k0.a.C(aVar.f1093a)) {
                Iterator it = aVar.f1093a.iterator();
                while (it.hasNext()) {
                    ((o3.b) it.next()).f7892a = z4;
                }
            }
        }
        searchFilterSelectActivity.updateCheck();
    }
}
