package com.cxincx.jz.setting.export;

import android.view.View;
import com.cxincx.jz.entity.DetailEntity;
import com.cxincx.jz.setting.export.vm.ImportDetailViewModel;
import com.cxincx.jz.setting.export.widget.ImportAccountDialog;
import com.cxincx.jz.setting.export.widget.ImportTypeDialog;
import java.util.LinkedHashSet;

/* JADX INFO: loaded from: classes3.dex */
public final class n implements com.cxincx.base.adapter.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2260a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ImportDetailActivity f2261b;

    public /* synthetic */ n(ImportDetailActivity importDetailActivity, int i10) {
        this.f2260a = i10;
        this.f2261b = importDetailActivity;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r4v3, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r5v1, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r5v6, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public final void k(View view, int i10, Object obj, int i11) {
        switch (this.f2260a) {
            case 0:
                DetailEntity detailEntity = (DetailEntity) obj;
                ImportDetailActivity importDetailActivity = this.f2261b;
                if (!((ImportDetailViewModel) importDetailActivity.getViewModel()).isErrorMode()) {
                    ImportTypeDialog.showDialog(importDetailActivity, detailEntity, new com.cxincx.jz.main.home.h(this, detailEntity, i10, 1));
                } else {
                    ImportAccountDialog.showDialog(importDetailActivity.getActivity(), detailEntity, new o0.a(10, this, detailEntity, false));
                }
                break;
            default:
                DetailEntity detailEntity2 = (DetailEntity) obj;
                ImportDetailActivity importDetailActivity2 = this.f2261b;
                LinkedHashSet<DetailEntity> value = ((ImportDetailViewModel) importDetailActivity2.getViewModel()).getSelectSet().getValue();
                if (value.contains(detailEntity2)) {
                    value.remove(detailEntity2);
                } else {
                    value.add(detailEntity2);
                }
                ((ImportDetailViewModel) importDetailActivity2.getViewModel()).getSelectSet().setValue(value);
                importDetailActivity2.mAdapter.notifyItemChanged(i10);
                break;
        }
    }
}
