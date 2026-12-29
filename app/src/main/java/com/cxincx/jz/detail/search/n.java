package com.cxincx.jz.detail.search;

import android.view.View;
import com.cxincx.jz.entity.CommonFilterEntity;

/* JADX INFO: loaded from: classes3.dex */
public final class n implements com.cxincx.base.adapter.e, com.cxincx.base.adapter.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ SearchFilterActivity f1448a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [com.cxincx.jz.detail.search.SearchFilterActivity.updateCommonList(java.util.List<com.cxincx.jz.entity.CommonFilterEntity>):void] */
    public /* synthetic */ n(SearchFilterActivity searchFilterActivity) {
        this.f1448a = searchFilterActivity;
    }
    public void k(View view, int i10, Object obj, int i11) {
        CommonFilterEntity commonFilterEntity = (CommonFilterEntity) obj;
        if (commonFilterEntity != null) {
            int i12 = com.cxincx.jz.core.state.d.s().sxc;
            int iN = s5.a.n();
            SearchFilterActivity searchFilterActivity = this.f1448a;
            if (i12 < iN) {
                searchFilterActivity.saveCommon(commonFilterEntity);
            } else {
                o1.a.w(searchFilterActivity, 16, new m(this, commonFilterEntity), null, false);
            }
        }
    }
    public boolean n(int i10, int i11, Object obj) {
        CommonFilterEntity commonFilterEntity = (CommonFilterEntity) obj;
        SearchFilterActivity searchFilterActivity = this.f1448a;
        com.cxincx.jz.widget.dialog.d.e(searchFilterActivity.getActivity(), searchFilterActivity.getString(com.cxincx.jz.R.string.detail_filter_save_delete, commonFilterEntity.text), new o(this, commonFilterEntity, i10));
        return true;
    }
}
