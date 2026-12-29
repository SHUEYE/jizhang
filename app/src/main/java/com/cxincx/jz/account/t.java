package com.cxincx.jz.account;

import android.content.DialogInterface;
import com.cxincx.jz.account.vm.AccountDetailCheckViewModel;
import com.cxincx.jz.account.vm.AccountEditViewModel;
import com.cxincx.jz.entity.ConfigEntity;

/* JADX INFO: loaded from: classes3.dex */
public final class t implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1192a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f1193b;

    public /* synthetic */ t(int i10, Object obj) {
        this.f1192a = i10;
        this.f1193b = obj;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v4, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r4v12, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r4v15, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r4v21, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public final void onClick(DialogInterface dialogInterface, int i10) {
        switch (this.f1192a) {
            case 0:
                c4.a aVar = (c4.a) this.f1193b;
                AccountDetailCheckActivity accountDetailCheckActivity = (AccountDetailCheckActivity) aVar.c;
                accountDetailCheckActivity.mBinding.tvTitle.performHapticFeedback(3);
                if (i10 == 3) {
                    accountDetailCheckActivity.showConfirmDialog(true);
                } else if (i10 != 4) {
                    AccountDetailCheckViewModel accountDetailCheckViewModel = (AccountDetailCheckViewModel) aVar.f329b;
                    if (i10 != accountDetailCheckViewModel.getCurrentMode()) {
                        accountDetailCheckViewModel.setCurrentMode(i10);
                        accountDetailCheckActivity.updateTitle();
                        accountDetailCheckActivity.updateView(accountDetailCheckViewModel);
                    }
                } else {
                    accountDetailCheckActivity.showConfirmDialog(false);
                }
                break;
            case 1:
                a0 a0Var = (a0) this.f1193b;
                AccountEditActivity accountEditActivity = a0Var.c;
                if (((AccountEditViewModel) accountEditActivity.getViewModel()).getEntity().repayDayType != i10) {
                    accountEditActivity.mBinding.tvRepayType.setText(a0Var.f1129b[i10]);
                    ((AccountEditViewModel) accountEditActivity.getViewModel()).getEntity().repayDayType = i10;
                    ((AccountEditViewModel) accountEditActivity.getViewModel()).getEntity().repayDate = 1;
                    accountEditActivity.updateRepayType();
                }
                break;
            case 2:
                a0 a0Var2 = (a0) this.f1193b;
                a0Var2.c.mBinding.tvRepayNotify.setText(a0Var2.f1129b[i10]);
                ((AccountEditViewModel) a0Var2.c.getViewModel()).getEntity().notifyType = i10;
                break;
            case 3:
                ((AccountEditActivity) this.f1193b).doSaveVip();
                break;
            case 4:
                b0 b0Var = (b0) this.f1193b;
                b0Var.f1139b.getEntity().expireShowOnly = i10 == 1;
                AccountExpireNotifyActivity accountExpireNotifyActivity = b0Var.c;
                accountExpireNotifyActivity.mBinding.tvType.setText(accountExpireNotifyActivity.getResources().getStringArray(com.cxincx.jz.R.array.account_create_expire_ckb_simple)[i10]);
                break;
            case 5:
                ConfigEntity configEntityS = com.cxincx.jz.core.state.d.s();
                configEntityS.accountSort = i10;
                com.cxincx.jz.core.db.h.n(ConfigEntity.class).j(configEntityS);
                ((p0) this.f1193b).f1182b.updateView();
                break;
            default:
                u0 u0Var = (u0) this.f1193b;
                u0Var.f1200b.setType(i10);
                CreditManageFeeActivity creditManageFeeActivity = u0Var.c;
                creditManageFeeActivity.updateType();
                creditManageFeeActivity.updatePreview();
                break;
        }
    }
}
