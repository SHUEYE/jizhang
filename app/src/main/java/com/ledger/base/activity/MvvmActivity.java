package com.ledger.base.activity;

import android.content.Intent;
import android.os.Bundle;
import androidx.annotation.NonNull;
import com.ledger.base.activity.BaseViewModel;

/* JADX INFO: loaded from: classes3.dex */
public abstract class MvvmActivity<ViewModel extends BaseViewModel> extends BaseActivity {
    public ViewModel mViewModel;

    public boolean checkViewModel(ViewModel viewmodel) {
        return true;
    }

    public ViewModel getViewModel() {
        return this.mViewModel;
    }
    public final void initView(Bundle bundle) {
        ViewModel viewmodel = (ViewModel) initViewModel(bundle);
        this.mViewModel = viewmodel;
        if (viewmodel != null) {
            Bundle extras = getIntent().getExtras();
            if (extras != null) {
                this.mViewModel.setArguments(extras);
            } else {
                this.mViewModel.onNoArguments();
            }
            if (bundle != null) {
                this.mViewModel.onRestoreInstanceState(bundle);
            }
        }
        if (!checkViewModel(this.mViewModel)) {
            finish();
            return;
        }
        initView(this.mViewModel);
        ViewModel viewmodel2 = this.mViewModel;
        if (viewmodel2 != null) {
            viewmodel2.loadData();
        }
    }

    public abstract void initView(ViewModel viewmodel);

    public abstract ViewModel initViewModel(Bundle bundle);
    public void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
    }
    public void onSaveInstanceState(@NonNull Bundle bundle) {
        super.onSaveInstanceState(bundle);
        ViewModel viewmodel = this.mViewModel;
        if (viewmodel != null) {
            viewmodel.onSaveInstanceState(bundle);
        }
    }
}
