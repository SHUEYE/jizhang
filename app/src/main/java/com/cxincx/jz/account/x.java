package com.cxincx.jz.account;

import android.view.View;
import com.cxincx.base.widget.DayPickerDialog;
import com.cxincx.jz.account.vm.AccountEditViewModel;
import com.cxincx.jz.detail.search.SearchFilterSelectActivity;
import com.cxincx.jz.entity.AccountEntity;
import com.hjq.toast.Toaster;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class x implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1236a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AccountEditViewModel f1237b;
    public final /* synthetic */ AccountEditActivity c;

    public /* synthetic */ x(AccountEditActivity accountEditActivity, AccountEditViewModel accountEditViewModel, int i10) {
        this.f1236a = i10;
        this.c = accountEditActivity;
        this.f1237b = accountEditViewModel;
    }
    public final void onClick(View view) {
        switch (this.f1236a) {
            case 0:
                AccountEditActivity accountEditActivity = this.c;
                accountEditActivity.startActivityForResult(SearchFilterSelectActivity.create(accountEditActivity.getActivity(), this.f1237b.getBookIds(), com.cxincx.jz.R.string.book, (long[]) null, 0), 1);
                break;
            case 1:
                AccountEditViewModel accountEditViewModel = this.f1237b;
                if (!accountEditViewModel.isLimitShared()) {
                    List<AccountEntity> shareAccountList = accountEditViewModel.getShareAccountList();
                    if (!k0.a.B(shareAccountList)) {
                        String[] strArr = new String[shareAccountList.size() + 1];
                        int i10 = 0;
                        strArr[0] = "无";
                        int size = shareAccountList.size();
                        while (i10 < size) {
                            int i11 = i10 + 1;
                            strArr[i11] = shareAccountList.get(i10).name;
                            i10 = i11;
                        }
                        com.cxincx.jz.widget.dialog.d.o(this.c.getActivity(), strArr, true, new com.cxincx.jz.setting.auto.accessibility.f(1, this, shareAccountList, false));
                    } else {
                        Toaster.show(com.cxincx.jz.R.string.account_create_credit_limit_share_empty);
                    }
                } else {
                    Toaster.show(com.cxincx.jz.R.string.account_create_credit_limit_share_tip);
                }
                break;
            case 2:
                int i12 = com.cxincx.jz.R.string.account_create_credit_billing;
                AccountEditActivity accountEditActivity2 = this.c;
                DayPickerDialog.showDialog(accountEditActivity2, accountEditActivity2.getString(i12), this.f1237b.getRepayDate().length, new b(5, this));
                break;
            default:
                AccountEditViewModel accountEditViewModel2 = this.f1237b;
                int i13 = accountEditViewModel2.getEntity().repayDayType;
                AccountEditActivity accountEditActivity3 = this.c;
                if (i13 != 1) {
                    DayPickerDialog.showDialog(accountEditActivity3, accountEditActivity3.getString(com.cxincx.jz.R.string.account_create_credit_repay), accountEditViewModel2.getRepayDate().length, new z(this, 1));
                } else {
                    DayPickerDialog.showDialog(accountEditActivity3, accountEditActivity3.getString(com.cxincx.jz.R.string.account_create_credit_repay2), accountEditViewModel2.getRepayDelay().length, new z(this, 0));
                }
                break;
        }
    }
}
