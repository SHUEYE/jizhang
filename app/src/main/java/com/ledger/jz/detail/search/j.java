package com.ledger.jz.detail.search;

import android.app.Dialog;
import android.view.View;
import com.ledger.jz.detail.search.vm.SearchFilterViewModel;
import java.util.Date;

/* JADX INFO: loaded from: classes3.dex */
public final class j implements l5.e, com.ledger.jz.widget.dialog.c, com.ledger.jz.widget.dialog.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1440a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ View.OnClickListener f1441b;

    public /* synthetic */ j(View.OnClickListener onClickListener, int i10) {
        this.f1440a = i10;
        this.f1441b = onClickListener;
    }
    public void c(String str) {
        switch (this.f1440a) {
            case 0:
                h hVar = (h) this.f1441b;
                hVar.c.mBinding.tvAmountStart.setText(str);
                hVar.c.mBinding.tvAmountStart.setTextColor(com.ledger.jz.core.util.c.d(hVar.c.getActivity()));
                hVar.f1438b.getFilterModel().c = com.ledger.jz.core.util.d.C(str);
                break;
            default:
                h hVar2 = (h) this.f1441b;
                hVar2.c.mBinding.tvAmountEnd.setText(str);
                hVar2.c.mBinding.tvAmountEnd.setTextColor(com.ledger.jz.core.util.c.d(hVar2.c.getActivity()));
                hVar2.f1438b.getFilterModel().d = com.ledger.jz.core.util.d.C(str);
                break;
        }
    }
    public void f(Dialog dialog, String str) {
        switch (this.f1440a) {
            case 4:
                h hVar = (h) this.f1441b;
                hVar.f1438b.getFilterModel().f1457e = str;
                hVar.c.mBinding.tvRemark.setText(str);
                dialog.dismiss();
                break;
            case 5:
                h hVar2 = (h) this.f1441b;
                hVar2.f1438b.getFilterModel().v = str;
                hVar2.c.mBinding.tvAddress.setText(str);
                dialog.dismiss();
                break;
            default:
                h hVar3 = (h) this.f1441b;
                hVar3.f1438b.getFilterModel().f1473w = str;
                hVar3.c.mBinding.tvLink.setText(str);
                dialog.dismiss();
                break;
        }
    }
    public void g(Date date) {
        switch (this.f1440a) {
            case 2:
                h hVar = (h) this.f1441b;
                SearchFilterViewModel searchFilterViewModel = hVar.f1438b;
                searchFilterViewModel.getFilterModel().f1455a = com.ledger.jz.setting.cycle.m.o(date);
                SearchFilterActivity searchFilterActivity = hVar.c;
                searchFilterActivity.mBinding.tvDateStart.setText(o1.h.v(searchFilterViewModel.getFilterModel().f1455a.getTime()));
                searchFilterActivity.mBinding.tvDateStart.setTextColor(com.ledger.jz.core.util.c.d(searchFilterActivity.getActivity()));
                break;
            default:
                h hVar2 = (h) this.f1441b;
                SearchFilterViewModel searchFilterViewModel2 = hVar2.f1438b;
                searchFilterViewModel2.getFilterModel().f1456b = com.ledger.jz.setting.cycle.m.n(date);
                SearchFilterActivity searchFilterActivity2 = hVar2.c;
                searchFilterActivity2.mBinding.tvDateEnd.setText(o1.h.v(searchFilterViewModel2.getFilterModel().f1456b.getTime()));
                searchFilterActivity2.mBinding.tvDateEnd.setTextColor(com.ledger.jz.core.util.c.d(searchFilterActivity2.getActivity()));
                break;
        }
    }
}
