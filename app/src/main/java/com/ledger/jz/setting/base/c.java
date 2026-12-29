package com.ledger.jz.setting.base;

import com.ledger.base.adapter.BaseObjectRecyclerViewAdapter;
import com.ledger.jz.detail.widget.r;
import com.hjq.toast.Toaster;

/* JADX INFO: loaded from: classes3.dex */
public final class c extends com.ledger.jz.core.db.a {
    public final /* synthetic */ r d;

    public c(r rVar) {
        this.d = rVar;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v2, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public final Object d(Object[] objArr) {
        r rVar = this.d;
        ((BaseManageViewModel) ((BaseManageActivity) rVar.f1671e).getViewModel()).moveDetail((h) rVar.f1670b, (h) rVar.c, ((boolean[]) rVar.d)[0]);
        return null;
    }
    public final void m(Object obj) {
        BaseManageActivity baseManageActivity;
        BaseObjectRecyclerViewAdapter baseObjectRecyclerViewAdapter;
        r rVar = this.d;
        ((BaseManageActivity) rVar.f1671e).dismissLoadingDialog();
        Toaster.show(com.ledger.jz.R.string.detail_type_manage_move_detail_success);
        if (((boolean[]) rVar.d)[0] && (baseObjectRecyclerViewAdapter = (baseManageActivity = (BaseManageActivity) rVar.f1671e).mAdapter) != null) {
            baseObjectRecyclerViewAdapter.getData().remove((h) rVar.f1670b);
            baseManageActivity.mAdapter.notifyDataSetChanged();
        }
        da.e.b().e(new k3.g());
    }
}
