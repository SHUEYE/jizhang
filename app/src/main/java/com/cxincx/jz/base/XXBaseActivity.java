package com.cxincx.jz.base;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.cxincx.base.activity.BaseViewModel;
import com.cxincx.base.activity.MvvmActivity;
import com.cxincx.jz.widget.dialog.CommonLoadingDialog;
import kotlin.reflect.w;

/* JADX INFO: loaded from: classes3.dex */
public abstract class XXBaseActivity<ViewModel extends BaseViewModel> extends MvvmActivity<ViewModel> {
    public CommonLoadingDialog mLoadingDialog;
    private String mUiThemeKey;

    public void dismissLoadingDialog() {
        CommonLoadingDialog commonLoadingDialog = this.mLoadingDialog;
        if (commonLoadingDialog != null) {
            commonLoadingDialog.dismiss();
        }
    }

    /* JADX DEBUG: Method merged with bridge method: getActivity()Lcom/cxincx/base/activity/BaseActivity; */
    /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: com.cxincx.jz.base.XXBaseActivity<ViewModel extends com.cxincx.base.activity.BaseViewModel> */
    /* JADX WARN: Multi-variable type inference failed */
    public XXBaseActivity<?> getActivity() {
        return this;
    }

    public boolean isLoadingShowing() {
        CommonLoadingDialog commonLoadingDialog = this.mLoadingDialog;
        return commonLoadingDialog != null && commonLoadingDialog.isShowing();
    }
    public void onConfigurationChanged(@NonNull Configuration configuration) {
        super.onConfigurationChanged(configuration);
        if (u2.b.e(this, com.cxincx.jz.core.state.d.f9458n)) {
            w.x("setFontScale onConfigurationChanged");
            recreate();
        }
    }
    public void onCreate(@Nullable Bundle bundle) {
        View viewPeekDecorView;
        Context context;
        if (com.cxincx.jz.core.state.d.f9456l && f6.d.a()) {
            TypedArray typedArrayObtainStyledAttributes = obtainStyledAttributes(f6.d.f6278a);
            int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, 0);
            typedArrayObtainStyledAttributes.recycle();
            getTheme().applyStyle(resourceId, true);
            Window window = getWindow();
            Resources.Theme theme = (window == null || (viewPeekDecorView = window.peekDecorView()) == null || (context = viewPeekDecorView.getContext()) == null) ? null : context.getTheme();
            if (theme != null) {
                theme.applyStyle(resourceId, true);
            }
        }
        float f3 = com.cxincx.jz.core.state.d.f9458n;
        u2.b.e(getApplicationContext(), f3);
        u2.b.e(this, f3);
        com.cxincx.jz.ui.UiThemes.overlay(this);
        mUiThemeKey = com.cxincx.jz.ui.UiThemes.changeKey(this);
        super.onCreate(bundle);
    }
    public void onDestroy() {
        super.onDestroy();
        dismissLoadingDialog();
    }
    public void onResume() {
        super.onResume();
        if (!com.cxincx.jz.ui.UiThemes.changeKey(this).equals(mUiThemeKey)) { recreate(); return; }
        if (this instanceof XxSettingActivity && getClass().getName().startsWith("com.cxincx.jz.setting.auto.")) com.cxincx.jz.ui.UiAutoDashboard.compact((XxSettingActivity<?>)this);
        getWindow().getDecorView().post(() -> com.cxincx.jz.ui.UiThemes.polish(findViewById(android.R.id.content)));
        if (u2.b.e(this, com.cxincx.jz.core.state.d.f9458n)) {
            w.x("setFontScale onResume");
            recreate();
        }
    }

    public void showLoadingDialog(int i10) {
        if (isFinishingOrDestroyed()) {
            return;
        }
        if (this.mLoadingDialog == null) {
            this.mLoadingDialog = new CommonLoadingDialog(this);
        }
        this.mLoadingDialog.setTitle(getString(i10));
        this.mLoadingDialog.show();
    }

    public void updateLoadingDialog(int i10) {
        CommonLoadingDialog commonLoadingDialog = this.mLoadingDialog;
        if (commonLoadingDialog != null) {
            commonLoadingDialog.setTitle(i10);
        }
    }

    public void updateLoadingDialog(String str) {
        CommonLoadingDialog commonLoadingDialog = this.mLoadingDialog;
        if (commonLoadingDialog != null) {
            commonLoadingDialog.setTitle(str);
        }
    }
}
