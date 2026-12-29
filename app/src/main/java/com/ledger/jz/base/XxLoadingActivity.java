package com.ledger.jz.base;

import android.R;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AnimationUtils;
import android.widget.FrameLayout;
import androidx.core.widget.ContentLoadingProgressBar;
import com.ledger.base.activity.BaseViewModel;

/* JADX INFO: loaded from: classes3.dex */
public abstract class XxLoadingActivity<ViewModel extends BaseViewModel> extends XxActivity<ViewModel> {
    public ContentLoadingProgressBar mContentLoadingProgressBar;
    public View mContentView;

    public void dismissContentLoading() {
        this.mContentLoadingProgressBar.hide();
        if (this.mContentView.getVisibility() != 0) {
            this.mContentView.setVisibility(0);
            this.mContentView.startAnimation(AnimationUtils.loadAnimation(this, R.anim.fade_in));
        }
    }
    public View getAppBarLiftTargetView(View view) {
        return this.mContentView;
    }

    public void initContentLoadingRootView(FrameLayout frameLayout) {
    }
    public void initFitsSystemView(View view) {
        u2.b.b(0, this.mContentView);
    }
    public void setContentView(int i10) {
        setContentView(getLayoutInflater().inflate(i10, (ViewGroup) null));
    }
    public void setContentView(View view) {
        this.mContentView = view;
        FrameLayout frameLayout = new FrameLayout(this);
        frameLayout.setId(com.ledger.jz.R.id.content_root);
        frameLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        frameLayout.addView(this.mContentView);
        ContentLoadingProgressBar contentLoadingProgressBar = (ContentLoadingProgressBar) getLayoutInflater().inflate(com.ledger.jz.R.layout.widget_loading_content, (ViewGroup) frameLayout, false);
        this.mContentLoadingProgressBar = contentLoadingProgressBar;
        frameLayout.addView(contentLoadingProgressBar);
        initContentLoadingRootView(frameLayout);
        super.setContentView(frameLayout);
        this.mContentView.setVisibility(4);
        showContentLoading();
    }

    public void showContentLoading() {
        this.mContentLoadingProgressBar.show();
    }
}
