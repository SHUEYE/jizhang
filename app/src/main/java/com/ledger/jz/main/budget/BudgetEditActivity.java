package com.ledger.jz.main.budget;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.Menu;
import android.view.MenuItem;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.ViewModelProvider;
import com.ledger.base.activity.BaseApplication;
import com.ledger.jz.base.XxSettingActivity;
import com.ledger.jz.databinding.BudgetCreateActivityBinding;
import com.ledger.jz.detail.search.vm.SearchFilterViewModel;
import com.ledger.jz.entity.BudgetItemEntity;
import com.ledger.jz.entity.BudgetItemEntity_;
import com.ledger.jz.main.budget.vm.BudgetEditViewModel;
import com.google.android.material.textfield.TextInputEditText;
import com.hjq.toast.Toaster;
import io.objectbox.query.Query;
import io.objectbox.query.QueryBuilder;
import kotlin.collections.z;

/* JADX INFO: loaded from: classes3.dex */
public class BudgetEditActivity extends XxSettingActivity<BudgetEditViewModel> {
    public static final int REQUEST_ACCOUNT = 2;
    public static final int REQUEST_ICON = 1;
    public static final int REQUEST_MEMBER = 3;
    public static final int REQUEST_SHOP = 4;
    public static final int REQUEST_TAG = 5;
    public static final int REQUEST_TYPE = 0;
    public BudgetCreateActivityBinding mBinding;

    public static Intent create(Context context, long j3, int i10) {
        Intent intentA = com.ledger.jz.account.vm.e.a(context, BudgetEditActivity.class, "init", j3);
        intentA.putExtra("init2", i10);
        return intentA;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public void handleSave(String str) {
        ((BudgetEditViewModel) getViewModel()).save(str);
        setResult(-1);
        finish();
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v1, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r0v4, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r0v8, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r3v1, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r3v13, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r3v17, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r3v22, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r3v27, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r3v31, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r3v35, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r3v4, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r3v41, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r3v46, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r3v50, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r3v55, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r3v59, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r3v64, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r3v68, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r3v73, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r3v77, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r3v8, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r5v2, resolved type: ViewModel */
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void save() {
        String strK = androidx.appcompat.app.f.k(this.mBinding.edtName);
        if (TextUtils.isEmpty(strK)) {
            Toaster.show(com.ledger.jz.R.string.budget_create_tip_name);
            this.mBinding.edtName.requestFocus();
            return;
        }
        if (((BudgetEditViewModel) getViewModel()).verifySomeName(strK)) {
            Toaster.show(com.ledger.jz.R.string.budget_create_tip_name2);
            this.mBinding.edtName.requestFocus();
            return;
        }
        if (((BudgetEditViewModel) getViewModel()).getEntity().itemTypes != null && ((BudgetEditViewModel) getViewModel()).getEntity().itemTypes.size() == 0 && ((BudgetEditViewModel) getViewModel()).getEntity().accounts != null && ((BudgetEditViewModel) getViewModel()).getEntity().accounts.size() == 0 && ((BudgetEditViewModel) getViewModel()).getEntity().members != null && ((BudgetEditViewModel) getViewModel()).getEntity().members.size() == 0 && ((BudgetEditViewModel) getViewModel()).getEntity().tags != null && ((BudgetEditViewModel) getViewModel()).getEntity().tags.size() == 0 && ((BudgetEditViewModel) getViewModel()).getEntity().shops != null && ((BudgetEditViewModel) getViewModel()).getEntity().shops.size() == 0) {
            Toaster.show(com.ledger.jz.R.string.budget_create_tip_type);
            return;
        }
        if (TextUtils.isEmpty(((BudgetEditViewModel) getViewModel()).getEntity().icon)) {
            Toaster.show(com.ledger.jz.R.string.budget_create_tip_icon);
            return;
        }
        if (!((BudgetEditViewModel) getViewModel()).getEntity().isRepeat) {
            if (((BudgetEditViewModel) getViewModel()).getEntity().startDate == null) {
                Toaster.show(com.ledger.jz.R.string.budget_create_tip_start);
                return;
            } else if (((BudgetEditViewModel) getViewModel()).getEntity().endDate == null) {
                Toaster.show(com.ledger.jz.R.string.budget_create_tip_end);
                return;
            } else if (((BudgetEditViewModel) getViewModel()).getEntity().startDate.getTime() >= ((BudgetEditViewModel) getViewModel()).getEntity().endDate.getTime()) {
                Toaster.show(com.ledger.jz.R.string.budget_create_tip_date);
                return;
            }
        }
        if (((BudgetEditViewModel) getViewModel()).getEntity().showHome) {
            BudgetItemEntity entity = ((BudgetEditViewModel) getViewModel()).getEntity();
            entity.getClass();
            QueryBuilder queryBuilderL = com.ledger.jz.core.db.h.n(BudgetItemEntity.class).l();
            queryBuilderL.equal(BudgetItemEntity_.showHome, true);
            queryBuilderL.equal(BudgetItemEntity_.bookId, entity.bookId);
            Query queryD = queryBuilderL.build();
            boolean z4 = queryD.count() < 18;
            queryD.close();
            if (!z4) {
                Toaster.show((CharSequence) BaseApplication.f1092a.getString(com.ledger.jz.R.string.budget_show_home_tip, 18));
                return;
            }
        }
        if (((BudgetEditViewModel) getViewModel()).isEditMode() || ((BudgetEditViewModel) getViewModel()).getEntity().detailType == 2 || ((BudgetEditViewModel) getViewModel()).getEntity().amount > 0.0d) {
            handleSave(strK);
        } else {
            Toaster.show(com.ledger.jz.R.string.budget_create_tip_amount);
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public void updateAccount() {
        long[] accountIds = ((BudgetEditViewModel) getViewModel()).getAccountIds();
        if (accountIds == null) {
            this.mBinding.tvAccount.setText(com.ledger.jz.R.string.detail_type_all);
        } else {
            this.mBinding.tvAccount.setText(SearchFilterViewModel.getAccountName(accountIds));
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r1v12, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r1v2, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r1v23, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r1v27, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r1v7, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: ViewModel */
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void updateAmountInfo() {
        if (!com.ledger.jz.core.util.d.z(((BudgetEditViewModel) getViewModel()).getEntity().d(), ((BudgetEditViewModel) getViewModel()).getEntity().amount)) {
            this.mBinding.tvAmountInfo.setVisibility(8);
            return;
        }
        StringBuilder sb = new StringBuilder("总额 ");
        sb.append(com.ledger.jz.utils.b.e(((BudgetEditViewModel) getViewModel()).getEntity().d()));
        if (!com.ledger.jz.core.util.d.h(0.0d, ((BudgetEditViewModel) getViewModel()).getEntity().carryOverAmount)) {
            sb.append("  结转 ");
            if (((BudgetEditViewModel) getViewModel()).getEntity().carryOverAmount > 0.0d) {
                sb.append("+");
            }
            sb.append(com.ledger.jz.utils.b.e(((BudgetEditViewModel) getViewModel()).getEntity().carryOverAmount));
        }
        BudgetItemEntity entity = ((BudgetEditViewModel) getViewModel()).getEntity();
        double dA = (!entity.isRepeat || System.currentTimeMillis() <= entity.transferValidTime) ? com.ledger.jz.core.util.d.A(entity.transferAmount) : 0.0d;
        if (!com.ledger.jz.core.util.d.h(0.0d, dA)) {
            sb.append("  预算转移 ");
            if (dA > 0.0d) {
                sb.append("+");
            }
            sb.append(dA);
        }
        this.mBinding.tvAmountInfo.setVisibility(0);
        this.mBinding.tvAmountInfo.setText(sb.toString());
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r0v8, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r1v1, resolved type: ViewModel */
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void updateCarryOver() {
        if (!((BudgetEditViewModel) getViewModel()).getEntity().isCarryOver && !com.ledger.jz.core.util.d.z(((BudgetEditViewModel) getViewModel()).getEntity().carryOverAmount, 0.0d)) {
            this.mBinding.tvAmountOver.setVisibility(8);
        } else {
            this.mBinding.tvAmountOver.setVisibility(0);
            this.mBinding.tvAmountOver.setText(com.ledger.jz.utils.b.a(((BudgetEditViewModel) getViewModel()).getEntity().carryOverAmount));
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public void updateMember() {
        long[] memberIds = ((BudgetEditViewModel) getViewModel()).getMemberIds();
        if (memberIds == null) {
            this.mBinding.tvMember.setText(com.ledger.jz.R.string.detail_type_all);
        } else {
            this.mBinding.tvMember.setText(SearchFilterViewModel.getMemberName(memberIds));
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r2v1, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r2v8, resolved type: ViewModel */
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void updateRepeat() {
        if (((BudgetEditViewModel) getViewModel()).getEntity().isRepeat) {
            this.mBinding.tvStartDate.setVisibility(8);
            this.mBinding.tvEndDate.setVisibility(8);
            this.mBinding.ckbCarryOver.setVisibility(0);
        } else {
            this.mBinding.tvStartDate.setVisibility(0);
            this.mBinding.tvEndDate.setVisibility(0);
            this.mBinding.ckbCarryOver.setVisibility(8);
        }
        String[] stringArray = getResources().getStringArray(com.ledger.jz.R.array.budget_create_repeat);
        this.mBinding.tvRepeat.setText(stringArray[((BudgetEditViewModel) getViewModel()).getEntity().isRepeat ? ((BudgetEditViewModel) getViewModel()).getEntity().type : stringArray.length - 1]);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public void updateShop() {
        long[] shopIds = ((BudgetEditViewModel) getViewModel()).getShopIds();
        if (shopIds == null) {
            this.mBinding.tvShop.setText(com.ledger.jz.R.string.detail_type_all);
        } else {
            this.mBinding.tvShop.setText(SearchFilterViewModel.getShopName(shopIds));
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public void updateTag() {
        long[] tagIds = ((BudgetEditViewModel) getViewModel()).getTagIds();
        if (tagIds == null) {
            this.mBinding.tvTag.setText(com.ledger.jz.R.string.detail_type_all);
        } else {
            this.mBinding.tvTag.setText(SearchFilterViewModel.getTagName(tagIds));
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public void updateType() {
        long[] typeIds = ((BudgetEditViewModel) getViewModel()).getTypeIds();
        if (typeIds == null) {
            this.mBinding.tvType.setText(com.ledger.jz.R.string.detail_type_all);
        } else {
            this.mBinding.tvType.setText(SearchFilterViewModel.getTypeName(typeIds));
        }
    }
    public void initContentView() {
        BudgetCreateActivityBinding budgetCreateActivityBindingInflate = BudgetCreateActivityBinding.inflate(getLayoutInflater());
        this.mBinding = budgetCreateActivityBindingInflate;
        setContentView(budgetCreateActivityBindingInflate.getRoot());
    }

    /* JADX DEBUG: Method merged with bridge method: initView(Lcom/ledger/base/activity/BaseViewModel;)V */
    /* JADX DEBUG: Multi-variable search result rejected for r0v57, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r0v62, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public void initView(BudgetEditViewModel budgetEditViewModel) {
        if (budgetEditViewModel.getEntity().detailType == 2) {
            setActionBarTitle(com.ledger.jz.R.string.budget_balance);
            this.mBinding.tvAmount.setTitle(getString(com.ledger.jz.R.string.budget_create_amount_income));
            this.mBinding.ckbCarryOver.setSubTitle(com.ledger.jz.R.string.budget_create_carry_over_income);
        } else if (budgetEditViewModel.getEntity().detailType == 1) {
            setActionBarTitle(com.ledger.jz.R.string.budget_income);
            this.mBinding.tvAmount.setTitle(getString(com.ledger.jz.R.string.budget_create_amount_income));
            this.mBinding.tvAmount.setSubTitle("");
            this.mBinding.ckbCarryOver.setSubTitle(com.ledger.jz.R.string.budget_create_carry_over_income);
        } else {
            setActionBarTitle(com.ledger.jz.R.string.budget_speeding);
            this.mBinding.tvAmount.setTitle(getString(com.ledger.jz.R.string.budget_create_amount));
            this.mBinding.tvAmount.setSubTitle("");
        }
        this.mBinding.edtName.setText(budgetEditViewModel.getEntity().name);
        TextInputEditText textInputEditText = this.mBinding.edtName;
        textInputEditText.setSelection(textInputEditText.getText().length());
        if (!budgetEditViewModel.isEditMode() && TextUtils.isEmpty(budgetEditViewModel.getEntity().name)) {
            z.n(this.mBinding.edtName, getActivity());
        }
        updateType();
        updateAccount();
        updateMember();
        updateTag();
        updateShop();
        updateCarryOver();
        updateAmountInfo();
        this.mBinding.tvAmount.setText(com.ledger.jz.utils.b.a(budgetEditViewModel.getEntity().amount));
        l3.b.g(budgetEditViewModel.getEntity().icon, budgetEditViewModel.getEntity().detailType, this.mBinding.imgIcon);
        this.mBinding.layoutIcon.setOnClickListener(new e(this, 2));
        this.mBinding.ckbCarryOver.setChecked(budgetEditViewModel.getEntity().isCarryOver);
        this.mBinding.ckbCarryOver.setOnCheckedChangeListener(new g(this, budgetEditViewModel, 0));
        if (budgetEditViewModel.getEntity().isDefault) {
            this.mBinding.tvRepeat.setVisibility(8);
        } else {
            this.mBinding.tvRepeat.setOnClickListener(new d(this, budgetEditViewModel, 2));
            updateRepeat();
        }
        this.mBinding.tvStartDate.setOnClickListener(new d(this, budgetEditViewModel, 3));
        if (budgetEditViewModel.getEntity().startDate != null) {
            this.mBinding.tvStartDate.setText(o1.h.v(budgetEditViewModel.getEntity().startDate.getTime()));
        }
        this.mBinding.tvEndDate.setOnClickListener(new d(this, budgetEditViewModel, 4));
        if (budgetEditViewModel.getEntity().endDate != null) {
            this.mBinding.tvEndDate.setText(o1.h.v(budgetEditViewModel.getEntity().endDate.getTime()));
        }
        this.mBinding.tvType.setOnClickListener(new d(this, budgetEditViewModel, 5));
        this.mBinding.tvAccount.setOnClickListener(new d(this, budgetEditViewModel, 6));
        this.mBinding.tvMember.setOnClickListener(new d(this, budgetEditViewModel, 7));
        this.mBinding.tvTag.setOnClickListener(new d(this, budgetEditViewModel, 8));
        this.mBinding.tvShop.setOnClickListener(new d(this, budgetEditViewModel, 0));
        this.mBinding.tvAmount.setOnClickListener(new d(this, budgetEditViewModel, 1));
        this.mBinding.tvAmountOver.setOnClickListener(new e(this, 0));
        this.mRootBinding.btnSave.setOnClickListener(new e(this, 1));
        this.mBinding.ckbHome.setChecked(((BudgetEditViewModel) getViewModel()).getEntity().showHome);
        this.mBinding.ckbHome.setOnCheckedChangeListener(new f(this, 0));
        this.mBinding.ckbHide.setChecked(((BudgetEditViewModel) getViewModel()).getEntity().isHide);
        this.mBinding.ckbHide.setOnCheckedChangeListener(new f(this, 1));
    }

    /* JADX DEBUG: Method merged with bridge method: initViewModel(Landroid/os/Bundle;)Lcom/ledger/base/activity/BaseViewModel; */
    public BudgetEditViewModel initViewModel(Bundle bundle) {
        return (BudgetEditViewModel) new ViewModelProvider(this).get(BudgetEditViewModel.class);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r2v1, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r2v10, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r2v12, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r2v14, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r2v16, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r2v4, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r2v8, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r3v3, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public void onActivityResult(int i10, int i11, @Nullable Intent intent) {
        super.onActivityResult(i10, i11, intent);
        if (i11 != -1 || intent == null) {
            return;
        }
        if (i10 == 0) {
            ((BudgetEditViewModel) getViewModel()).setTypeIds(intent.getLongArrayExtra("result"));
            updateType();
            return;
        }
        if (i10 == 2) {
            ((BudgetEditViewModel) getViewModel()).setAccountIds(intent.getLongArrayExtra("result"));
            updateAccount();
            return;
        }
        if (i10 == 3) {
            ((BudgetEditViewModel) getViewModel()).setMemberIds(intent.getLongArrayExtra("result"));
            updateMember();
            return;
        }
        if (i10 == 5) {
            ((BudgetEditViewModel) getViewModel()).setTagIds(intent.getLongArrayExtra("result"));
            updateTag();
        } else if (i10 == 4) {
            ((BudgetEditViewModel) getViewModel()).setShopIds(intent.getLongArrayExtra("result"));
            updateShop();
        } else if (i10 == 1) {
            ((BudgetEditViewModel) getViewModel()).getEntity().icon = intent.getStringExtra("result");
            l3.b.g(((BudgetEditViewModel) getViewModel()).getEntity().icon, ((BudgetEditViewModel) getViewModel()).getEntity().detailType, this.mBinding.imgIcon);
        }
    }
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(com.ledger.jz.R.menu.common_action_menu_save, menu);
        return true;
    }
    public boolean onOptionsItemSelected(@NonNull MenuItem menuItem) {
        if (menuItem.getItemId() != com.ledger.jz.R.id.action_save) {
            return super.onOptionsItemSelected(menuItem);
        }
        save();
        return true;
    }
    public boolean useBottomBar() {
        return true;
    }
}
