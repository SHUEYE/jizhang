package com.ledger.jz.detail;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import androidx.annotation.NonNull;
import com.ledger.base.activity.BaseBottomSheetDialog;
import com.ledger.base.activity.BaseViewModel;
import com.ledger.jz.base.XXBaseActivity;
import com.ledger.jz.databinding.DetailBatchEditDialogBinding;
import com.ledger.jz.entity.DetailEntity;
import com.hjq.toast.Toaster;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class DetailMergeEditDialog extends BaseBottomSheetDialog<BaseViewModel> {
    public DetailBatchEditDialogBinding mBinding;
    public HashMap<Integer, List<Long>> mHashMap;

    public DetailMergeEditDialog(@NonNull Context context, Bundle bundle) {
        super(context, bundle);
        this.mHashMap = new HashMap<>();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void doMerge(XXBaseActivity<?> xXBaseActivity, int i10, List<Long> list) {
        xXBaseActivity.showLoadingDialog(com.ledger.jz.R.string.doing);
        com.ledger.jz.core.util.g.a(new l0(xXBaseActivity, i10, list));
    }

    public static void merge(Context context, int i10, List<Long> list) {
        if (list == null || list.size() < 2) {
            Toaster.show(com.ledger.jz.R.string.detail_merge_error);
        } else {
            com.ledger.jz.widget.dialog.d.g(context, com.ledger.jz.R.string.detail_merge, com.ledger.jz.R.string.detail_merge_msg, com.ledger.jz.R.string.action_confirm, new com.ledger.jz.account.r0(context, i10, list));
        }
    }

    public static DetailMergeEditDialog showDialog(XXBaseActivity<?> xXBaseActivity, HashMap<Integer, List<Long>> map) {
        DetailMergeEditDialog detailMergeEditDialog = new DetailMergeEditDialog(xXBaseActivity, null);
        detailMergeEditDialog.setHashMap(map);
        detailMergeEditDialog.show();
        return detailMergeEditDialog;
    }
    public View inflateLayoutView(@NonNull LayoutInflater layoutInflater) {
        DetailBatchEditDialogBinding detailBatchEditDialogBindingInflate = DetailBatchEditDialogBinding.inflate(layoutInflater);
        this.mBinding = detailBatchEditDialogBindingInflate;
        return detailBatchEditDialogBindingInflate.getRoot();
    }
    public void initView(View view, BaseViewModel baseViewModel) {
        int i10 = 3;
        int i11 = 1;
        int i12 = 2;
        int i13 = 0;
        if (this.mHashMap == null) {
            dismiss();
            return;
        }
        this.mBinding.tvTip.setText(com.ledger.jz.R.string.batch_merge_dialog_title);
        if (this.mHashMap.containsKey(0)) {
            this.mBinding.tvSpeeding.setVisibility(0);
            this.mBinding.tvSpeeding.setText(getString(com.ledger.jz.R.string.batch_edit_item, Integer.valueOf(this.mHashMap.get(0).size()), DetailEntity.i(0)));
            this.mBinding.tvSpeeding.setOnClickListener(new Detail_K0(this, i13));
        } else {
            this.mBinding.tvSpeeding.setVisibility(8);
        }
        if (this.mHashMap.containsKey(1)) {
            this.mBinding.tvIncome.setVisibility(0);
            this.mBinding.tvIncome.setText(getString(com.ledger.jz.R.string.batch_edit_item, Integer.valueOf(this.mHashMap.get(1).size()), DetailEntity.i(1)));
            this.mBinding.tvIncome.setOnClickListener(new Detail_K0(this, i11));
        } else {
            this.mBinding.tvIncome.setVisibility(8);
        }
        if (this.mHashMap.containsKey(2)) {
            this.mBinding.tvTransfer.setVisibility(0);
            this.mBinding.tvTransfer.setText(getString(com.ledger.jz.R.string.batch_edit_item, Integer.valueOf(this.mHashMap.get(2).size()), DetailEntity.i(2)));
            this.mBinding.tvTransfer.setOnClickListener(new Detail_K0(this, i12));
        } else {
            this.mBinding.tvTransfer.setVisibility(8);
        }
        if (!this.mHashMap.containsKey(3)) {
            this.mBinding.tvBorrow.setVisibility(8);
            return;
        }
        this.mBinding.tvBorrow.setVisibility(0);
        this.mBinding.tvBorrow.setText(getString(com.ledger.jz.R.string.batch_edit_item, Integer.valueOf(this.mHashMap.get(3).size()), DetailEntity.i(3)));
        this.mBinding.tvBorrow.setOnClickListener(new Detail_K0(this, i10));
    }
    public BaseViewModel initViewModel() {
        return null;
    }

    public void setHashMap(HashMap<Integer, List<Long>> map) {
        this.mHashMap = map;
    }
}
