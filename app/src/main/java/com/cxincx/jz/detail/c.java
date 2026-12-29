package com.cxincx.jz.detail;

import com.cxincx.jz.detail.vm.DetailCreateActivityViewModel;
import com.cxincx.jz.setting.auto.AutoWidget;
import com.cxincx.jz.setting.auto.service.AutoService;

/* JADX INFO: loaded from: classes3.dex */
public final class c extends com.cxincx.jz.detail.widget.v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1332a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f1333b;

    public /* synthetic */ c(int i10, Object obj) {
        this.f1332a = i10;
        this.f1333b = obj;
    }
    public void a() {
        switch (this.f1332a) {
            case 4:
                ((com.cxincx.jz.setting.auto.w) this.f1333b).f2091b.hide();
                AutoService.l();
                break;
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v1, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public final void b(String str) {
        switch (this.f1332a) {
            case 0:
                b bVar = (b) ((f0) this.f1333b).f1358b;
                bVar.f1308b.setRemark(str);
                bVar.c.updateRemark();
                break;
            case 1:
                DetailCreateActivity detailCreateActivity = (DetailCreateActivity) this.f1333b;
                com.cxincx.jz.detail.vm.c value = ((DetailCreateActivityViewModel) detailCreateActivity.getViewModel()).getCommonModelLiveData().getValue();
                value.f1576b = str;
                ((DetailCreateActivityViewModel) detailCreateActivity.getViewModel()).getCommonModelLiveData().setValue(value);
                DetailCreateFragment current = detailCreateActivity.getCurrent();
                if (current != null) {
                    current.updateTypeOnRemarkChanged(str);
                }
                break;
            case 2:
                ((t0) this.f1333b).c.mBinding.tvRemark.setText(str);
                break;
            case 3:
                p1 p1Var = (p1) this.f1333b;
                p1Var.f1409b.remark = str;
                p1Var.c.mBinding.layoutRemark.setText(p1Var.f1409b.remark);
                break;
            default:
                AutoWidget autoWidget = ((com.cxincx.jz.setting.auto.w) this.f1333b).f2091b;
                autoWidget.vm.f6127b.remark = str;
                autoWidget.mBinding.tvRemark.setText(str);
                autoWidget.updateTypeOnRemarkChanged(str);
                break;
        }
    }
}
