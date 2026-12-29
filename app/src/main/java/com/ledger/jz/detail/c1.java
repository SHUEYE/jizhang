package com.ledger.jz.detail;

import android.view.View;
import com.ledger.jz.detail.vm.DetailSplitViewModel;

/* JADX INFO: loaded from: classes3.dex */
public final class c1 implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ DetailSplitViewModel f1336a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ DetailSplitActivity f1337b;

    public c1(DetailSplitActivity detailSplitActivity, DetailSplitViewModel detailSplitViewModel) {
        this.f1337b = detailSplitActivity;
        this.f1336a = detailSplitViewModel;
    }
    public final void onClick(View view) {
        DetailSplitViewModel detailSplitViewModel = this.f1336a;
        detailSplitViewModel.getSplitModels().add(detailSplitViewModel.createSplit());
        DetailSplitActivity detailSplitActivity = this.f1337b;
        int size = detailSplitActivity.mAdapter.getData().size() - 1;
        detailSplitActivity.mAdapter.notifyItemInserted(size);
        detailSplitActivity.mBinding.rvList.scrollToPosition(size);
        detailSplitActivity.updateView();
    }
}
