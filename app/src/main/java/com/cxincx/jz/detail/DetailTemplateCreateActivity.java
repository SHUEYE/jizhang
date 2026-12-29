package com.cxincx.jz.detail;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.Menu;
import android.view.MenuItem;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.Toolbar;
import androidx.lifecycle.ViewModelProvider;
import com.cxincx.jz.databinding.DetailTemplateCreateActivityBinding;
import com.cxincx.jz.detail.selector.base.SelectDialogWrapActivity;
import com.cxincx.jz.detail.vm.DetailTemplateCreateViewModel;
import com.cxincx.jz.entity.AccountEntity;
import com.cxincx.jz.entity.DetailEntity;
import com.cxincx.jz.entity.ItemTypeEntity;
import com.cxincx.jz.entity.MemberEntity;
import com.cxincx.jz.entity.TemplateEntity;
import com.cxincx.jz.widget.CommonSettingTextView;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.textfield.TextInputEditText;
import com.hjq.toast.Toaster;
import io.objectbox.relation.ToOne;

/* JADX INFO: loaded from: classes3.dex */
public class DetailTemplateCreateActivity extends SelectDialogWrapActivity<DetailTemplateCreateViewModel> {
    public DetailTemplateCreateActivityBinding mBinding;

    /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: ViewModel */
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void save() {
        String strVerifyEntity = verifyEntity(((DetailTemplateCreateViewModel) getViewModel()).getTemplateEntity());
        if (strVerifyEntity != null) {
            Toaster.show((CharSequence) strVerifyEntity);
            return;
        }
        com.cxincx.jz.core.db.h.n(TemplateEntity.class).j(((DetailTemplateCreateViewModel) getViewModel()).getTemplateEntity());
        da.e.b().e(new k3.d());
        finish();
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: ViewModel */
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void showDeleteDialog() {
        TemplateEntity templateEntity = ((DetailTemplateCreateViewModel) getViewModel()).getTemplateEntity();
        com.cxincx.jz.widget.dialog.d.e(getActivity(), getString(com.cxincx.jz.R.string.template_delete, templateEntity.name), new z(1, this, templateEntity));
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r0v5, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r0v8, resolved type: ViewModel */
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void showHandlingFeeDialog() {
        double d = ((DetailTemplateCreateViewModel) getViewModel()).getTemplateEntity().currencyAmount;
        if (d <= 0.0d) {
            Toaster.show(com.cxincx.jz.R.string.detail_create_handling_tip);
        } else {
            com.cxincx.jz.core.db.a.r(this, d, ((DetailTemplateCreateViewModel) getViewModel()).getTemplateEntity().handingFeeAmount, ((DetailTemplateCreateViewModel) getViewModel()).getTemplateEntity().outIncludeHandlingFee, new t1(this, 2));
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r0v5, resolved type: ViewModel */
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void showInterestDialog() {
        double d = ((DetailTemplateCreateViewModel) getViewModel()).getTemplateEntity().currencyAmount;
        if (d <= 0.0d) {
            Toaster.show(com.cxincx.jz.R.string.detail_create_handling_tip);
        } else {
            com.bumptech.glide.d.k(getActivity(), d, ((DetailTemplateCreateViewModel) getViewModel()).getTemplateEntity().interest, new t1(this, 0));
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: ViewModel */
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void showPreferentialDialog() {
        com.cxincx.jz.setting.cycle.m.z(getActivity(), ((DetailTemplateCreateViewModel) getViewModel()).getTemplateEntity().currencyAmount, ((DetailTemplateCreateViewModel) getViewModel()).getTemplateEntity().preferentialAmount, new t1(this, 1));
    }

    public static void start(Context context, long j3, long j4) {
        if (context == null) {
            Toaster.show(com.cxincx.jz.R.string.error_context_null);
            return;
        }
        Intent intentA = com.cxincx.jz.account.vm.e.a(context, DetailTemplateCreateActivity.class, "init", j4);
        intentA.putExtra("init2", j3);
        context.startActivity(intentA);
    }

    public static void start(Context context, DetailEntity detailEntity) {
        Intent intent = new Intent(context, (Class<?>) DetailTemplateCreateActivity.class);
        intent.putExtra("init3", detailEntity.id);
        context.startActivity(intent);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r6v0, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r6v4, resolved type: ViewModel */
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void updateHandlingFeeText() {
        double d = ((DetailTemplateCreateViewModel) getViewModel()).getTemplateEntity().handingFeeAmount;
        if (d == 0.0d) {
            this.mBinding.layoutHandlingFee.setText(getString(com.cxincx.jz.R.string.detail_create_handling_fee));
        } else if (d > 0.0d) {
            this.mBinding.layoutHandlingFee.setText(getString(com.cxincx.jz.R.string.detail_create_handling_fee2, com.cxincx.jz.utils.b.b(d, ((DetailTemplateCreateViewModel) getViewModel()).getTemplateEntity().currency)));
        } else {
            this.mBinding.layoutHandlingFee.setText(getString(com.cxincx.jz.R.string.detail_create_handling_fee3, com.cxincx.jz.utils.b.b(-d, ((DetailTemplateCreateViewModel) getViewModel()).getTemplateEntity().currency)));
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r1v10, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r1v19, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r1v5, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r5v0, resolved type: ViewModel */
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void updateInterestText() {
        if (((DetailTemplateCreateViewModel) getViewModel()).getTemplateEntity().detailType != 3 || ((DetailTemplateCreateViewModel) getViewModel()).getTemplateEntity().itemType.getTarget() == null || !((DetailTemplateCreateViewModel) getViewModel()).getTemplateEntity().itemType.getTarget().g()) {
            this.mBinding.layoutInterest.setVisibility(8);
            return;
        }
        this.mBinding.layoutInterest.setVisibility(0);
        double d = ((DetailTemplateCreateViewModel) getViewModel()).getTemplateEntity().interest;
        if (d == 0.0d) {
            this.mBinding.layoutInterest.setText(getString(com.cxincx.jz.R.string.detail_create_interest));
        } else {
            this.mBinding.layoutInterest.setText(getString(com.cxincx.jz.R.string.detail_create_interest2, com.cxincx.jz.utils.b.b(d, ((DetailTemplateCreateViewModel) getViewModel()).getTemplateEntity().currency)));
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r4v0, resolved type: ViewModel */
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void updatePreferentialText() {
        double d = ((DetailTemplateCreateViewModel) getViewModel()).getTemplateEntity().preferentialAmount;
        if (d == 0.0d) {
            this.mBinding.layoutPreferential.setText(getString(com.cxincx.jz.R.string.detail_create_preferential_none));
        } else {
            this.mBinding.layoutPreferential.setText(getString(com.cxincx.jz.R.string.detail_create_preferential, com.cxincx.jz.utils.b.b(d, ((DetailTemplateCreateViewModel) getViewModel()).getTemplateEntity().currency)));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateView(TemplateEntity templateEntity) {
        int i10 = templateEntity.detailType;
        if (i10 == 0 || i10 == 1) {
            this.mBinding.layoutAccount.setVisibility(0);
            this.mBinding.layoutMember.setVisibility(0);
            this.mBinding.layoutShop.setVisibility(0);
            this.mBinding.layoutBudget.setVisibility(0);
            this.mBinding.layoutInclude.setVisibility(0);
            this.mBinding.layoutPre.setVisibility(0);
            if (templateEntity.detailType == 0) {
                this.mBinding.layoutPreferential.setVisibility(0);
                this.mBinding.layoutBx.setVisibility(0);
                this.mBinding.layoutPre.setTitle(com.cxincx.jz.R.string.pre_speeding);
            } else {
                this.mBinding.layoutBx.setVisibility(8);
                this.mBinding.layoutPreferential.setVisibility(8);
                this.mBinding.layoutPre.setTitle(com.cxincx.jz.R.string.pre_income);
            }
            this.mBinding.layoutAccount2.setVisibility(8);
            this.mBinding.layoutHandlingFee.setVisibility(8);
            this.mBinding.layoutInterest.setVisibility(8);
        } else {
            this.mBinding.layoutAccount.setVisibility(8);
            this.mBinding.layoutMember.setVisibility(8);
            this.mBinding.layoutShop.setVisibility(8);
            this.mBinding.layoutBudget.setVisibility(8);
            this.mBinding.layoutInclude.setVisibility(8);
            this.mBinding.layoutBx.setVisibility(8);
            this.mBinding.layoutPre.setVisibility(8);
            this.mBinding.layoutAccount2.setVisibility(0);
            this.mBinding.layoutPreferential.setVisibility(8);
            if (templateEntity.detailType == 2) {
                this.mBinding.layoutHandlingFee.setVisibility(0);
                this.mBinding.layoutInterest.setVisibility(8);
            } else {
                this.mBinding.layoutHandlingFee.setVisibility(8);
                this.mBinding.layoutInterest.setVisibility(0);
            }
        }
        this.mBinding.edtName.setText(templateEntity.name);
        TextInputEditText textInputEditText = this.mBinding.edtName;
        textInputEditText.setSelection(textInputEditText.length());
        this.mBinding.layoutItemType.setText(templateEntity.itemType.getTarget() != null ? templateEntity.itemType.getTarget().name : "");
        CommonSettingTextView commonSettingTextView = this.mBinding.layoutAmount;
        double d = templateEntity.currencyAmount;
        commonSettingTextView.setText(d == 0.0d ? "" : com.cxincx.jz.utils.b.b(d, templateEntity.currency));
        this.mBinding.layoutCurrency.setText(com.cxincx.jz.setting.currency.c.d(templateEntity.currency).name);
        this.mBinding.layoutAccount.setText(templateEntity.account.getTarget() != null ? templateEntity.account.getTarget().name : "");
        this.mBinding.tvAccountFrom.setText(templateEntity.account.getTarget() != null ? templateEntity.account.getTarget().name : "");
        this.mBinding.tvAccountTo.setText(templateEntity.account2.getTarget() != null ? templateEntity.account2.getTarget().name : "");
        this.mBinding.layoutMember.setText(MemberEntity.g(templateEntity.members));
        this.mBinding.layoutTag.setText(com.cxincx.jz.detail.vm.c.c(templateEntity.tags));
        this.mBinding.layoutShop.setText(templateEntity.shop.getTarget() != null ? templateEntity.shop.getTarget().name : "无商家");
        this.mBinding.layoutRemark.setText(templateEntity.remark);
        this.mBinding.layoutBx.getSwitch().setChecked(templateEntity.bx == 1);
        this.mBinding.layoutBudget.getSwitch().setChecked(templateEntity.isReimbursement);
        this.mBinding.layoutInclude.getSwitch().setChecked(templateEntity.isNotInclude);
        this.mBinding.layoutAuto.getSwitch().setChecked(templateEntity.isAuto);
        this.mBinding.layoutPre.getSwitch().setChecked(templateEntity.isPre);
        updateHandlingFeeText();
        updateInterestText();
        updatePreferentialText();
        if (com.cxincx.jz.core.state.d.M) {
            this.mBinding.layoutTag.setVisibility(8);
        }
        if (com.cxincx.jz.core.state.d.K) {
            this.mBinding.layoutMember.setVisibility(8);
        }
        if (com.cxincx.jz.core.state.d.L) {
            this.mBinding.layoutShop.setVisibility(8);
        }
        if (com.cxincx.jz.core.state.d.v()) {
            this.mBinding.layoutBudget.setVisibility(8);
        }
        if (com.cxincx.jz.core.state.d.O) {
            this.mBinding.layoutCurrency.setVisibility(8);
        }
        if (com.cxincx.jz.core.state.d.P) {
            this.mBinding.layoutPreferential.setVisibility(8);
        }
    }

    public String verifyEntity(TemplateEntity templateEntity) {
        ToOne<ItemTypeEntity> toOne;
        ToOne<ItemTypeEntity> toOne2;
        if (TextUtils.isEmpty(templateEntity.name)) {
            return getString(com.cxincx.jz.R.string.template_error_name);
        }
        if (templateEntity.currencyAmount > 9.99999999999E9d) {
            return getString(com.cxincx.jz.R.string.common_error_amount_max);
        }
        ToOne<ItemTypeEntity> toOne3 = templateEntity.itemType;
        if (toOne3 == null || toOne3.getTarget() == null) {
            return getString(com.cxincx.jz.R.string.new_detail_tip_type_error);
        }
        int i10 = templateEntity.itemType.getTarget().detailType;
        int i11 = templateEntity.detailType;
        if (i10 != i11) {
            return getString(com.cxincx.jz.R.string.new_detail_tip_type_detail_error);
        }
        if (DetailEntity.w(i11)) {
            ToOne<AccountEntity> toOne4 = templateEntity.account;
            if (toOne4 == null || toOne4.getTarget() == null) {
                return getString(com.cxincx.jz.R.string.new_detail_tip_account_error);
            }
        } else {
            ToOne<AccountEntity> toOne5 = templateEntity.account;
            if (toOne5 == null || templateEntity.account2 == null || toOne5.getTarget() == null || templateEntity.account2.getTarget() == null) {
                return getString(com.cxincx.jz.R.string.new_detail_tip_account_error);
            }
            if (templateEntity.account.getTarget().id == templateEntity.account2.getTarget().id) {
                return getString(com.cxincx.jz.R.string.new_detail_tip_account_same_error);
            }
            if (templateEntity.detailType == 3 && (toOne2 = templateEntity.itemType) != null && toOne2.getTarget() != null && (("借入".equals(templateEntity.itemType.getTarget().name) || "收款".equals(templateEntity.itemType.getTarget().name)) && templateEntity.account.getTarget().type != 7)) {
                return getString(com.cxincx.jz.R.string.new_detail_tip_account_borrow_error1);
            }
            if (templateEntity.detailType == 3 && (toOne = templateEntity.itemType) != null && toOne.getTarget() != null && (("借出".equals(templateEntity.itemType.getTarget().name) || "还款".equals(templateEntity.itemType.getTarget().name)) && templateEntity.account2.getTarget().type != 7)) {
                return getString(com.cxincx.jz.R.string.new_detail_tip_account_borrow_error2);
            }
        }
        if (templateEntity.isAuto && templateEntity.currencyAmount + templateEntity.preferentialAmount == 0.0d) {
            return getString(com.cxincx.jz.R.string.template_error_auto);
        }
        if (!templateEntity.members.isEmpty()) {
            return null;
        }
        templateEntity.members.add(com.cxincx.jz.core.db.h.o(templateEntity.bookId));
        return null;
    }

    /* JADX DEBUG: Method merged with bridge method: checkViewModel(Lcom/cxincx/base/activity/BaseViewModel;)Z */
    public boolean checkViewModel(DetailTemplateCreateViewModel detailTemplateCreateViewModel) {
        return detailTemplateCreateViewModel.getTemplateEntity() != null;
    }
    public void initContentView() {
        DetailTemplateCreateActivityBinding detailTemplateCreateActivityBindingInflate = DetailTemplateCreateActivityBinding.inflate(getLayoutInflater());
        this.mBinding = detailTemplateCreateActivityBindingInflate;
        setContentView(detailTemplateCreateActivityBindingInflate.getRoot());
    }

    /* JADX DEBUG: Method merged with bridge method: initView(Lcom/cxincx/base/activity/BaseViewModel;)V */
    /* JADX DEBUG: Multi-variable search result rejected for r0v7, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public void initView(DetailTemplateCreateViewModel detailTemplateCreateViewModel) {
        u2.b.b(0, this.mBinding.bottomBar);
        setSupportActionBar((Toolbar) findViewById(com.cxincx.jz.R.id.toolbar));
        if (detailTemplateCreateViewModel.isEditMode()) {
            setActionBarTitle(com.cxincx.jz.R.string.template_edit_title);
        }
        updateView(detailTemplateCreateViewModel.getTemplateEntity());
        TemplateEntity templateEntity = ((DetailTemplateCreateViewModel) getViewModel()).getTemplateEntity();
        TabLayout tabLayout = this.mBinding.tab;
        tabLayout.selectTab(tabLayout.getTabAt(templateEntity.detailType), true);
        this.mBinding.tab.addOnTabSelectedListener(new s1(this, templateEntity));
        this.mBinding.edtName.addTextChangedListener(new u1(0, templateEntity));
        int i10 = 4;
        this.mBinding.btnSave.setOnClickListener(new q1(this, i10));
        this.mBinding.layoutItemType.setOnClickListener(new p1(this, templateEntity, i10));
        this.mBinding.layoutAccount.setOnClickListener(new p1(this, templateEntity, 5));
        this.mBinding.tvAccountFrom.setOnClickListener(new p1(this, templateEntity, 6));
        this.mBinding.tvAccountTo.setOnClickListener(new p1(this, templateEntity, 7));
        this.mBinding.layoutMember.setOnClickListener(new p1(this, templateEntity, 8));
        this.mBinding.layoutTag.setOnClickListener(new q1(this, 5));
        this.mBinding.layoutShop.setOnClickListener(new p1(this, templateEntity, 0));
        this.mBinding.layoutAmount.setOnClickListener(new p1(this, templateEntity, 1));
        this.mBinding.layoutInterest.setOnClickListener(new q1(this, 0));
        this.mBinding.layoutRemark.setOnClickListener(new p1(this, templateEntity, 2));
        this.mBinding.layoutCurrency.setOnClickListener(new p1(this, templateEntity, 3));
        this.mBinding.layoutPreferential.setOnClickListener(new q1(this, 1));
        this.mBinding.layoutHandlingFee.setOnClickListener(new q1(this, 2));
        this.mBinding.layoutBx.getSwitch().setOnCheckedChangeListener(new r1(0, templateEntity));
        this.mBinding.layoutBudget.getSwitch().setOnCheckedChangeListener(new r1(1, templateEntity));
        this.mBinding.layoutInclude.getSwitch().setOnCheckedChangeListener(new r1(2, templateEntity));
        this.mBinding.layoutPre.getSwitch().setOnCheckedChangeListener(new r1(3, templateEntity));
        this.mBinding.layoutAuto.getSwitch().setOnCheckedChangeListener(new r1(4, templateEntity));
        if (!detailTemplateCreateViewModel.isEditMode()) {
            kotlin.collections.z.n(this.mBinding.edtName, this);
        } else {
            this.mBinding.btnDelete.setVisibility(0);
            this.mBinding.btnDelete.setOnClickListener(new q1(this, 3));
        }
    }

    /* JADX DEBUG: Method merged with bridge method: initViewModel(Landroid/os/Bundle;)Lcom/cxincx/base/activity/BaseViewModel; */
    public DetailTemplateCreateViewModel initViewModel(Bundle bundle) {
        return (DetailTemplateCreateViewModel) new ViewModelProvider(this).get(DetailTemplateCreateViewModel.class);
    }
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(com.cxincx.jz.R.menu.common_action_menu_save, menu);
        return true;
    }
    public boolean onOptionsItemSelected(@NonNull MenuItem menuItem) {
        if (menuItem.getItemId() != com.cxincx.jz.R.id.action_save) {
            return super.onOptionsItemSelected(menuItem);
        }
        save();
        return true;
    }
    public boolean useSystemActionBar() {
        return false;
    }
}
