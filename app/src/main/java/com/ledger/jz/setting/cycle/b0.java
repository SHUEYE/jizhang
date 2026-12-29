package com.ledger.jz.setting.cycle;

import android.content.DialogInterface;
import com.ledger.jz.setting.cycle.vm.InstallmentDetailViewModel;

/* JADX INFO: loaded from: classes3.dex */
public final class b0 implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ InstallmentDetailActivity f2163a;

    public b0(InstallmentDetailActivity installmentDetailActivity) {
        this.f2163a = installmentDetailActivity;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v2, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r2v1, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public final void onClick(DialogInterface dialogInterface, int i10) {
        InstallmentDetailActivity installmentDetailActivity = this.f2163a;
        ((InstallmentDetailViewModel) installmentDetailActivity.getViewModel()).resetAmount();
        installmentDetailActivity.mAdapter.notifyDataSetChanged();
        installmentDetailActivity.mHeaderBinding.tvTitle.setText(((InstallmentDetailViewModel) installmentDetailActivity.getViewModel()).getTitle());
    }
}
