package com.cxincx.jz.setting.export;

import com.cxincx.jz.entity.DetailEntity;
import com.cxincx.jz.setting.export.vm.ImportDetailViewModel;

/* JADX INFO: loaded from: classes3.dex */
public final class m extends com.cxincx.jz.core.db.a {
    public final /* synthetic */ int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ DetailEntity f2258e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ImportDetailActivity f2259f;

    public /* synthetic */ m(ImportDetailActivity importDetailActivity, DetailEntity detailEntity, int i10) {
        this.d = i10;
        this.f2259f = importDetailActivity;
        this.f2258e = detailEntity;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r3v3, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r3v8, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public final Object d(Object[] objArr) {
        switch (this.d) {
            case 0:
                ImportDetailViewModel importDetailViewModel = (ImportDetailViewModel) this.f2259f.getViewModel();
                DetailEntity detailEntity = this.f2258e;
                importDetailViewModel.updateType(detailEntity.itemTypeName, detailEntity.itemType.getTarget());
                break;
            default:
                ((ImportDetailViewModel) this.f2259f.getViewModel()).updateAccount(this.f2258e);
                break;
        }
        return null;
    }
    public final void m(Object obj) {
        switch (this.d) {
            case 0:
                ImportDetailActivity importDetailActivity = this.f2259f;
                importDetailActivity.dismissLoadingDialog();
                if (importDetailActivity.mAdapter != null) {
                    importDetailActivity.mAdapter.notifyDataSetChanged();
                }
                break;
            default:
                ImportDetailActivity importDetailActivity2 = this.f2259f;
                importDetailActivity2.dismissLoadingDialog();
                if (importDetailActivity2.mAdapter != null) {
                    importDetailActivity2.mAdapter.notifyDataSetChanged();
                }
                break;
        }
    }
}
