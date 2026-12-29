package com.ledger.jz.account.vm;

import android.content.DialogInterface;
import com.ledger.jz.entity.AccountEntity;
import com.hjq.toast.Toaster;

/* JADX INFO: loaded from: classes3.dex */
public final class h implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1215a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AccountDetailViewModel f1216b;

    public /* synthetic */ h(AccountDetailViewModel accountDetailViewModel, int i10) {
        this.f1215a = i10;
        this.f1216b = accountDetailViewModel;
    }
    public final void onClick(DialogInterface dialogInterface, int i10) {
        switch (this.f1215a) {
            case 0:
                this.f1216b.markRepay();
                break;
            default:
                AccountDetailViewModel accountDetailViewModel = this.f1216b;
                accountDetailViewModel.mAccountEntity.repayMark = 0L;
                com.ledger.jz.core.db.h.n(AccountEntity.class).j(accountDetailViewModel.mAccountEntity);
                da.e.b().e(new z2.e());
                Toaster.show(com.ledger.jz.R.string.account_credit_repay_mark_tip_cancel);
                break;
        }
    }
}
