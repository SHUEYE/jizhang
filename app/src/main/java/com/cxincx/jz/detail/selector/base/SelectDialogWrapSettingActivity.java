package com.cxincx.jz.detail.selector.base;

import androidx.fragment.app.Fragment;
import com.cxincx.base.activity.BaseViewModel;
import com.cxincx.jz.base.XxSettingActivity;
import java.util.List;
import kotlin.reflect.w;

/* JADX INFO: loaded from: classes3.dex */
public abstract class SelectDialogWrapSettingActivity<ViewModel extends BaseViewModel> extends XxSettingActivity<ViewModel> {
    public BaseSelectDialog<?> mSelectDialog;

    public void closeFragmentSelectDialog() {
        List<Fragment> fragments = getSupportFragmentManager().getFragments();
        if (k0.a.C(fragments)) {
            for (Fragment fragment : fragments) {
                if (fragment instanceof SelectDialogWrapFragment) {
                    ((SelectDialogWrapFragment) fragment).closeSelectDialog();
                }
            }
        }
    }

    public void closeSelectDialog() {
        BaseSelectDialog<?> baseSelectDialog = this.mSelectDialog;
        if (baseSelectDialog == null || !baseSelectDialog.isShowing()) {
            return;
        }
        this.mSelectDialog.dismiss();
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
