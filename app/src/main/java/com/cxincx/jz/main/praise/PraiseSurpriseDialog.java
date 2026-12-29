package com.cxincx.jz.main.praise;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import androidx.annotation.NonNull;
import com.cxincx.base.activity.BaseBottomSheetDialog;
import com.cxincx.base.activity.BaseViewModel;
import com.cxincx.jz.databinding.MainPraiseSurpriseDialogBinding;
import com.cxincx.jz.setting.type.g;

/* JADX INFO: loaded from: classes3.dex */
public class PraiseSurpriseDialog extends BaseBottomSheetDialog<BaseViewModel> {
    public MainPraiseSurpriseDialogBinding mBinding;

    public PraiseSurpriseDialog(@NonNull Context context, Bundle bundle) {
        super(context, bundle);
    }
    public View inflateLayoutView(@NonNull LayoutInflater layoutInflater) {
        MainPraiseSurpriseDialogBinding mainPraiseSurpriseDialogBindingInflate = MainPraiseSurpriseDialogBinding.inflate(layoutInflater);
        this.mBinding = mainPraiseSurpriseDialogBindingInflate;
        return mainPraiseSurpriseDialogBindingInflate.getRoot();
    }
    public void initView(View view, BaseViewModel baseViewModel) {
        this.mBinding.btnConfirm.setOnClickListener(new g(11, this));
    }
    public BaseViewModel initViewModel() {
        return null;
    }
}
