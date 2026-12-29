package com.cxincx.jz.base;

import com.cxincx.base.activity.BaseViewModel;
import com.cxincx.base.activity.MvvmFragment;

/* JADX INFO: loaded from: classes3.dex */
public abstract class XxFragment<ViewModel extends BaseViewModel> extends MvvmFragment<ViewModel> {
    public XXBaseActivity<?> getXxActivity() {
        return (XXBaseActivity) getActivity();
    }
}
