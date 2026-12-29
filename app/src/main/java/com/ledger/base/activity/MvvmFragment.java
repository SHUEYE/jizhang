package com.ledger.base.activity;

import android.os.Bundle;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.ledger.base.activity.BaseViewModel;

/* JADX INFO: loaded from: classes3.dex */
public abstract class MvvmFragment<ViewModel extends BaseViewModel> extends BaseFragment {
    public boolean mCanLazyLoad = false;
    public ViewModel mViewModel;

    public void lazyLoad() {
        if (isLazyLoad() && this.mCanLazyLoad && getUserVisibleHint()) {
            this.mCanLazyLoad = false;
            ViewModel viewmodel = this.mViewModel;
            if (viewmodel != null) {
                viewmodel.loadData();
            }
        }
    }

    public ViewModel getViewModel() {
        return this.mViewModel;
    }
    public final void initView(View view) {
        ViewModel viewmodel;
        ViewModel viewmodel2 = (ViewModel) initViewModel();
        this.mViewModel = viewmodel2;
        if (viewmodel2 != null) {
            Bundle arguments = getArguments();
            if (arguments != null) {
                this.mViewModel.setArguments(arguments);
            } else {
                this.mViewModel.onNoArguments();
            }
        }
        initView(view, this.mViewModel);
        if (isLazyLoad() || (viewmodel = this.mViewModel) == null) {
            return;
        }
        viewmodel.loadData();
    }

    public abstract void initView(View view, ViewModel viewmodel);

    public abstract ViewModel initViewModel();

    public boolean isLazyLoad() {
        return false;
    }
    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.mCanLazyLoad = true;
        lazyLoad();
    }
    public void setUserVisibleHint(boolean z4) {
        super.setUserVisibleHint(z4);
        if (z4) {
            lazyLoad();
        }
    }
}
