package com.ledger.jz.detail.selector.base;

import com.ledger.base.activity.BaseViewModel;
import com.ledger.jz.base.XxLoadingActivity;
import kotlin.reflect.w;

/* JADX INFO: loaded from: classes3.dex */
public abstract class SelectDialogWrapLoadingActivity<ViewModel extends BaseViewModel> extends XxLoadingActivity<ViewModel> {
    public BaseSelectDialog<?> mSelectDialog;

    public void closeSelectDialog() {
        BaseSelectDialog<?> baseSelectDialog = this.mSelectDialog;
        if (baseSelectDialog == null || !baseSelectDialog.isShowing()) {
            return;
        }
        this.mSelectDialog.dismiss();
    }
    public void onDestroy() {
        super.onDestroy();
        closeSelectDialog();
        this.mSelectDialog = null;
    }
    public void onStart() {
        super.onStart();
        BaseSelectDialog<?> baseSelectDialog = this.mSelectDialog;
        if (baseSelectDialog == null || !baseSelectDialog.isShowing()) {
            return;
        }
        w.E("refresh select dialog");
        this.mSelectDialog.refreshData();
    }
}
