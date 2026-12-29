package com.cxincx.jz.setting.export.widget;

import com.cxincx.jz.setting.auto.billparser.e;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.cxincx.base.activity.BaseActivity;
import com.cxincx.base.activity.BaseViewModel;
import com.cxincx.jz.databinding.ImportDetailAccountDialogBinding;
import com.cxincx.jz.detail.selector.base.SelectDialogWrapDialogFragment;
import com.cxincx.jz.entity.DetailEntity;
import com.hjq.toast.Toaster;
import com.cxincx.jz.core.util.c;
import t4.b;
import v2.a;

/* JADX INFO: loaded from: classes3.dex */
public class ImportAccountDialog extends SelectDialogWrapDialogFragment {
    public b mAccountParseModel;
    public ImportDetailAccountDialogBinding mBinding;
    public DetailEntity mDetailEntity;
    public a mListener;

    /* JADX INFO: Access modifiers changed from: private */
    public void save() {
        if (this.mDetailEntity.account.getTarget() == null || (!DetailEntity.w(this.mDetailEntity.detailType) && this.mDetailEntity.account2.getTarget() == null)) {
            Toaster.show(com.cxincx.jz.R.string.new_detail_tip_account_error);
            return;
        }
        e.k(this.mAccountParseModel.c, this.mDetailEntity.account.getTarget());
        if (!DetailEntity.w(this.mDetailEntity.detailType)) {
            e.k(this.mAccountParseModel.d, this.mDetailEntity.account2.getTarget());
        }
        a aVar = this.mListener;
        if (aVar != null) {
            aVar.l(0, 0);
        }
        dismiss();
    }

    public static void showDialog(BaseActivity baseActivity, DetailEntity detailEntity, a aVar) {
        ImportAccountDialog importAccountDialog = new ImportAccountDialog();
        importAccountDialog.mListener = aVar;
        importAccountDialog.mDetailEntity = detailEntity;
        importAccountDialog.mAccountParseModel = detailEntity.accountParseModel;
        importAccountDialog.show(baseActivity.getSupportFragmentManager(), "account_dialog");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateText() {
        this.mBinding.tvLeft.setText(this.mAccountParseModel.c);
        if (this.mDetailEntity.account.getTarget() != null) {
            this.mBinding.tvRight.setText(this.mDetailEntity.account.getTarget().name);
            this.mBinding.tvRight.setTextColor(c.i(getContext()));
        } else {
            this.mBinding.tvRight.setText(com.cxincx.jz.R.string.new_detail_no_type);
            this.mBinding.tvRight.setTextColor(c.g(getContext()));
        }
        if (DetailEntity.w(this.mDetailEntity.detailType)) {
            this.mBinding.layoutAccount2.setVisibility(8);
            return;
        }
        this.mBinding.layoutAccount2.setVisibility(0);
        this.mBinding.tvLeft2.setText(this.mAccountParseModel.d);
        if (this.mDetailEntity.account2.getTarget() != null) {
            this.mBinding.tvRight2.setText(this.mDetailEntity.account2.getTarget().name);
            this.mBinding.tvRight2.setTextColor(c.i(getContext()));
        } else {
            this.mBinding.tvRight2.setText(com.cxincx.jz.R.string.new_detail_no_type);
            this.mBinding.tvRight2.setTextColor(c.g(getContext()));
        }
    }
    public View inflateLayoutView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup) {
        ImportDetailAccountDialogBinding importDetailAccountDialogBindingInflate = ImportDetailAccountDialogBinding.inflate(layoutInflater, viewGroup, false);
        this.mBinding = importDetailAccountDialogBindingInflate;
        return importDetailAccountDialogBindingInflate.getRoot();
    }
    public void initView(View view, BaseViewModel baseViewModel) {
        if (this.mDetailEntity == null || this.mAccountParseModel == null) {
            dismiss();
            return;
        }
        updateText();
        this.mBinding.btnCancel.setOnClickListener(new v4.a(this, 0));
        this.mBinding.btnSave.setOnClickListener(new v4.a(this, 1));
        this.mBinding.layoutAccount.setOnClickListener(new v4.a(this, 2));
        this.mBinding.layoutAccount2.setOnClickListener(new v4.a(this, 3));
    }
}
