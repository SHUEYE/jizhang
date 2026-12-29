package com.ledger.jz.chart;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import androidx.annotation.NonNull;
import com.ledger.base.activity.BaseBottomSheetDialog;
import com.ledger.jz.chart.vm.ChartSummaryViewModel;
import com.ledger.jz.databinding.ChartSummaryDialogBinding;
import kotlin.collections.z;

/* JADX INFO: loaded from: classes3.dex */
public class ChartSummaryDialog extends BaseBottomSheetDialog<ChartSummaryViewModel> {
    public ChartSummaryDialogBinding mBinding;
    public v2.b mListener;

    public ChartSummaryDialog(@NonNull Context context, Bundle bundle) {
        super(context, bundle);
    }

    /* JADX DEBUG: Method merged with bridge method: checkViewModel(Lcom/ledger/base/activity/BaseViewModel;)Z */
    public boolean checkViewModel(ChartSummaryViewModel chartSummaryViewModel) {
        return chartSummaryViewModel.getEntity() != null;
    }
    public View inflateLayoutView(@NonNull LayoutInflater layoutInflater) {
        ChartSummaryDialogBinding chartSummaryDialogBindingInflate = ChartSummaryDialogBinding.inflate(layoutInflater);
        this.mBinding = chartSummaryDialogBindingInflate;
        return chartSummaryDialogBindingInflate.getRoot();
    }

    /* JADX DEBUG: Method merged with bridge method: initView(Landroid/view/View;Lcom/ledger/base/activity/BaseViewModel;)V */
    public void initView(View view, ChartSummaryViewModel chartSummaryViewModel) {
        this.mBinding.toolbar.setTitle(getString(com.ledger.jz.R.string.chart_summary_title, chartSummaryViewModel.getEntity().key));
        int i10 = 4;
        this.mBinding.toolbar.setNavigationOnClickListener(new com.ledger.jz.book.a(i10, this));
        this.mBinding.btnSave.setOnClickListener(new c4.a(i10, this, chartSummaryViewModel));
        this.mBinding.edtValue.setText(chartSummaryViewModel.getEntity().value);
        if (TextUtils.isEmpty(chartSummaryViewModel.getEntity().value)) {
            z.o(this.mBinding.edtValue, getContext());
            this.mBinding.tvTime.setText(getString(com.ledger.jz.R.string.chart_summary_subtitle_create, o1.h.v(System.currentTimeMillis())));
        } else if (chartSummaryViewModel.getEntity().time > 0) {
            this.mBinding.tvTime.setText(getString(com.ledger.jz.R.string.chart_summary_subtitle, o1.h.x(chartSummaryViewModel.getEntity().time)));
        } else {
            this.mBinding.tvTime.setVisibility(8);
        }
    }

    /* JADX DEBUG: Method merged with bridge method: initViewModel()Lcom/ledger/base/activity/BaseViewModel; */
    public ChartSummaryViewModel initViewModel() {
        return new ChartSummaryViewModel();
    }
    public boolean isDefaultMatchParentHeight() {
        return true;
    }

    public void setListener(v2.b bVar) {
        this.mListener = bVar;
    }
}
