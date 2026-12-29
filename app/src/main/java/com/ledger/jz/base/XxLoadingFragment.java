package com.ledger.jz.base;

import android.R;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AnimationUtils;
import android.widget.FrameLayout;
import androidx.core.widget.ContentLoadingProgressBar;
import com.ledger.base.activity.BaseViewModel;

/* JADX INFO: loaded from: classes3.dex */
public abstract class XxLoadingFragment<ViewModel extends BaseViewModel> extends XxFragment<ViewModel> {
    public ContentLoadingProgressBar mContentLoadingProgressBar;
    public View mContentView;

    public void dismissContentLoading() {
        this.mContentLoadingProgressBar.hide();
        if (this.mContentView.getVisibility() != 0) {
            this.mContentView.setVisibility(0);
            this.mContentView.startAnimation(AnimationUtils.loadAnimation(getContext(), R.anim.fade_in));
        }
    }
    public void setContentView(View view) {
        this.mContentView = view;
        FrameLayout frameLayout = new FrameLayout(getContext());
        frameLayout.setId(com.ledger.jz.R.id.content_root);
        frameLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        frameLayout.addView(this.mContentView);
        ContentLoadingProgressBar contentLoadingProgressBar = (ContentLoadingProgressBar) getLayoutInflater().inflate(com.ledger.jz.R.layout.widget_loading_content, (ViewGroup) frameLayout, false);
        this.mContentLoadingProgressBar = contentLoadingProgressBar;
        frameLayout.addView(contentLoadingProgressBar);
        super.setContentView(frameLayout);
        this.mContentView.setVisibility(4);
        this.mContentLoadingProgressBar.show();
    }

    public void showContentLoading() {
        this.mContentLoadingProgressBar.show();
    }
}
