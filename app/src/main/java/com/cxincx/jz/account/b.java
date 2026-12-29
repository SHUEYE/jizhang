package com.cxincx.jz.account;

import android.content.DialogInterface;
import android.content.Intent;
import android.view.View;
import android.view.animation.AnimationUtils;
import com.cxincx.jz.account.vm.AccountBalanceNotifyViewModel;
import com.cxincx.jz.account.vm.AccountDetailViewModel;
import com.cxincx.jz.account.vm.AccountEditViewModel;
import com.cxincx.jz.account.vm.CreditManageFeeViewModel;
import com.cxincx.jz.detail.selector.BookSelectDialog;
import com.cxincx.jz.detail.selector.base.SelectDialogWrapLoadingActivity;
import com.cxincx.jz.entity.AccountEntity;
import com.cxincx.jz.entity.CurrencyEntity;
import com.cxincx.jz.entity.DetailEntity;
import com.google.android.material.dialog.MaterialAlertDialogBuilder;
import java.util.Date;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class b implements l5.e, com.cxincx.jz.detail.base.k, v2.a, com.cxincx.jz.detail.widget.s, com.yanzhenjie.recyclerview.e, com.cxincx.jz.widget.q, com.cxincx.base.adapter.k, com.cxincx.jz.widget.dialog.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1136a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f1137b;

    public /* synthetic */ b(int i10, Object obj) {
        this.f1136a = i10;
        this.f1137b = obj;
    }
    public void a(boolean z4) {
        AccountDetailActivity accountDetailActivity = (AccountDetailActivity) this.f1137b;
        accountDetailActivity.mBinding.fab.setVisibility(8);
        accountDetailActivity.mBinding.fab.startAnimation(AnimationUtils.loadAnimation(accountDetailActivity.getActivity(), n2.a.anim_scale_out));
    }
    public void b(String str) {
        Intent intent = new Intent();
        intent.putExtra("result", str);
        AccountIconActivity accountIconActivity = (AccountIconActivity) this.f1137b;
        accountIconActivity.setResult(-1, intent);
        accountIconActivity.finish();
    }
    public void c(String str) {
        switch (this.f1136a) {
            case 0:
                a aVar = (a) this.f1137b;
                AccountBalanceNotifyViewModel accountBalanceNotifyViewModel = aVar.f1127b;
                accountBalanceNotifyViewModel.getEntity().amount = com.cxincx.jz.core.util.d.B(str);
                AccountBalanceNotifyActivity accountBalanceNotifyActivity = aVar.c;
                accountBalanceNotifyActivity.mBinding.tvAmount.setText(com.cxincx.jz.utils.b.a(accountBalanceNotifyViewModel.getEntity().amount));
                accountBalanceNotifyActivity.updatePreview();
                break;
            case 4:
                ((y) this.f1137b).f1239b.mBinding.tvLimit.setText(str);
                break;
            default:
                ((y) this.f1137b).f1239b.mBinding.tvAmount.setText(str);
                break;
        }
    }
    public void d(List list) {
    }

    /* JADX DEBUG: Multi-variable search result rejected for r3v4, resolved type: GroupModel */
    /* JADX WARN: Multi-variable type inference failed */
    public void e(int i10, View view) {
        AccountFragment accountFragment = (AccountFragment) this.f1137b;
        if (accountFragment.mAdapter.isParentItem(i10)) {
            ((com.cxincx.jz.account.vm.j) accountFragment.mAdapter.handleOnClickParent(i10)).b();
            return;
        }
        int parentItemPosition = accountFragment.mAdapter.getParentItemPosition(i10);
        AccountDetailActivity.start(accountFragment.getActivity(), (AccountEntity) ((com.cxincx.jz.account.vm.j) accountFragment.mAdapter.getGroupList().get(parentItemPosition)).f1093a.get(accountFragment.mAdapter.getChildItemPosition(i10)));
    }
    public void f() {
        AccountDetailActivity accountDetailActivity = (AccountDetailActivity) this.f1137b;
        accountDetailActivity.mBinding.fab.setVisibility(0);
        accountDetailActivity.mBinding.fab.startAnimation(AnimationUtils.loadAnimation(accountDetailActivity.getActivity(), n2.a.anim_scale_in));
    }
    public void g(Date date) {
        u0 u0Var = (u0) this.f1137b;
        CreditManageFeeViewModel creditManageFeeViewModel = u0Var.f1200b;
        creditManageFeeViewModel.getEntity().startTime = date;
        CreditManageFeeActivity creditManageFeeActivity = u0Var.c;
        creditManageFeeActivity.mBinding.tvStartDate.setText(o1.h.v(creditManageFeeViewModel.getEntity().startTime.getTime()));
        creditManageFeeActivity.updatePreview();
    }
    public void h(boolean z4) {
        AccountDetailActivity accountDetailActivity = (AccountDetailActivity) this.f1137b;
        if (accountDetailActivity.mYearAdapter != null) {
            accountDetailActivity.mYearAdapter.setSelectMode(z4);
            accountDetailActivity.mYearAdapter.notifyDataSetChanged();
        }
    }

    /* JADX DEBUG: Class process forced to load method for inline: com.cxincx.jz.account.AccountListActivity.h(com.cxincx.jz.account.AccountListActivity):com.cxincx.jz.account.adapter.AccountListAdapter */
    public void i(int i10, int i11, int i12) {
        AccountListActivity accountListActivity = (AccountListActivity) this.f1137b;
        AccountDetailActivity.start(accountListActivity.getActivity(), (AccountEntity) accountListActivity.mAdapter.getGroup(i10).f1093a.get(i11));
    }
    public void j() {
    }
    public void k(BookSelectDialog bookSelectDialog) {
        ((SelectDialogWrapLoadingActivity) ((AccountDetailActivity) this.f1137b)).mSelectDialog = bookSelectDialog;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v3, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r2v2, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r8v6, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public void l(int i10, Object obj) {
        int i11 = 0;
        Object obj2 = this.f1137b;
        switch (this.f1136a) {
            case 2:
                String str = (String) obj;
                AccountDetailActivity accountDetailActivity = (AccountDetailActivity) ((r) obj2).f1186b;
                boolean[] zArr = {((AccountDetailViewModel) accountDetailActivity.getViewModel()).getBalanceEditCheck()};
                MaterialAlertDialogBuilder materialAlertDialogBuilder = new MaterialAlertDialogBuilder(accountDetailActivity.getActivity());
                materialAlertDialogBuilder.setTitle((CharSequence) accountDetailActivity.getString(com.cxincx.jz.R.string.account_balance_edit_tip, str));
                materialAlertDialogBuilder.setPositiveButton(com.cxincx.jz.R.string.action_confirm, (DialogInterface.OnClickListener) new p(this, str, zArr, i11));
                materialAlertDialogBuilder.setNegativeButton(com.cxincx.jz.R.string.action_cancel, (DialogInterface.OnClickListener) null);
                materialAlertDialogBuilder.setMultiChoiceItems((CharSequence[]) new String[]{accountDetailActivity.getString(com.cxincx.jz.R.string.account_edit_amount)}, zArr, (DialogInterface.OnMultiChoiceClickListener) new q(zArr));
                materialAlertDialogBuilder.setCancelable(true);
                materialAlertDialogBuilder.show();
                break;
            case 5:
                x xVar = (x) obj2;
                AccountEditActivity accountEditActivity = xVar.c;
                accountEditActivity.mBinding.tvBilling.setText(xVar.f1237b.getRepayDate()[i10]);
                ((AccountEditViewModel) accountEditActivity.getViewModel()).getEntity().billingDate = ((Integer) obj).intValue();
                break;
            default:
                CurrencyEntity currencyEntity = (CurrencyEntity) obj;
                AccountEditActivity accountEditActivity2 = ((y) obj2).f1239b;
                if (((AccountEditViewModel) accountEditActivity2.getViewModel()).getEntity().currency != currencyEntity.id) {
                    o1.a.w(accountEditActivity2, 23, new a8.e(8, this, currencyEntity), null, true);
                    break;
                }
                break;
        }
    }
    public void onDelete() {
        com.cxincx.jz.core.db.m.g((DetailEntity) this.f1137b, true);
    }
}
