package com.cxincx.jz.detail;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.text.Html;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AnimationUtils;
import android.widget.ListAdapter;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.cxincx.jz.databinding.DetailCreateFragmentBinding;
import com.cxincx.jz.detail.selector.TypeSelectDialog;
import com.cxincx.jz.detail.selector.base.SelectDialogWrapFragment;
import com.cxincx.jz.detail.vm.DetailCreateActivityViewModel;
import com.cxincx.jz.detail.vm.DetailCreateFragmentViewModel;
import com.cxincx.jz.detail.widget.DetailActionChip;
import com.cxincx.jz.detail.widget.DetailCurrencyActivity;
import com.cxincx.jz.entity.AccountEntity;
import com.cxincx.jz.entity.DetailEntity;
import com.cxincx.jz.entity.ItemTypeEntity;
import com.cxincx.jz.entity.LocationEntity;
import com.cxincx.jz.entity.MemberEntity;
import com.cxincx.jz.entity.TagEntity;
import com.cxincx.jz.entity.TemplateEntity;
import com.hjq.toast.Toaster;
import java.util.Date;
import java.util.List;
import org.greenrobot.eventbus.ThreadMode;

/* JADX INFO: loaded from: classes3.dex */
public class DetailCreateFragment extends SelectDialogWrapFragment<DetailCreateFragmentViewModel> {
    public static final String KEY_TYPE = "KEY_TYPE";
    public static final int REQUEST_CURRENCY = 9;
    public static final int REQUEST_LOCATION = 10;
    public static final int REQUEST_PHOTO = 8;
    public static final int REQUEST_REFUND = 7;
    public DetailCreateFragmentBinding mBinding;
    public b0 mItemTypeAdapter;

    /* JADX DEBUG: Multi-variable search result rejected for r0v1, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r0v6, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r0v8, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r9v0, resolved type: ViewModel */
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void showCurrencyDialog() {
        if (getActivity() != null) {
            com.cxincx.jz.detail.vm.c value = ((DetailCreateFragmentViewModel) getViewModel()).getCommonModelLiveData().getValue();
            startActivityForResult(DetailCurrencyActivity.create(getActivity(), value.f1575a, value.f1579h, value.b(), value.f1581j, ((DetailCreateFragmentViewModel) getViewModel()).getAccountCurrency(), value.f1582k, ((DetailCreateFragmentViewModel) getViewModel()).getAccount2Currency(), ((DetailCreateFragmentViewModel) getViewModel()).getDetailType()), 9);
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v6, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r0v8, resolved type: ViewModel */
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void showHandlingFeeDialog() {
        double dB = com.cxincx.jz.core.util.d.B(this.mBinding.tvAmount.getText().toString());
        if (dB <= 0.0d) {
            Toaster.show(com.cxincx.jz.R.string.detail_create_handling_tip);
        } else {
            com.cxincx.jz.core.db.a.r(getActivity(), dB, ((DetailCreateFragmentViewModel) getViewModel()).getHandlingFee(), ((DetailCreateFragmentViewModel) getViewModel()).isOutIncludeHandlingFee(), new y(this, 3));
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v6, resolved type: ViewModel */
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void showInterestDialog() {
        double dB = com.cxincx.jz.core.util.d.B(this.mBinding.tvAmount.getText().toString());
        if (dB <= 0.0d) {
            Toaster.show(com.cxincx.jz.R.string.detail_create_handling_tip);
        } else {
            com.bumptech.glide.d.k(getActivity(), dB, ((DetailCreateFragmentViewModel) getViewModel()).getInterest(), new y(this, 2));
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v4, resolved type: ViewModel */
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void showPreferentialDialog() {
        com.cxincx.jz.setting.cycle.m.z(getActivity(), com.cxincx.jz.core.util.d.B(this.mBinding.tvAmount.getText().toString()), ((DetailCreateFragmentViewModel) getViewModel()).getPreferential(), new y(this, 1));
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r4v0, resolved type: ViewModel */
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void showTypeDialog() {
        this.mSelectDialog = TypeSelectDialog.showDialog(getActivity(), ((DetailCreateFragmentViewModel) getViewModel()).getDetailType(), ((DetailCreateFragmentViewModel) getViewModel()).getCommonModelLiveData().getValue().d.id, ((DetailCreateFragmentViewModel) getViewModel()).getCurrentSelectTypeId(), new y(this, 0));
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public void updateAmountTextColor() {
        int iQ = DetailEntity.q(getContext(), ((DetailCreateFragmentViewModel) getViewModel()).getDetailType(), ((DetailCreateFragmentViewModel) getViewModel()).getBxState(), ((DetailCreateFragmentViewModel) getViewModel()).isNotIncludeSpeedingIncome());
        this.mBinding.tvAmount.setTextColor(iQ);
        this.mBinding.tvCurrency.setTextColor(iQ);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r1v4, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r2v3, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r2v6, resolved type: ViewModel */
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void updateBorrowDateText() {
        String string;
        ItemTypeEntity selected = ((DetailCreateFragmentViewModel) getViewModel()).getSelected();
        if (selected == null || ((DetailCreateFragmentViewModel) getViewModel()).getDetailType() != 3 || ((DetailCreateFragmentViewModel) getViewModel()).isCycleMode() || ((DetailCreateFragmentViewModel) getViewModel()).isInstallmentMode()) {
            this.mBinding.chips.f1620t.setVisibility(8);
            return;
        }
        if (selected.g()) {
            this.mBinding.chips.f1620t.setVisibility(8);
            return;
        }
        this.mBinding.chips.f1620t.setVisibility(0);
        Date borrowDate = ((DetailCreateFragmentViewModel) getViewModel()).getBorrowDate();
        if (borrowDate == null) {
            string = "借出".equals(selected.name) ? getString(com.cxincx.jz.R.string.detail_create_borrow_date_collect) : getString(com.cxincx.jz.R.string.detail_create_borrow_date_repay);
            updateTextColor(this.mBinding.chips.f1620t, false);
        } else {
            String str = o1.h.h(borrowDate.getTime(), true, false, false) + " ";
            if ("借出".equals(selected.name)) {
                StringBuilder sbV = androidx.appcompat.app.f.v(str);
                sbV.append(getString(com.cxincx.jz.R.string.detail_create_borrow_date_collect2));
                string = sbV.toString();
            } else {
                StringBuilder sbV2 = androidx.appcompat.app.f.v(str);
                sbV2.append(getString(com.cxincx.jz.R.string.detail_create_borrow_date_repay2));
                string = sbV2.toString();
            }
            updateTextColor(this.mBinding.chips.f1620t, true);
        }
        this.mBinding.chips.f1620t.setText(string);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r0v3, resolved type: ViewModel */
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void updateBxText() {
        if (((DetailCreateFragmentViewModel) getViewModel()).getBxState() == 1) {
            updateTextColor(this.mBinding.chips2.f1622l, true);
            this.mBinding.chips2.f1622l.setText(com.cxincx.jz.R.string.bx_wait);
        } else if (((DetailCreateFragmentViewModel) getViewModel()).getBxState() == 2) {
            updateTextColor(this.mBinding.chips2.f1622l, true);
            this.mBinding.chips2.f1622l.setText(com.cxincx.jz.R.string.bx_finish);
        } else {
            updateTextColor(this.mBinding.chips2.f1622l, false);
            this.mBinding.chips2.f1622l.setText(com.cxincx.jz.R.string.bx_none);
        }
        updateAmountTextColor();
        updateTypeColor();
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r1v5, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public void updateChip() {
        DetailCreateFragmentViewModel detailCreateFragmentViewModel = (DetailCreateFragmentViewModel) getViewModel();
        if (detailCreateFragmentViewModel.getDetailType() == 0) {
            this.mBinding.chips2.f1622l.setVisibility(0);
            this.mBinding.chips2.f1622l.setOnClickListener(new v(this, detailCreateFragmentViewModel, 5));
            updateBxText();
        } else {
            this.mBinding.chips2.f1622l.setVisibility(8);
        }
        if ((detailCreateFragmentViewModel.getDetailType() == 1 || detailCreateFragmentViewModel.getDetailType() == 0) && !((DetailCreateFragmentViewModel) getViewModel()).isInstallmentMode()) {
            this.mBinding.chips2.f1625o.setVisibility(0);
            this.mBinding.chips2.f1625o.setOnClickListener(new u(this, 6));
            updatePreText();
        } else {
            this.mBinding.chips2.f1625o.setVisibility(8);
        }
        if ((!detailCreateFragmentViewModel.isEditMode() || detailCreateFragmentViewModel.isCycleMode() || detailCreateFragmentViewModel.isFromAuto() || detailCreateFragmentViewModel.isCopyMode()) && detailCreateFragmentViewModel.getDetailType() == 2) {
            this.mBinding.chips.f1618r.setVisibility(0);
            this.mBinding.chips.f1618r.setOnClickListener(new u(this, 7));
        } else {
            this.mBinding.chips.f1618r.setVisibility(8);
        }
        if ((!detailCreateFragmentViewModel.isEditMode() || detailCreateFragmentViewModel.isCycleMode() || detailCreateFragmentViewModel.isFromAuto() || detailCreateFragmentViewModel.isCopyMode()) && detailCreateFragmentViewModel.getDetailType() == 3) {
            this.mBinding.chips.f1619s.setOnClickListener(new u(this, 8));
        } else {
            this.mBinding.chips.f1619s.setVisibility(8);
        }
        if (detailCreateFragmentViewModel.getDetailType() != 3 || detailCreateFragmentViewModel.isCycleMode() || detailCreateFragmentViewModel.isInstallmentMode()) {
            this.mBinding.chips.f1620t.setVisibility(8);
        } else {
            updateBorrowDateText();
            this.mBinding.chips.f1620t.setOnClickListener(new u(this, 9));
        }
        if (com.cxincx.jz.core.state.d.P || detailCreateFragmentViewModel.getDetailType() != 0) {
            this.mBinding.chips.f1617q.setVisibility(8);
        } else {
            this.mBinding.chips.f1617q.setVisibility(0);
            this.mBinding.chips.f1617q.setOnClickListener(new u(this, 10));
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r0v3, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r2v7, resolved type: ViewModel */
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void updateCurrencyOnAccountChanged() {
        int accountCurrency = ((DetailCreateFragmentViewModel) getViewModel()).getAccountCurrency();
        int account2Currency = ((DetailCreateFragmentViewModel) getViewModel()).getAccount2Currency();
        if (((DetailCreateFragmentViewModel) getViewModel()).isEditMode() || getActivity() == null || !((DetailCreateActivity) getActivity()).isCurrentPage(this)) {
            return;
        }
        com.cxincx.jz.detail.vm.c value = ((DetailCreateFragmentViewModel) getViewModel()).getCommonModelLiveData().getValue();
        value.g = com.cxincx.jz.setting.currency.c.d(account2Currency);
        value.d(accountCurrency, account2Currency);
        ((DetailCreateFragmentViewModel) getViewModel()).getCommonModelLiveData().setValue(value);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r6v0, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r6v6, resolved type: ViewModel */
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void updateHandlingFeeText() {
        double handlingFee = ((DetailCreateFragmentViewModel) getViewModel()).getHandlingFee();
        if (handlingFee == 0.0d) {
            this.mBinding.chips.f1618r.setText(getString(com.cxincx.jz.R.string.detail_create_handling_fee));
            updateTextColor(this.mBinding.chips.f1618r, false);
        } else if (handlingFee > 0.0d) {
            this.mBinding.chips.f1618r.setText(getString(com.cxincx.jz.R.string.detail_create_handling_fee2, com.cxincx.jz.utils.b.b(handlingFee, ((DetailCreateFragmentViewModel) getViewModel()).getCommonModelLiveData().getValue().b())));
            updateTextColor(this.mBinding.chips.f1618r, true);
        } else {
            this.mBinding.chips.f1618r.setText(getString(com.cxincx.jz.R.string.detail_create_handling_fee3, com.cxincx.jz.utils.b.b(-handlingFee, ((DetailCreateFragmentViewModel) getViewModel()).getCommonModelLiveData().getValue().b())));
            updateTextColor(this.mBinding.chips.f1618r, true);
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r1v12, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r1v7, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: ViewModel */
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void updateIncludeText() {
        int i10;
        DetailActionChip detailActionChip = this.mBinding.chips2.f1626p;
        boolean zIsNotIncludeSpeedingIncome = ((DetailCreateFragmentViewModel) getViewModel()).isNotIncludeSpeedingIncome();
        boolean zIsNotIncludeBudget = ((DetailCreateFragmentViewModel) getViewModel()).isNotIncludeBudget();
        if (zIsNotIncludeBudget && zIsNotIncludeSpeedingIncome) {
            i10 = com.cxincx.jz.R.string.detail_not_include_all;
        } else if (zIsNotIncludeSpeedingIncome) {
            i10 = com.cxincx.jz.R.string.detail_not_include_speeding;
        } else {
            i10 = zIsNotIncludeBudget ? com.cxincx.jz.R.string.budget_not_include : com.cxincx.jz.R.string.detail_include_all;
        }
        detailActionChip.setText(i10);
        updateTextColor(this.mBinding.chips2.f1626p, ((DetailCreateFragmentViewModel) getViewModel()).isNotIncludeBudget() || ((DetailCreateFragmentViewModel) getViewModel()).isNotIncludeSpeedingIncome());
        updateAmountTextColor();
        updateTypeColor();
    }

    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r6v0, resolved type: ViewModel */
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void updateInterestText() {
        double interest = ((DetailCreateFragmentViewModel) getViewModel()).getInterest();
        if (interest == 0.0d) {
            this.mBinding.chips.f1619s.setText(getString(com.cxincx.jz.R.string.detail_create_interest));
            updateTextColor(this.mBinding.chips.f1619s, false);
        } else {
            this.mBinding.chips.f1619s.setText(getString(com.cxincx.jz.R.string.detail_create_interest2, com.cxincx.jz.utils.b.b(interest, ((DetailCreateFragmentViewModel) getViewModel()).getCommonModelLiveData().getValue().b())));
            updateTextColor(this.mBinding.chips.f1619s, true);
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r1v7, resolved type: ViewModel */
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void updatePreText() {
        if (((DetailCreateFragmentViewModel) getViewModel()).isPre()) {
            this.mBinding.chips2.f1625o.setText(((DetailCreateFragmentViewModel) getViewModel()).getDetailType() == 0 ? com.cxincx.jz.R.string.pre_speeding : com.cxincx.jz.R.string.pre_income);
            updateTextColor(this.mBinding.chips2.f1625o, true);
        } else {
            this.mBinding.chips2.f1625o.setText(((DetailCreateFragmentViewModel) getViewModel()).getDetailType() == 0 ? com.cxincx.jz.R.string.pre_speeding_none : com.cxincx.jz.R.string.pre_income_none);
            updateTextColor(this.mBinding.chips2.f1625o, false);
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r6v0, resolved type: ViewModel */
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void updatePreferentialText() {
        double preferential = ((DetailCreateFragmentViewModel) getViewModel()).getPreferential();
        if (preferential == 0.0d) {
            this.mBinding.chips.f1617q.setText(getString(com.cxincx.jz.R.string.detail_create_preferential_none));
            updateTextColor(this.mBinding.chips.f1617q, false);
        } else {
            this.mBinding.chips.f1617q.setText(getString(com.cxincx.jz.R.string.detail_create_preferential, com.cxincx.jz.utils.b.b(preferential, ((DetailCreateFragmentViewModel) getViewModel()).getCommonModelLiveData().getValue().b())));
            updateTextColor(this.mBinding.chips.f1617q, true);
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r2v14, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r2v4, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r2v7, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r4v1, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r6v0, resolved type: ViewModel */
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void updateRefundText() {
        if (!DetailEntity.y(((DetailCreateFragmentViewModel) getViewModel()).getDetailType()) || ((DetailCreateFragmentViewModel) getViewModel()).isCycleMode() || ((DetailCreateFragmentViewModel) getViewModel()).getMultiAccountModels().getValue() != null) {
            this.mBinding.chips2.f1623m.setVisibility(8);
            return;
        }
        this.mBinding.chips2.f1623m.setVisibility(0);
        if (((DetailCreateFragmentViewModel) getViewModel()).getRefund() > 0.0d) {
            this.mBinding.chips2.f1623m.setText(getString(com.cxincx.jz.R.string.detail_refund_amount, com.cxincx.jz.utils.b.b(((DetailCreateFragmentViewModel) getViewModel()).getRefund(), ((DetailCreateFragmentViewModel) getViewModel()).getCommonModelLiveData().getValue().b())));
            updateTextColor(this.mBinding.chips2.f1623m, true);
        } else {
            this.mBinding.chips2.f1623m.setText(com.cxincx.jz.R.string.detail_refund_amount_none);
            updateTextColor(this.mBinding.chips2.f1623m, false);
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r0v22, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r0v4, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: ViewModel */
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void updateShopText() {
        if ((((DetailCreateFragmentViewModel) getViewModel()).getDetailType() == 0 || ((DetailCreateFragmentViewModel) getViewModel()).getDetailType() == 1) && !com.cxincx.jz.core.state.d.L) {
            if (((DetailCreateFragmentViewModel) getViewModel()).getCommonModelLiveData().getValue().f1580i != null) {
                this.mBinding.chips.f1615o.setText(((DetailCreateFragmentViewModel) getViewModel()).getCommonModelLiveData().getValue().f1580i.name);
                updateTextColor(this.mBinding.chips.f1615o, true);
            } else {
                this.mBinding.chips.f1615o.setText(com.cxincx.jz.R.string.detail_shop_none);
                updateTextColor(this.mBinding.chips.f1615o, false);
            }
        }
    }

    public void updateTextColor(DetailActionChip detailActionChip, boolean z4) {
        detailActionChip.updateTextColor(z4);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r0v5, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r2v3, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r3v3, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public void updateTypeColor() {
        if (((DetailCreateFragmentViewModel) getViewModel()).getSelected() != null) {
            l3.b.i(((DetailCreateFragmentViewModel) getViewModel()).getSelected(), this.mBinding.imgIcon, ((DetailCreateFragmentViewModel) getViewModel()).getBxState(), ((DetailCreateFragmentViewModel) getViewModel()).isNotIncludeSpeedingIncome());
        } else {
            l3.b.h(this.mBinding.imgIcon, ((DetailCreateFragmentViewModel) getViewModel()).getDetailType(), ((DetailCreateFragmentViewModel) getViewModel()).getBxState(), ((DetailCreateFragmentViewModel) getViewModel()).isNotIncludeSpeedingIncome());
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public DetailEntity buildSaveEntity() {
        return ((DetailCreateFragmentViewModel) getViewModel()).save();
    }
    public View inflateLayoutView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup) {
        DetailCreateFragmentBinding detailCreateFragmentBindingInflate = DetailCreateFragmentBinding.inflate(layoutInflater, viewGroup, false);
        this.mBinding = detailCreateFragmentBindingInflate;
        return detailCreateFragmentBindingInflate.getRoot();
    }

    /* JADX DEBUG: Method merged with bridge method: initView(Landroid/view/View;Lcom/cxincx/base/activity/BaseViewModel;)V */
    @SuppressLint({"ClickableViewAccessibility"})
    public void initView(View view, final DetailCreateFragmentViewModel detailCreateFragmentViewModel) {
        int i10;
        int i11 = 8;
        int i12 = 4;
        int i13 = 3;
        int i14 = 2;
        int i15 = 1;
        int i16 = 0;
        this.mBinding.chips.c(false);
        this.mBinding.chips2.b(false);
        if (detailCreateFragmentViewModel.isEditMode()) {
            this.mBinding.tvAddress.setOnClickListener(new v(this, detailCreateFragmentViewModel, i12));
        }
        updateAmountTextColor();
        if (detailCreateFragmentViewModel.getDetailType() == 0 || detailCreateFragmentViewModel.getDetailType() == 1) {
            this.mBinding.chips2.f1626p.setVisibility(0);
            this.mBinding.chips2.f1626p.setOnClickListener(new v(this, detailCreateFragmentViewModel, 6));
            updateIncludeText();
        } else {
            this.mBinding.chips2.f1626p.setVisibility(8);
        }
        this.mBinding.layoutAccount.setOnClickListener(new v(this, detailCreateFragmentViewModel, 7));
        this.mBinding.layoutAccountFrom.setOnClickListener(new v(this, detailCreateFragmentViewModel, i11));
        this.mBinding.layoutAccountTo.setOnClickListener(new v(this, detailCreateFragmentViewModel, 9));
        if (detailCreateFragmentViewModel.getDetailType() == 3 || detailCreateFragmentViewModel.getDetailType() == 2) {
            this.mBinding.layoutAccount.setVisibility(8);
            this.mBinding.layoutAccount2.setVisibility(0);
            if (detailCreateFragmentViewModel.getDetailType() == 2) {
                this.mBinding.imgTransfer.setImageResource(com.cxincx.jz.R.drawable.ic_arrow_swap);
                this.mBinding.imgTransfer.setOnClickListener(new v(this, detailCreateFragmentViewModel, 10));
            }
        } else if (detailCreateFragmentViewModel.getDetailType() == 1) {
            this.mBinding.tvAccountTitle.setText(com.cxincx.jz.R.string.new_detail_account_title_income);
            this.mBinding.layoutAccount.setVisibility(0);
            this.mBinding.layoutAccount2.setVisibility(8);
        } else if (detailCreateFragmentViewModel.getDetailType() == 0) {
            this.mBinding.tvAccountTitle.setText(com.cxincx.jz.R.string.new_detail_account_title_speeding);
            this.mBinding.layoutAccount.setVisibility(0);
            this.mBinding.layoutAccount2.setVisibility(8);
        }
        if (detailCreateFragmentViewModel.isNeedShowAllTypeButton()) {
            this.mBinding.layoutType.setOnClickListener(new u(this, 11));
        } else {
            this.mBinding.tvTypeName.setCompoundDrawables(null, null, null, null);
        }
        b0 b0Var = new b0(this, getActivity(), detailCreateFragmentViewModel.getItemTypeList().getValue());
        this.mItemTypeAdapter = b0Var;
        b0Var.c.observe(this, new Observer<ItemTypeEntity>() { // from class: com.cxincx.jz.detail.DetailCreateFragment.8
            /* JADX DEBUG: Method merged with bridge method: onChanged(Ljava/lang/Object;)V */
            /* JADX DEBUG: Multi-variable search result rejected for r0v1, resolved type: ViewModel */
            /* JADX DEBUG: Multi-variable search result rejected for r0v12, resolved type: ViewModel */
            /* JADX DEBUG: Multi-variable search result rejected for r0v16, resolved type: ViewModel */
            /* JADX DEBUG: Multi-variable search result rejected for r0v20, resolved type: ViewModel */
            /* JADX DEBUG: Multi-variable search result rejected for r0v24, resolved type: ViewModel */
            /* JADX DEBUG: Multi-variable search result rejected for r0v28, resolved type: ViewModel */
            /* JADX DEBUG: Multi-variable search result rejected for r0v31, resolved type: ViewModel */
            /* JADX DEBUG: Multi-variable search result rejected for r0v35, resolved type: ViewModel */
            /* JADX DEBUG: Multi-variable search result rejected for r0v39, resolved type: ViewModel */
            /* JADX DEBUG: Multi-variable search result rejected for r0v45, resolved type: ViewModel */
            /* JADX DEBUG: Multi-variable search result rejected for r0v49, resolved type: ViewModel */
            /* JADX DEBUG: Multi-variable search result rejected for r0v53, resolved type: ViewModel */
            /* JADX DEBUG: Multi-variable search result rejected for r0v61, resolved type: ViewModel */
            /* JADX DEBUG: Multi-variable search result rejected for r1v2, resolved type: ViewModel */
            /* JADX DEBUG: Multi-variable search result rejected for r6v10, resolved type: ViewModel */
            /* JADX DEBUG: Multi-variable search result rejected for r6v2, resolved type: ViewModel */
            /* JADX DEBUG: Multi-variable search result rejected for r6v6, resolved type: ViewModel */
            /* JADX WARN: Multi-variable type inference failed */
            public void onChanged(ItemTypeEntity itemTypeEntity) {
                ((DetailCreateFragmentViewModel) DetailCreateFragment.this.getViewModel()).setSelected(itemTypeEntity);
                DetailCreateFragment.this.mBinding.tvTypeName.setText((itemTypeEntity == null || itemTypeEntity.id == 0) ? DetailCreateFragment.this.getString(com.cxincx.jz.R.string.new_detail_no_type) : itemTypeEntity.name);
                if (itemTypeEntity == null || itemTypeEntity.id <= 0) {
                    l3.b.h(DetailCreateFragment.this.mBinding.imgIcon, ((DetailCreateFragmentViewModel) DetailCreateFragment.this.getViewModel()).getDetailType(), detailCreateFragmentViewModel.getBxState(), detailCreateFragmentViewModel.isNotIncludeSpeedingIncome());
                } else {
                    l3.b.i(itemTypeEntity, DetailCreateFragment.this.mBinding.imgIcon, detailCreateFragmentViewModel.getBxState(), detailCreateFragmentViewModel.isNotIncludeSpeedingIncome());
                    if (!((DetailCreateFragmentViewModel) DetailCreateFragment.this.getViewModel()).isSkipTypeAnim()) {
                        DetailCreateFragment.this.mBinding.imgIcon.startAnimation(AnimationUtils.loadAnimation(DetailCreateFragment.this.getContext(), n2.a.anim_scale_in));
                    }
                }
                DetailCreateFragment.this.mItemTypeAdapter.notifyDataSetChanged();
                if (((DetailCreateFragmentViewModel) DetailCreateFragment.this.getViewModel()).getDetailType() == 0 || ((DetailCreateFragmentViewModel) DetailCreateFragment.this.getViewModel()).getDetailType() == 1) {
                    if (!((DetailCreateFragmentViewModel) DetailCreateFragment.this.getViewModel()).isCopyMode()) {
                        boolean zIsEditMode = ((DetailCreateFragmentViewModel) DetailCreateFragment.this.getViewModel()).isEditMode();
                        if (!((DetailCreateFragmentViewModel) DetailCreateFragment.this.getViewModel()).isSelectAccountFromUser() && !zIsEditMode && !((DetailCreateFragmentViewModel) DetailCreateFragment.this.getViewModel()).hasInitAccount()) {
                            ((DetailCreateFragmentViewModel) DetailCreateFragment.this.getViewModel()).loadAccount();
                        }
                        if (!((DetailCreateFragmentViewModel) DetailCreateFragment.this.getViewModel()).isSelectMemberFromUser() && !zIsEditMode) {
                            ((DetailCreateFragmentViewModel) DetailCreateFragment.this.getViewModel()).loadMembers();
                        }
                    }
                } else if ((!((DetailCreateFragmentViewModel) DetailCreateFragment.this.getViewModel()).isEditMode() || ((DetailCreateFragmentViewModel) DetailCreateFragment.this.getViewModel()).isCycleMode() || ((DetailCreateFragmentViewModel) DetailCreateFragment.this.getViewModel()).isFromAuto() || ((DetailCreateFragmentViewModel) DetailCreateFragment.this.getViewModel()).isCopyMode()) && ((DetailCreateFragmentViewModel) DetailCreateFragment.this.getViewModel()).getDetailType() == 3) {
                    if (itemTypeEntity == null || !itemTypeEntity.g()) {
                        DetailCreateFragment.this.mBinding.chips.f1619s.setVisibility(8);
                    } else {
                        DetailCreateFragment.this.mBinding.chips.f1619s.setVisibility(0);
                    }
                }
                DetailCreateFragment.this.updateBorrowDateText();
            }
        });
        this.mBinding.gridItemType.setAdapter((ListAdapter) this.mItemTypeAdapter);
        if (detailCreateFragmentViewModel.isCycleMode()) {
            this.mBinding.chips.f1612l.setVisibility(8);
        } else {
            this.mBinding.chips.f1612l.setOnClickListener(new u(this, 12));
        }
        if (com.cxincx.jz.core.state.d.J) {
            this.mBinding.chips.f1613m.setVisibility(8);
        } else {
            this.mBinding.chips.f1613m.setVisibility(0);
            this.mBinding.chips.f1613m.setOnClickListener(new u(this, i16));
        }
        if ((detailCreateFragmentViewModel.getDetailType() == 0 || detailCreateFragmentViewModel.getDetailType() == 1) && !com.cxincx.jz.core.state.d.K) {
            this.mBinding.chips.f1614n.setOnClickListener(new v(this, detailCreateFragmentViewModel, i16));
        } else {
            this.mBinding.chips.f1614n.setVisibility(8);
        }
        this.mBinding.layoutRemark.setOnClickListener(new u(this, i15));
        if (com.cxincx.jz.core.state.d.M) {
            this.mBinding.chips.f1616p.setVisibility(8);
        } else {
            this.mBinding.chips.f1616p.setVisibility(0);
            this.mBinding.chips.f1616p.setOnClickListener(new u(this, i14));
        }
        updateChip();
        this.mBinding.chips2.f1623m.setOnClickListener(new u(this, i13));
        updateRefundText();
        if ((detailCreateFragmentViewModel.getDetailType() == 0 || detailCreateFragmentViewModel.getDetailType() == 1) && !com.cxincx.jz.core.state.d.L) {
            this.mBinding.chips.f1615o.setVisibility(0);
            this.mBinding.chips.f1615o.setOnClickListener(new v(this, detailCreateFragmentViewModel, i15));
        } else {
            this.mBinding.chips.f1615o.setVisibility(8);
        }
        this.mBinding.imgCamera.setOnClickListener(new v(this, detailCreateFragmentViewModel, i14));
        this.mBinding.imgCamera.setOnLongClickListener(new w(this, detailCreateFragmentViewModel));
        if (detailCreateFragmentViewModel.getDetailType() == 0 && detailCreateFragmentViewModel.isEditMode()) {
            DetailEntity editEntity = detailCreateFragmentViewModel.getEditEntity();
            if (editEntity.from == 3 && (i10 = editEntity.installment) > 0) {
                this.mBinding.chips2.f1624n.setText(getString(com.cxincx.jz.R.string.cycle_installment_item_count2, Integer.valueOf(i10)));
                updateTextColor(this.mBinding.chips2.f1624n, true);
            }
        }
        this.mBinding.chips2.f1624n.setOnClickListener(new v(this, detailCreateFragmentViewModel, i13));
        if (com.cxincx.jz.core.state.d.O) {
            this.mBinding.chips.f1621u.setVisibility(8);
        } else {
            this.mBinding.chips.f1621u.setVisibility(0);
            this.mBinding.chips.f1621u.setOnClickListener(new u(this, i12));
        }
        this.mBinding.layoutAmount.setOnClickListener(new u(this, 5));
        this.mBinding.layoutAmount.setOnLongClickListener(new x(i16, this));
        if (DetailEntity.y(detailCreateFragmentViewModel.getDetailType())) {
            this.mBinding.layoutMore.setVisibility(0);
        } else {
            this.mBinding.layoutMore.setVisibility(8);
        }
        detailCreateFragmentViewModel.getItemTypeList().observe(this, new Observer<List<ItemTypeEntity>>() { // from class: com.cxincx.jz.detail.DetailCreateFragment.22
            /* JADX DEBUG: Method merged with bridge method: onChanged(Ljava/lang/Object;)V */
            /* JADX DEBUG: Multi-variable search result rejected for r0v11, resolved type: T */
            /* JADX DEBUG: Multi-variable search result rejected for r0v15, resolved type: T */
            /* JADX DEBUG: Multi-variable search result rejected for r0v5, resolved type: T */
            /* JADX DEBUG: Multi-variable search result rejected for r0v8, resolved type: T */
            /* JADX WARN: Multi-variable type inference failed */
            public void onChanged(List<ItemTypeEntity> list) {
                if (DetailCreateFragment.this.mItemTypeAdapter != null) {
                    b0 b0Var2 = DetailCreateFragment.this.mItemTypeAdapter;
                    ItemTypeEntity selected = detailCreateFragmentViewModel.getSelected();
                    List<ItemTypeEntity> list2 = b0Var2.f1096b;
                    if (list2 == list) {
                        b0Var2.notifyDataSetChanged();
                    } else {
                        if (list2 != null) {
                            list2.clear();
                            if (list != null) {
                                b0Var2.f1096b.addAll(list);
                            }
                        } else {
                            b0Var2.f1096b = list;
                        }
                        b0Var2.notifyDataSetChanged();
                    }
                    MutableLiveData mutableLiveData = b0Var2.c;
                    if (mutableLiveData.getValue() != null && selected != null && ((ItemTypeEntity) mutableLiveData.getValue()).id == selected.id && ((ItemTypeEntity) mutableLiveData.getValue()).tint == selected.tint && TextUtils.equals(((ItemTypeEntity) mutableLiveData.getValue()).name, selected.name) && TextUtils.equals(((ItemTypeEntity) mutableLiveData.getValue()).icon, selected.icon)) {
                        return;
                    }
                    mutableLiveData.setValue(selected);
                }
            }
        });
        int detailType = detailCreateFragmentViewModel.getDetailType();
        if (detailType == 0 || detailType == 1) {
            detailCreateFragmentViewModel.getMemberEntity().observe(this, new Observer<List<MemberEntity>>() { // from class: com.cxincx.jz.detail.DetailCreateFragment.23
                /* JADX DEBUG: Method merged with bridge method: onChanged(Ljava/lang/Object;)V */
                public void onChanged(List<MemberEntity> list) {
                    DetailCreateFragment.this.mBinding.chips.f1614n.setText(MemberEntity.g(list));
                }
            });
            detailCreateFragmentViewModel.getAccountEntity().observe(this, new Observer<AccountEntity>() { // from class: com.cxincx.jz.detail.DetailCreateFragment.24
                /* JADX DEBUG: Method merged with bridge method: onChanged(Ljava/lang/Object;)V */
                /* JADX DEBUG: Multi-variable search result rejected for r0v24, resolved type: ViewModel */
                /* JADX WARN: Multi-variable type inference failed */
                public void onChanged(AccountEntity accountEntity) {
                    if (accountEntity == null) {
                        DetailCreateFragment.this.mBinding.tvAccount.setSingleLine(true);
                        DetailCreateFragment.this.mBinding.tvAccount.setText(com.cxincx.jz.R.string.new_detail_no_type);
                        DetailCreateFragment.this.mBinding.tvAccount.setTextColor(com.cxincx.jz.core.util.c.g(DetailCreateFragment.this.getContext()));
                        DetailCreateFragment.this.mBinding.imgAccount.setVisibility(8);
                        DetailCreateFragment.this.mBinding.chips2.f1624n.setVisibility(8);
                        return;
                    }
                    DetailCreateFragment.this.mBinding.tvAccount.setSingleLine(true);
                    DetailCreateFragment.this.mBinding.tvAccount.setText(accountEntity.name);
                    DetailCreateFragment.this.mBinding.tvAccount.setTextColor(com.cxincx.jz.core.util.c.i(DetailCreateFragment.this.getContext()));
                    DetailCreateFragment.this.mBinding.imgAccount.setVisibility(0);
                    com.cxincx.jz.core.db.a.l(accountEntity, DetailCreateFragment.this.mBinding.imgAccount);
                    if (detailCreateFragmentViewModel.getDetailType() == 0 && accountEntity.type == 2 && !detailCreateFragmentViewModel.isCycleMode()) {
                        DetailCreateFragment.this.mBinding.chips2.f1624n.setVisibility(0);
                    } else {
                        DetailCreateFragment.this.mBinding.chips2.f1624n.setVisibility(8);
                    }
                    if (((DetailCreateFragmentViewModel) DetailCreateFragment.this.getViewModel()).isEditMode() || DetailCreateFragment.this.getActivity() == null || !((DetailCreateActivity) DetailCreateFragment.this.getActivity()).isCurrentPage(DetailCreateFragment.this)) {
                        return;
                    }
                    com.cxincx.jz.detail.vm.c value = detailCreateFragmentViewModel.getCommonModelLiveData().getValue();
                    if (accountEntity.currency == value.b() && value.f1581j == value.f1579h) {
                        return;
                    }
                    com.cxincx.jz.detail.vm.c value2 = detailCreateFragmentViewModel.getCommonModelLiveData().getValue();
                    value2.g = com.cxincx.jz.setting.currency.c.d(accountEntity.currency);
                    value2.d(detailCreateFragmentViewModel.getAccountCurrency(), detailCreateFragmentViewModel.getAccount2Currency());
                    detailCreateFragmentViewModel.getCommonModelLiveData().setValue(value2);
                }
            });
        } else {
            detailCreateFragmentViewModel.getAccountToEntity().observe(this, new Observer<AccountEntity>() { // from class: com.cxincx.jz.detail.DetailCreateFragment.25
                /* JADX DEBUG: Method merged with bridge method: onChanged(Ljava/lang/Object;)V */
                public void onChanged(AccountEntity accountEntity) {
                    if (accountEntity == null) {
                        DetailCreateFragment.this.mBinding.tvAccountTo.setText(com.cxincx.jz.R.string.new_detail_no_type);
                        DetailCreateFragment.this.mBinding.tvAccountTo.setTextColor(com.cxincx.jz.core.util.c.g(DetailCreateFragment.this.getContext()));
                        DetailCreateFragment.this.mBinding.imgAccountTo.setVisibility(8);
                    } else {
                        DetailCreateFragment.this.mBinding.tvAccountTo.setText(accountEntity.name);
                        DetailCreateFragment.this.mBinding.tvAccountTo.setTextColor(com.cxincx.jz.core.util.c.i(DetailCreateFragment.this.getContext()));
                        DetailCreateFragment.this.mBinding.imgAccountTo.setVisibility(0);
                        com.cxincx.jz.core.db.a.l(accountEntity, DetailCreateFragment.this.mBinding.imgAccountTo);
                        DetailCreateFragment.this.updateCurrencyOnAccountChanged();
                    }
                }
            });
            detailCreateFragmentViewModel.getAccountFromEntity().observe(this, new Observer<AccountEntity>() { // from class: com.cxincx.jz.detail.DetailCreateFragment.26
                /* JADX DEBUG: Method merged with bridge method: onChanged(Ljava/lang/Object;)V */
                public void onChanged(AccountEntity accountEntity) {
                    if (accountEntity == null) {
                        DetailCreateFragment.this.mBinding.tvAccountFrom.setText(com.cxincx.jz.R.string.new_detail_no_type);
                        DetailCreateFragment.this.mBinding.tvAccountFrom.setTextColor(com.cxincx.jz.core.util.c.g(DetailCreateFragment.this.getContext()));
                        DetailCreateFragment.this.mBinding.imgAccountFrom.setVisibility(8);
                    } else {
                        DetailCreateFragment.this.mBinding.tvAccountFrom.setText(accountEntity.name);
                        DetailCreateFragment.this.mBinding.tvAccountFrom.setTextColor(com.cxincx.jz.core.util.c.i(DetailCreateFragment.this.getContext()));
                        DetailCreateFragment.this.mBinding.imgAccountFrom.setVisibility(0);
                        com.cxincx.jz.core.db.a.l(accountEntity, DetailCreateFragment.this.mBinding.imgAccountFrom);
                        DetailCreateFragment.this.updateCurrencyOnAccountChanged();
                    }
                }
            });
        }
        detailCreateFragmentViewModel.getMultiAccountModels().observe(this, new Observer<List<com.cxincx.jz.detail.selector.e>>() { // from class: com.cxincx.jz.detail.DetailCreateFragment.27
            /* JADX DEBUG: Method merged with bridge method: onChanged(Ljava/lang/Object;)V */
            public void onChanged(List<com.cxincx.jz.detail.selector.e> list) {
                DetailCreateFragment.this.updateRefundText();
                if (list == null) {
                    return;
                }
                detailCreateFragmentViewModel.setSelectAccountFromUser(true);
                if (detailCreateFragmentViewModel.getDetailType() == 0 || detailCreateFragmentViewModel.getDetailType() == 1) {
                    DetailCreateFragment.this.mBinding.tvAccount.setSingleLine(false);
                    DetailCreateFragment.this.mBinding.tvAccount.setText(com.cxincx.jz.detail.selector.e.b(list));
                    DetailCreateFragment.this.mBinding.tvAccount.setTextColor(com.cxincx.jz.core.util.c.g(DetailCreateFragment.this.getContext()));
                    DetailCreateFragment.this.mBinding.imgAccount.setVisibility(8);
                    if (detailCreateFragmentViewModel.getDetailType() == 0) {
                        DetailCreateFragment.this.mBinding.chips2.f1624n.setVisibility(8);
                    }
                } else {
                    DetailCreateFragment.this.mBinding.tvAccountFrom.setSingleLine(false);
                    DetailCreateFragment.this.mBinding.tvAccountFrom.setText(com.cxincx.jz.detail.selector.e.b(list));
                    DetailCreateFragment.this.mBinding.tvAccountFrom.setTextColor(com.cxincx.jz.core.util.c.g(DetailCreateFragment.this.getContext()));
                    DetailCreateFragment.this.mBinding.imgAccountFrom.setVisibility(8);
                }
                com.cxincx.jz.detail.vm.c value = detailCreateFragmentViewModel.getCommonModelLiveData().getValue();
                double dA = com.cxincx.jz.detail.selector.e.a(list);
                if (value.a() != dA) {
                    value.f1579h = dA;
                    value.d(value.b(), value.b());
                    detailCreateFragmentViewModel.getCommonModelLiveData().setValue(value);
                }
            }
        });
        if (detailCreateFragmentViewModel.isFromAuto() && detailCreateFragmentViewModel.getEditEntity().multiAccounts != null && detailCreateFragmentViewModel.getDetailType() == detailCreateFragmentViewModel.getEditEntity().detailType) {
            detailCreateFragmentViewModel.getMultiAccountModels().setValue(detailCreateFragmentViewModel.getEditEntity().multiAccounts);
        }
        detailCreateFragmentViewModel.getCommonModelLiveData().observe(this, new Observer<com.cxincx.jz.detail.vm.c>() { // from class: com.cxincx.jz.detail.DetailCreateFragment.28
            /* JADX DEBUG: Method merged with bridge method: onChanged(Ljava/lang/Object;)V */
            /* JADX DEBUG: Multi-variable search result rejected for r1v2, resolved type: ViewModel */
            /* JADX DEBUG: Multi-variable search result rejected for r3v12, resolved type: ViewModel */
            /* JADX DEBUG: Multi-variable search result rejected for r3v16, resolved type: ViewModel */
            /* JADX DEBUG: Multi-variable search result rejected for r3v7, resolved type: ViewModel */
            /* JADX WARN: Multi-variable type inference failed */
            public void onChanged(com.cxincx.jz.detail.vm.c cVar) {
                LocationEntity locationEntity;
                DetailCreateFragment.this.mBinding.chips.f1613m.setText(o1.h.n(cVar.c.getTimeInMillis()));
                DetailCreateFragment.this.mBinding.chips.f1612l.setText(o1.h.h(cVar.c.getTimeInMillis(), true, false, false));
                DetailCreateFragment.this.mBinding.tvAmount.setText(com.cxincx.jz.utils.b.a(cVar.a()));
                DetailCreateFragment.this.mBinding.tvRemark.setText(cVar.f1576b);
                DetailActionChip detailActionChip = DetailCreateFragment.this.mBinding.chips.f1616p;
                FragmentActivity activity = DetailCreateFragment.this.getActivity();
                List list = cVar.f1578f;
                detailActionChip.setText(k0.a.B(list) ? Html.fromHtml(activity.getString(com.cxincx.jz.R.string.detail_tag_none)) : Html.fromHtml(TagEntity.h(activity, list)));
                if (k0.a.C(cVar.f1577e)) {
                    DetailCreateFragment.this.mBinding.tvPhoto.setVisibility(0);
                    DetailCreateFragment.this.mBinding.tvPhoto.setText(String.valueOf(cVar.f1577e.size()));
                } else {
                    DetailCreateFragment.this.mBinding.tvPhoto.setVisibility(8);
                }
                int iB = cVar.b();
                if (com.cxincx.jz.setting.currency.c.j(iB, cVar.d)) {
                    DetailCreateFragment.this.mBinding.tvCurrency.setVisibility(8);
                } else {
                    DetailCreateFragment.this.mBinding.tvCurrency.setVisibility(0);
                    DetailCreateFragment.this.mBinding.tvCurrency.setText(DetailCreateFragment.this.getString(com.cxincx.jz.R.string.currency_to_rmb, cVar.g.code, com.cxincx.jz.setting.currency.c.d(cVar.d.currency).code, com.cxincx.jz.utils.b.a(cVar.f1575a)));
                }
                DetailCreateFragment.this.mBinding.chips.f1621u.setText(com.cxincx.jz.setting.currency.c.d(iB).name);
                ((DetailCreateFragmentViewModel) DetailCreateFragment.this.getViewModel()).updateRefundCurrency(iB);
                DetailCreateFragment.this.updateRefundText();
                DetailCreateFragment.this.updateShopText();
                if (((DetailCreateFragmentViewModel) DetailCreateFragment.this.getViewModel()).getDetailType() == 0) {
                    DetailCreateFragment.this.updatePreferentialText();
                }
                if (((DetailCreateFragmentViewModel) DetailCreateFragment.this.getViewModel()).getDetailType() == 3) {
                    DetailCreateFragment.this.updateInterestText();
                }
                if (((DetailCreateFragmentViewModel) DetailCreateFragment.this.getViewModel()).getDetailType() == 2) {
                    DetailCreateFragment.this.updateHandlingFeeText();
                }
                if (!detailCreateFragmentViewModel.isEditMode() || (locationEntity = cVar.f1583l) == null || (locationEntity.latitude == 0.0d && locationEntity.longitude == 0.0d && TextUtils.isEmpty(locationEntity.a()))) {
                    DetailCreateFragment.this.mBinding.tvAddress.setVisibility(8);
                    return;
                }
                DetailCreateFragment.this.mBinding.tvAddress.setVisibility(0);
                String strA = cVar.f1583l.a();
                if (TextUtils.isEmpty(strA)) {
                    DetailCreateFragment.this.mBinding.tvAddress.setText(com.cxincx.jz.R.string.setting_location_no_address);
                } else {
                    DetailCreateFragment.this.mBinding.tvAddress.setText(strA);
                }
            }
        });
    
        com.cxincx.jz.ui.UiLayouts.entry(view);
    }

    /* JADX DEBUG: Method merged with bridge method: initViewModel()Lcom/cxincx/base/activity/BaseViewModel; */
    /* JADX DEBUG: Multi-variable search result rejected for r1v3, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public DetailCreateFragmentViewModel initViewModel() {
        DetailCreateFragmentViewModel detailCreateFragmentViewModel = (DetailCreateFragmentViewModel) new ViewModelProvider(this).get(DetailCreateFragmentViewModel.class);
        detailCreateFragmentViewModel.setActivityViewModel((DetailCreateActivityViewModel) ((DetailCreateActivity) getActivity()).getViewModel());
        return detailCreateFragmentViewModel;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public boolean isRefundChanged() {
        return ((DetailCreateFragmentViewModel) getViewModel()).isRefundChanged();
    }

    /* JADX DEBUG: Multi-variable search result rejected for r7v1, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public void onActivityResult(int i10, int i11, @Nullable Intent intent) {
        if (i11 == -1) {
            DetailCreateFragmentViewModel detailCreateFragmentViewModel = (DetailCreateFragmentViewModel) getViewModel();
            if (i10 == 10) {
                com.cxincx.jz.detail.vm.c value = detailCreateFragmentViewModel.getCommonModelLiveData().getValue();
                LocationEntity locationEntity = value.f1583l;
                if (locationEntity == null || locationEntity.id <= 0) {
                    return;
                }
                value.f1583l = (LocationEntity) com.cxincx.jz.core.db.h.n(LocationEntity.class).d(value.f1583l.id);
                detailCreateFragmentViewModel.getCommonModelLiveData().setValue(value);
                return;
            }
            if (intent != null) {
                if (i10 == 7) {
                    detailCreateFragmentViewModel.setRefund(intent.getParcelableArrayListExtra("result"));
                    updateRefundText();
                    return;
                }
                if (i10 == 8) {
                    detailCreateFragmentViewModel.getDetailPhotoAutoDeleter().f1600a = intent.getParcelableArrayListExtra("result2");
                    com.cxincx.jz.detail.vm.c value2 = detailCreateFragmentViewModel.getCommonModelLiveData().getValue();
                    value2.f1577e = intent.getStringArrayListExtra("result");
                    detailCreateFragmentViewModel.getCommonModelLiveData().setValue(value2);
                    return;
                }
                if (i10 == 9) {
                    com.cxincx.jz.detail.vm.c value3 = detailCreateFragmentViewModel.getCommonModelLiveData().getValue();
                    value3.f1575a = intent.getDoubleExtra("result", value3.f1575a);
                    value3.f1579h = intent.getDoubleExtra("result2", value3.f1579h);
                    value3.g = com.cxincx.jz.setting.currency.c.d(intent.getIntExtra("result3", value3.b()));
                    value3.f1581j = intent.getDoubleExtra("result4", value3.f1581j);
                    value3.f1582k = intent.getDoubleExtra("result5", value3.f1582k);
                    detailCreateFragmentViewModel.getCommonModelLiveData().setValue(value3);
                }
            }
        }
    }
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        da.e.b().i(this);
    }
    public void onDestroy() {
        super.onDestroy();
        da.e.b().k(this);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v1, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r1v3, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r1v5, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    @da.k(threadMode = ThreadMode.MAIN)
    public void onEventDetailBookUpdateEvent(k3.a aVar) {
        ((DetailCreateFragmentViewModel) getViewModel()).reloadTypeData();
        ((DetailCreateFragmentViewModel) getViewModel()).loadMembers();
        ((DetailCreateFragmentViewModel) getViewModel()).loadAccount();
    }

    @da.k(threadMode = ThreadMode.MAIN)
    public void onEventDetailCreateCopyEvent(k3.b bVar) {
        updateChip();
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    @da.k(threadMode = ThreadMode.MAIN)
    public void onEventDetailCreateRestartEvent(k3.c cVar) {
        ((DetailCreateFragmentViewModel) getViewModel()).restart(cVar.f7170a);
        updateRefundText();
        updatePreferentialText();
        updateInterestText();
        updateBorrowDateText();
        updateHandlingFeeText();
        updateAmountTextColor();
        updateTypeColor();
        updateShopText();
        updateChip();
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v1, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r3v1, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    @da.k(threadMode = ThreadMode.MAIN)
    public void onEventDetailTypeEdit(k3.e eVar) {
        if (eVar.f7171a == 68 || ((DetailCreateFragmentViewModel) getViewModel()).getDetailType() == eVar.f7171a) {
            ((DetailCreateFragmentViewModel) getViewModel()).reloadTypeData();
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r0v10, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r0v12, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r0v14, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r0v16, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r0v4, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r0v6, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r0v8, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r1v29, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    @da.k(threadMode = ThreadMode.MAIN)
    public void onEventUseTemplateEvent(k3.j jVar) {
        TemplateEntity templateEntity = jVar.f7177a;
        DetailCreateFragmentViewModel detailCreateFragmentViewModel = (DetailCreateFragmentViewModel) getViewModel();
        if (templateEntity.detailType == detailCreateFragmentViewModel.getDetailType()) {
            if (templateEntity.itemType.getTarget() != null) {
                if (templateEntity.isAuto) {
                    detailCreateFragmentViewModel.setSkipTypeAnim(true);
                }
                ((DetailCreateFragmentViewModel) getViewModel()).setSelectTypeFromUser(true);
                this.mItemTypeAdapter.c.setValue(templateEntity.itemType.getTarget());
            }
            if (templateEntity.members != null) {
                detailCreateFragmentViewModel.setSelectMemberFromUser(true);
                detailCreateFragmentViewModel.getMemberEntity().setValue(templateEntity.members);
            }
            if (DetailEntity.w(templateEntity.detailType)) {
                detailCreateFragmentViewModel.setNotIncludeBudget(templateEntity.isReimbursement);
                detailCreateFragmentViewModel.setNotIncludeSpeedingIncome(templateEntity.isNotInclude);
                updateIncludeText();
                if (templateEntity.account.getTarget() != null) {
                    detailCreateFragmentViewModel.setSelectAccountFromUser(true);
                    detailCreateFragmentViewModel.getAccountEntity().setValue(templateEntity.account.getTarget());
                }
            } else {
                if (templateEntity.account.getTarget() != null) {
                    detailCreateFragmentViewModel.getAccountFromEntity().setValue(templateEntity.account.getTarget());
                }
                if (templateEntity.account2.getTarget() != null) {
                    detailCreateFragmentViewModel.getAccountToEntity().setValue(templateEntity.account2.getTarget());
                }
            }
            int i10 = templateEntity.detailType;
            if (i10 == 0) {
                ((DetailCreateFragmentViewModel) getViewModel()).setBxState(templateEntity.bx);
                updateBxText();
                ((DetailCreateFragmentViewModel) getViewModel()).setPreferential(templateEntity.preferentialAmount);
                updatePreferentialText();
                ((DetailCreateFragmentViewModel) getViewModel()).setPre(templateEntity.isPre);
                updatePreText();
                return;
            }
            if (i10 == 1) {
                ((DetailCreateFragmentViewModel) getViewModel()).setPre(templateEntity.isPre);
                updatePreText();
            } else if (i10 == 2) {
                ((DetailCreateFragmentViewModel) getViewModel()).setHandlingFee(templateEntity.handingFeeAmount);
                ((DetailCreateFragmentViewModel) getViewModel()).setOutIncludeHandlingFee(templateEntity.outIncludeHandlingFee);
                updateHandlingFeeText();
            } else if (i10 == 3) {
                ((DetailCreateFragmentViewModel) getViewModel()).setInterest(templateEntity.interest);
                updateInterestText();
                updateBorrowDateText();
            }
        }
    }

    public void selectItemType(ItemTypeEntity itemTypeEntity) {
        b0 b0Var = this.mItemTypeAdapter;
        if (b0Var != null) {
            b0Var.c.setValue(itemTypeEntity);
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public void updateAmountOnPageSelected() {
        com.cxincx.jz.detail.vm.c value = ((DetailCreateFragmentViewModel) getViewModel()).getCommonModelLiveData().getValue();
        value.d(((DetailCreateFragmentViewModel) getViewModel()).getAccountCurrency(), ((DetailCreateFragmentViewModel) getViewModel()).getAccount2Currency());
        if (this.mBinding.tvCurrency.getVisibility() == 0) {
            this.mBinding.tvCurrency.setText(getString(com.cxincx.jz.R.string.currency_to_rmb, value.g.code, com.cxincx.jz.setting.currency.c.d(value.d.currency).code, com.cxincx.jz.utils.b.a(value.f1575a)));
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public void updateTypeOnRemarkChanged(String str) {
        ItemTypeEntity typeByRemark = ((DetailCreateFragmentViewModel) getViewModel()).getTypeByRemark(str);
        if (typeByRemark != null) {
            this.mItemTypeAdapter.c.setValue(typeByRemark);
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public boolean verifyVip() {
        return ((DetailCreateFragmentViewModel) getViewModel()).verifyVip(getXxActivity());
    }
}
