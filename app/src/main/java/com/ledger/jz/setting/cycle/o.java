package com.ledger.jz.setting.cycle;

import android.view.View;
import com.ledger.jz.detail.selector.AccountSelectDialog;
import com.ledger.jz.detail.selector.base.SelectDialogWrapSettingActivity;
import com.ledger.jz.entity.DetailEntity;
import com.ledger.jz.setting.cycle.vm.FamilyCardViewModel;
import com.ledger.jz.widget.keyboard.KeyboardDialog;
import com.hjq.toast.Toaster;

/* JADX INFO: loaded from: classes3.dex */
public final class o implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2186a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ FamilyCardActivity f2187b;

    public /* synthetic */ o(FamilyCardActivity familyCardActivity, int i10) {
        this.f2186a = i10;
        this.f2187b = familyCardActivity;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v11, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r0v17, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public final void onClick(View view) {
        switch (this.f2186a) {
            case 0:
                FamilyCardActivity familyCardActivity = this.f2187b;
                ((SelectDialogWrapSettingActivity) familyCardActivity).mSelectDialog = AccountSelectDialog.showDialog(familyCardActivity.getActivity(), 5, com.ledger.jz.core.state.d.c(), new com.ledger.jz.main.home.f(22, this));
                break;
            case 1:
                FamilyCardActivity familyCardActivity2 = this.f2187b;
                KeyboardDialog keyboardDialog = new KeyboardDialog(familyCardActivity2.getActivity());
                keyboardDialog.setSupportNegative(false);
                keyboardDialog.setInitValue(familyCardActivity2.mBinding.tvAmount.getText());
                keyboardDialog.setKbOnTextChangeListener(new p(this));
                keyboardDialog.setKbOnConfirmListener(new p(this));
                keyboardDialog.show();
                break;
            case 2:
                FamilyCardActivity familyCardActivity3 = this.f2187b;
                familyCardActivity3.showDeleteDialog(familyCardActivity3.mBinding.ckbDeleteAll.isChecked());
                break;
            default:
                FamilyCardActivity familyCardActivity4 = this.f2187b;
                DetailEntity detailEntity = ((FamilyCardViewModel) familyCardActivity4.getViewModel()).getCycleEntity().detailEntity;
                if (detailEntity == null || detailEntity.account.getTarget() == null) {
                    Toaster.show(com.ledger.jz.R.string.new_detail_tip_account_error);
                } else {
                    ((FamilyCardViewModel) familyCardActivity4.getViewModel()).save();
                    familyCardActivity4.finish();
                }
                break;
        }
    }
}
