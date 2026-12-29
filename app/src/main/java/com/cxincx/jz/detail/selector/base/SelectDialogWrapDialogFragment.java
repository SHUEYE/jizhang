package com.cxincx.jz.detail.selector.base;

import com.cxincx.base.activity.BaseBottomSheetDialogFragment;
import com.cxincx.base.activity.BaseViewModel;
import kotlin.reflect.w;

/* JADX INFO: loaded from: classes3.dex */
public abstract class SelectDialogWrapDialogFragment extends BaseBottomSheetDialogFragment<BaseViewModel> {
    public BaseSelectDialog<?> mSelectDialog;

    public void closeSelectDialog() {
        BaseSelectDialog<?> baseSelectDialog = this.mSelectDialog;
        if (baseSelectDialog == null || !baseSelectDialog.isShowing()) {
            return;
        }
        this.mSelectDialog.dismiss();
    }
    public BaseViewModel initViewModel() {
        return null;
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
