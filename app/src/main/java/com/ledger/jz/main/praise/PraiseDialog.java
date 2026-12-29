package com.ledger.jz.main.praise;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import androidx.annotation.NonNull;
import com.ledger.base.activity.BaseBottomSheetDialog;
import com.ledger.base.activity.BaseViewModel;
import com.ledger.jz.databinding.MainPraiseDialogBinding;
import com.ledger.jz.widget.dialog.e;
import v2.a;

/* JADX INFO: loaded from: classes3.dex */
public class PraiseDialog extends BaseBottomSheetDialog<BaseViewModel> {
    public MainPraiseDialogBinding mBinding;
    public a mCancelClickListener;

    public PraiseDialog(@NonNull Context context, Bundle bundle) {
        super(context, bundle);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void close() {
        a aVar = this.mCancelClickListener;
        if (aVar != null) {
            aVar.l(0, null);
        }
        dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void feedback() {
        e eVar = new e(getContext());
        eVar.f2477b = "反馈";
        eVar.c = "请输入反馈内容，我们会及时跟进";
        eVar.f2480h = 200;
        eVar.f2479f = "提交";
        eVar.f2484l = new l5.a(12, this);
        eVar.g = "取消";
        eVar.f2482j = true;
        eVar.f2483k = true;
        eVar.a();
    }
    public View inflateLayoutView(@NonNull LayoutInflater layoutInflater) {
        MainPraiseDialogBinding mainPraiseDialogBindingInflate = MainPraiseDialogBinding.inflate(layoutInflater);
        this.mBinding = mainPraiseDialogBindingInflate;
        return mainPraiseDialogBindingInflate.getRoot();
    }
    public void initView(View view, BaseViewModel baseViewModel) {
        this.mBinding.btnCancel.setOnClickListener(new v3.a(this, 0));
        this.mBinding.btnConfirm.setOnClickListener(new v3.a(this, 1));
        this.mBinding.btnFeedback.setOnClickListener(new v3.a(this, 2));
    }
    public BaseViewModel initViewModel() {
        return null;
    }

    public void setCancelClickListener(a aVar) {
        this.mCancelClickListener = aVar;
    }
}
