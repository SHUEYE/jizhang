package com.cxincx.jz.detail;

import com.cxincx.jz.detail.vm.DetailCreateActivityViewModel;
import com.cxincx.jz.detail.vm.DetailCreateFragmentViewModel;
import com.cxincx.jz.entity.AccountBookEntity;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class p implements com.cxincx.jz.detail.selector.base.b, z1, com.cxincx.jz.widget.q, l5.e, l5.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1405a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ DetailCreateActivity f1406b;

    public /* synthetic */ p(DetailCreateActivity detailCreateActivity, int i10) {
        this.f1405a = i10;
        this.f1406b = detailCreateActivity;
    }
    public void a(boolean z4, boolean z7) {
        this.f1406b.executeSave(z4, false, false);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r4v1, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public void b(String str) {
        DetailCreateActivity detailCreateActivity = this.f1406b;
        com.cxincx.jz.detail.vm.c value = ((DetailCreateActivityViewModel) detailCreateActivity.getViewModel()).getCommonModelLiveData().getValue();
        if (value.f1577e == null) {
            value.f1577e = new ArrayList();
        }
        value.f1577e.add(str);
        ((DetailCreateActivityViewModel) detailCreateActivity.getViewModel()).getCommonModelLiveData().postValue(value);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v3, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r2v3, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r6v1, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r6v4, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public void c(String str) {
        switch (this.f1405a) {
            case 3:
                this.f1406b.mBinding.keyboard.j(str);
                break;
            default:
                DetailCreateActivity detailCreateActivity = this.f1406b;
                DetailCreateFragment detailCreateFragment = (DetailCreateFragment) detailCreateActivity.mAdapter.getPage(detailCreateActivity.mBinding.tabs.getSelectedTabPosition());
                if (detailCreateFragment != null) {
                    com.cxincx.jz.detail.vm.c value = ((DetailCreateActivityViewModel) detailCreateActivity.getViewModel()).getCommonModelLiveData().getValue();
                    value.f1579h = Double.parseDouble(str);
                    value.d(((DetailCreateFragmentViewModel) detailCreateFragment.getViewModel()).getAccountCurrency(), ((DetailCreateFragmentViewModel) detailCreateFragment.getViewModel()).getAccount2Currency());
                    ((DetailCreateActivityViewModel) detailCreateActivity.getViewModel()).getCommonModelLiveData().setValue(value);
                }
                break;
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r4v1, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public void d(List list) {
        DetailCreateActivity detailCreateActivity = this.f1406b;
        com.cxincx.jz.detail.vm.c value = ((DetailCreateActivityViewModel) detailCreateActivity.getViewModel()).getCommonModelLiveData().getValue();
        if (value.f1577e == null) {
            value.f1577e = new ArrayList();
        }
        value.f1577e.addAll(list);
        ((DetailCreateActivityViewModel) detailCreateActivity.getViewModel()).getCommonModelLiveData().postValue(value);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r5v3, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r6v0, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r6v10, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public void j(long j3, Object obj) {
        AccountBookEntity accountBookEntity = (AccountBookEntity) obj;
        if (j3 > 0 && accountBookEntity != null) {
            DetailCreateActivity detailCreateActivity = this.f1406b;
            if (((DetailCreateActivityViewModel) detailCreateActivity.getViewModel()).getCommonModelLiveData().getValue().d.id != accountBookEntity.id) {
                detailCreateActivity.mBinding.title.tvTitle.setText(accountBookEntity.name);
                com.cxincx.jz.detail.vm.c value = ((DetailCreateActivityViewModel) detailCreateActivity.getViewModel()).getCommonModelLiveData().getValue();
                value.d = accountBookEntity;
                value.f1578f = null;
                value.f1580i = null;
                ((DetailCreateActivityViewModel) detailCreateActivity.getViewModel()).getCommonModelLiveData().setValue(value);
                da.e.b().e(new k3.a());
            }
        }
    }
}
