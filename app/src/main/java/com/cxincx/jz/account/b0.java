package com.cxincx.jz.account;

import android.view.View;
import com.cxincx.jz.account.vm.AccountExpireNotifyViewModel;
import com.hjq.toast.Toaster;
import java.util.Calendar;

/* JADX INFO: loaded from: classes3.dex */
public final class b0 implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1138a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AccountExpireNotifyViewModel f1139b;
    public final /* synthetic */ AccountExpireNotifyActivity c;

    public /* synthetic */ b0(AccountExpireNotifyActivity accountExpireNotifyActivity, AccountExpireNotifyViewModel accountExpireNotifyViewModel, int i10) {
        this.f1138a = i10;
        this.c = accountExpireNotifyActivity;
        this.f1139b = accountExpireNotifyViewModel;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v1, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r1v6, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public final void onClick(View view) {
        switch (this.f1138a) {
            case 0:
                com.cxincx.jz.widget.dialog.d.k(this.c.getActivity(), com.cxincx.jz.R.array.account_create_expire_ckb, new t(4, this));
                break;
            case 1:
                Calendar calendar = Calendar.getInstance();
                AccountExpireNotifyActivity accountExpireNotifyActivity = this.c;
                if (((AccountExpireNotifyViewModel) accountExpireNotifyActivity.getViewModel()).getEntity().expireDate != null) {
                    calendar.setTime(((AccountExpireNotifyViewModel) accountExpireNotifyActivity.getViewModel()).getEntity().expireDate);
                }
                com.cxincx.jz.widget.dialog.d.c(accountExpireNotifyActivity.getActivity(), calendar, new c0(this));
                break;
            default:
                AccountExpireNotifyActivity accountExpireNotifyActivity2 = this.c;
                boolean zIsChecked = accountExpireNotifyActivity2.mBinding.ckbOpen.c.isChecked();
                AccountExpireNotifyViewModel accountExpireNotifyViewModel = this.f1139b;
                if (!zIsChecked) {
                    accountExpireNotifyViewModel.getEntity().expireDate = null;
                } else if (accountExpireNotifyViewModel.getEntity().expireDate == null) {
                    Toaster.show(com.cxincx.jz.R.string.account_create_expire_error);
                }
                if (!accountExpireNotifyViewModel.canFreeUse()) {
                    o1.a.w(accountExpireNotifyActivity2, 45, new d(4, this), null, true);
                } else {
                    accountExpireNotifyViewModel.save();
                    accountExpireNotifyActivity2.finish();
                }
                break;
        }
    }
}
