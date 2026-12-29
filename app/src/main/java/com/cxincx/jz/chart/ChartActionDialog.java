package com.cxincx.jz.chart;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import androidx.annotation.NonNull;
import com.cxincx.base.activity.BaseBottomSheetDialog;
import com.cxincx.base.activity.BaseViewModel;
import com.cxincx.jz.databinding.ChartActionDialogBinding;

/* JADX INFO: loaded from: classes3.dex */
public class ChartActionDialog extends BaseBottomSheetDialog<BaseViewModel> {
    public static final int BALANCE = 3;
    public static final int INCOME = 2;
    public static final int ITEM_TYPE = 0;
    public static final int SPEEDING = 1;
    public ChartActionDialogBinding mBinding;
    public final b mCallback;
    public final String mTitle;
    public final int mType;

    public ChartActionDialog(@NonNull Context context, int i10, String str, b bVar) {
        super(context, null);
        this.mCallback = bVar;
        this.mType = i10;
        this.mTitle = str;
    }
    public View inflateLayoutView(@NonNull LayoutInflater layoutInflater) {
        ChartActionDialogBinding chartActionDialogBindingInflate = ChartActionDialogBinding.inflate(layoutInflater);
        this.mBinding = chartActionDialogBindingInflate;
        return chartActionDialogBindingInflate.getRoot();
    }
    public void initView(View view, BaseViewModel baseViewModel) {
        String string;
        int i10 = 2;
        int i11 = 1;
        int i12 = 0;
        this.mBinding.tvTitle.setText(this.mTitle);
        int i13 = this.mType;
        int i14 = 3;
        if (i13 == 3) {
            this.mBinding.tvAction2.setVisibility(0);
            this.mBinding.tvAction1.setText(getString(com.cxincx.jz.R.string.chart_action_1, "支出"));
            this.mBinding.tvAction2.setText(getString(com.cxincx.jz.R.string.chart_action_1, "收入"));
            this.mBinding.tvAction1.setOnClickListener(new a(this, i12));
            this.mBinding.tvAction2.setOnClickListener(new a(this, i11));
        } else {
            if (i13 == 1) {
                string = getString(com.cxincx.jz.R.string.chart_action_1, "支出");
            } else {
                string = i13 == 2 ? getString(com.cxincx.jz.R.string.chart_action_1, "收入") : getString(com.cxincx.jz.R.string.chart_action_1, "小类");
            }
            this.mBinding.tvAction1.setText(string);
            this.mBinding.tvAction1.setOnClickListener(new a(this, i10));
        }
        this.mBinding.tvActionDetail.setOnClickListener(new a(this, i14));
        this.mBinding.tvCancel.setOnClickListener(new a(this, 4));
    }
    public BaseViewModel initViewModel() {
        return null;
    }
}
