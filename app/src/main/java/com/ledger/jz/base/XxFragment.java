package com.ledger.jz.base;

import com.ledger.base.activity.BaseViewModel;
import com.ledger.base.activity.MvvmFragment;

/* JADX INFO: loaded from: classes3.dex */
public abstract class XxFragment<ViewModel extends BaseViewModel> extends MvvmFragment<ViewModel> {
    public XXBaseActivity<?> getXxActivity() {
        return (XXBaseActivity) getActivity();
    }
}
