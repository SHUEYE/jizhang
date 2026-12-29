package com.cxincx.jz.setting.export;

import android.view.View;
import com.cxincx.jz.detail.selector.AccountSelectDialog;
import com.cxincx.jz.detail.selector.base.SelectDialogWrapLoadingActivity;
import com.cxincx.jz.setting.export.vm.ImportAccountViewModel;

/* JADX INFO: loaded from: classes3.dex */
public final class i implements com.yanzhenjie.recyclerview.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ImportAccountActivity f2252a;

    public i(ImportAccountActivity importAccountActivity) {
        this.f2252a = importAccountActivity;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public final void e(int i10, View view) {
        ImportAccountActivity importAccountActivity = this.f2252a;
        ((ImportAccountViewModel) importAccountActivity.getViewModel()).setCurrentPosition(i10);
        ((SelectDialogWrapLoadingActivity) importAccountActivity).mSelectDialog = AccountSelectDialog.showDialog(importAccountActivity.getActivity(), importAccountActivity.mAdapter.getItem(i10).f9033b, s4.a.f8964e, new h(this));
    }
}
