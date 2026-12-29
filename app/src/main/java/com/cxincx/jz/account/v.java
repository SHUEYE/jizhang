package com.cxincx.jz.account;

import android.view.View;
import com.cxincx.jz.detail.DetailCreateStarter;
import com.cxincx.jz.entity.DetailEntity;

/* JADX INFO: loaded from: classes3.dex */
public final class v implements com.cxincx.base.adapter.e, com.cxincx.base.adapter.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AccountDetailCheckActivity f1201a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [com.cxincx.jz.account.AccountDetailCheckActivity.updateView(com.cxincx.jz.account.vm.AccountDetailCheckViewModel):void] */
    public /* synthetic */ v(AccountDetailCheckActivity accountDetailCheckActivity) {
        this.f1201a = accountDetailCheckActivity;
    }
    public void k(View view, int i10, Object obj, int i11) {
        DetailCreateStarter.startToEdit(this.f1201a.getActivity(), (DetailEntity) obj);
    }
    public boolean n(int i10, int i11, Object obj) {
        this.f1201a.showDeleteItemDialog((DetailEntity) obj);
        return true;
    }
}
