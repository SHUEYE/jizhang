package com.cxincx.jz.base;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.RecyclerView;
import com.cxincx.base.activity.BaseViewModel;
import com.cxincx.jz.databinding.BaseActivityWithTopbarBinding;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.appbar.MaterialToolbar;

/* JADX INFO: loaded from: classes3.dex */
public abstract class XxActivity<ViewModel extends BaseViewModel> extends XXBaseActivity<ViewModel> {
    public AppBarLayout mAppBarLayout;
    public FrameLayout mContentLayout;
    public CoordinatorLayout mRootView;
    public MaterialToolbar mToolbar;

    public View getAppBarLiftTargetView(View view) {
        return view;
    }

    public void initFitsSystemView(View view) {
        u2.b.b(0, view);
    }
    public void setContentView(int i10) {
        setContentView(LayoutInflater.from(this).inflate(i10, (ViewGroup) null));
    }
    public void setContentView(View view) {
        /* EdgeToEdge handled by theme */
        if (!useSystemActionBar()) {
            super.setContentView(view);
            return;
        }
        BaseActivityWithTopbarBinding baseActivityWithTopbarBindingInflate = BaseActivityWithTopbarBinding.inflate(getLayoutInflater());
        this.mRootView = baseActivityWithTopbarBindingInflate.getRoot();
        FrameLayout frameLayout = baseActivityWithTopbarBindingInflate.baseContentLayout;
        this.mContentLayout = frameLayout;
        this.mToolbar = baseActivityWithTopbarBindingInflate.toolbar;
        this.mAppBarLayout = baseActivityWithTopbarBindingInflate.appBarLayout;
        frameLayout.addView(view, -1, -1);
        super.setContentView(baseActivityWithTopbarBindingInflate.getRoot());
        setSupportActionBar(this.mToolbar);
        initFitsSystemView(view);
        View appBarLiftTargetView = getAppBarLiftTargetView(view);
        if (appBarLiftTargetView == null) {
            this.mAppBarLayout.setLiftable(false);
        } else if ((appBarLiftTargetView instanceof NestedScrollView) || (appBarLiftTargetView instanceof RecyclerView)) {
            this.mAppBarLayout.setLiftOnScrollTargetView(appBarLiftTargetView);
        }
    }

    public boolean useSystemActionBar() {
        return true;
    }
}
