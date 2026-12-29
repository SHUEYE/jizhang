package com.ledger.jz.base;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.ViewCompat;
import com.ledger.base.activity.BaseViewModel;
import com.ledger.jz.databinding.BaseSettingActivityBinding;
import com.google.android.material.appbar.MaterialToolbar;

/* JADX INFO: loaded from: classes3.dex */
public abstract class XxSettingActivity<ViewModel extends BaseViewModel> extends XXBaseActivity<ViewModel> {
    public BaseSettingActivityBinding mRootBinding;
    public MaterialToolbar mToolbar;
    public void setContentView(int i10) {
        setContentView(LayoutInflater.from(this).inflate(i10, (ViewGroup) null));
    }
    public void setContentView(View view) {
        /* EdgeToEdge handled by theme */
        BaseSettingActivityBinding baseSettingActivityBindingInflate = BaseSettingActivityBinding.inflate(getLayoutInflater());
        this.mRootBinding = baseSettingActivityBindingInflate;
        this.mToolbar = baseSettingActivityBindingInflate.toolbar;
        baseSettingActivityBindingInflate.scrollView.addView(view, -1, -2);
        super.setContentView(this.mRootBinding.getRoot());
        setSupportActionBar(this.mToolbar);
        if (useBottomBar()) {
            this.mRootBinding.bottomBar.setVisibility(0);
        }
        ViewCompat.setOnApplyWindowInsetsListener(this.mRootBinding.getRoot(), (v, insets) -> { new d(this).i(insets.getInsets(androidx.core.view.WindowInsetsCompat.Type.systemBars())); return insets; });
    }

    public boolean useBottomBar() {
        return false;
    }
}
