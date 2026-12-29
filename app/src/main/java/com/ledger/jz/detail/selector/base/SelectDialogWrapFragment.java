package com.ledger.jz.detail.selector.base;

import com.ledger.base.activity.BaseViewModel;
import com.ledger.jz.base.XxFragment;
import kotlin.reflect.w;

/* JADX INFO: loaded from: classes3.dex */
public abstract class SelectDialogWrapFragment<ViewModel extends BaseViewModel> extends XxFragment<ViewModel> {
    public BaseSelectDialog<?> mSelectDialog;

    public void closeSelectDialog() {
        BaseSelectDialog<?> baseSelectDialog = this.mSelectDialog;
        if (baseSelectDialog == null || !baseSelectDialog.isShowing()) {
            return;
        }
        this.mSelectDialog.dismiss();
    }

    public BaseSelectDialog<?> getSelectDialog() {
        return this.mSelectDialog;
    }
    public void onDestroy() {
        closeSelectDialog();
        this.mSelectDialog = null;
        super.onDestroy();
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
