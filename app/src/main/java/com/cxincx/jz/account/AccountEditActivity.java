package com.cxincx.jz.account;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.Menu;
import android.view.MenuItem;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.ViewModelProvider;
import com.cxincx.jz.account.vm.AccountEditViewModel;
import com.cxincx.jz.base.XxSettingActivity;
import com.cxincx.jz.databinding.AccountCreateActivityBinding;
import com.cxincx.jz.entity.AccountEntity;
import com.google.android.material.textfield.TextInputEditText;
import com.hjq.toast.Toaster;
import org.greenrobot.eventbus.ThreadMode;

/* JADX INFO: loaded from: classes3.dex */
public class AccountEditActivity extends XxSettingActivity<AccountEditViewModel> {
    public static final String KEY_CREATE = "key_is_create";
    public static final int REQUEST_BOOK = 1;
    public static final int REQUEST_ICON = 0;
    public static final int REQUEST_TYPE = 2;
    public AccountCreateActivityBinding mBinding;

    public static Intent create(Context context, int i10, int i11, String str, String str2) {
        Intent intent = new Intent(context, (Class<?>) AccountEditActivity.class);
        intent.putExtra(KEY_CREATE, true);
        intent.putExtra("init", i10);
        intent.putExtra("init2", i11);
        intent.putExtra("init3", str);
        intent.putExtra("init4", str2);
        return intent;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v3, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r4v2, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r4v7, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r5v21, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r5v25, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r6v0, resolved type: ViewModel */
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void doSave() {
        String strK = androidx.appcompat.app.f.k(this.mBinding.edtName);
        if (TextUtils.isEmpty(strK)) {
            Toaster.show(com.cxincx.jz.R.string.account_create_error_empty);
            this.mBinding.edtName.requestFocus();
            return;
        }
        if (((AccountEditViewModel) getViewModel()).verifySomeName(strK)) {
            this.mBinding.edtName.requestFocus();
            return;
        }
        String string = this.mBinding.tvAmount.getText().toString();
        double dB = !TextUtils.isEmpty(string) ? com.cxincx.jz.core.util.d.B(string) : 0.0d;
        double dB2 = ((AccountEditViewModel) getViewModel()).getEntity().type == 2 ? com.cxincx.jz.core.util.d.B(this.mBinding.tvLimit.getText().toString()) : 0.0d;
        if (((AccountEditViewModel) getViewModel()).getEntity().shareId > 0 && ((AccountEntity) com.cxincx.jz.core.db.h.n(AccountEntity.class).d(((AccountEditViewModel) getViewModel()).getEntity().shareId)).currency != ((AccountEditViewModel) getViewModel()).getEntity().currency) {
            Toaster.show(com.cxincx.jz.R.string.account_create_credit_limit_share_currency);
            return;
        }
        ((AccountEditViewModel) getViewModel()).save(strK, dB, androidx.appcompat.app.f.k(this.mBinding.edtRemark), androidx.appcompat.app.f.k(this.mBinding.edtCard), androidx.appcompat.app.f.k(this.mBinding.edtOther), dB2, this.mBinding.switchHide.c.isChecked(), this.mBinding.switchHideAuto.isChecked() ? 1 : 0, this.mBinding.switchInclude.c.isChecked(), this.mBinding.switchRecord.c.isChecked(), !this.mBinding.switchRanking.c.isChecked());
        d3.b.a("save_account");
        finish();
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: ViewModel */
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void doSaveVip() {
        if (((AccountEditViewModel) getViewModel()).isEditMode() || com.cxincx.jz.core.db.h.n(AccountEntity.class).c(0L) < s5.a.q(50, -50)) {
            doSave();
        } else {
            o1.a.w(this, 40, new d(3, this), null, true);
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: ViewModel */
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void save() {
        if (((AccountEditViewModel) getViewModel()).isShowUpdateCurrencyTip()) {
            com.cxincx.jz.widget.dialog.d.g(this, com.cxincx.jz.R.string.tip, com.cxincx.jz.R.string.account_edit_currency_tip, com.cxincx.jz.R.string.account_edit_currency_tip_btn, new t(3, this));
        } else {
            doSaveVip();
        }
    }

    public static void showDeleteAccountDialog(Activity activity, AccountEntity accountEntity) {
        if (accountEntity == null) {
            return;
        }
        com.cxincx.jz.widget.dialog.d.e(activity, activity.getString(com.cxincx.jz.R.string.account_delete_msg), new com.cxincx.jz.setting.auto.accessibility.f(2, accountEntity, activity));
    }

    public static void start(Context context, int i10, int i11, String str, String str2) {
        context.startActivity(create(context, i10, i11, str, str2));
    }

    public static void startToEdit(Context context, AccountEntity accountEntity) {
        Intent intent = new Intent(context, (Class<?>) AccountEditActivity.class);
        intent.putExtra(KEY_CREATE, false);
        intent.putExtra("init", accountEntity.id);
        intent.putExtra("init2", accountEntity.balanceCurrency);
        intent.putExtra("init4", accountEntity.r());
        context.startActivity(intent);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r3v1, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r3v5, resolved type: ViewModel */
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void updateRepayType() {
        AccountEntity entity = ((AccountEditViewModel) getViewModel()).getEntity();
        if (entity.repayDayType == 1) {
            this.mBinding.tvRepay.setTitle(com.cxincx.jz.R.string.account_create_credit_repay2);
            this.mBinding.tvRepay.setText(((AccountEditViewModel) getViewModel()).getRepayDelay()[entity.repayDate - 1]);
        } else {
            this.mBinding.tvRepay.setTitle(com.cxincx.jz.R.string.account_create_credit_repay);
            this.mBinding.tvRepay.setText(((AccountEditViewModel) getViewModel()).getRepayDate()[entity.repayDate - 1]);
        }
    }

    public void updateView(AccountEditViewModel accountEditViewModel) {
        int i10 = 2;
        int i11 = 1;
        int i12 = accountEditViewModel.getEntity().type;
        this.mBinding.layoutType.setText(accountEditViewModel.getTypeName());
        int i13 = 0;
        if (accountEditViewModel.getEntity().type == 0) {
            this.mBinding.edtCardLayout.setVisibility(8);
        } else {
            this.mBinding.edtCardLayout.setVisibility(0);
            this.mBinding.edtCard.setText(accountEditViewModel.getEntity().cardNum);
        }
        if (accountEditViewModel.getEntity().type == 2) {
            this.mBinding.tvAmount.setText(com.cxincx.jz.utils.b.a(accountEditViewModel.getEntity().balanceCurrency * (-1.0d)));
        } else {
            this.mBinding.tvAmount.setText(com.cxincx.jz.utils.b.a(accountEditViewModel.getEntity().balanceCurrency));
        }
        if (i12 != 2) {
            if (i12 != 7) {
                this.mBinding.layoutCredit.setVisibility(8);
                this.mBinding.tvAmount.setSubTitle("");
                return;
            } else {
                this.mBinding.tvAmount.setSubTitle(com.cxincx.jz.R.string.account_create_amount_borrow);
                this.mBinding.layoutCredit.setVisibility(8);
                this.mBinding.edtNameLayout.setHint(com.cxincx.jz.R.string.account_create_name_borrow);
                return;
            }
        }
        this.mBinding.layoutCredit.setVisibility(0);
        this.mBinding.tvAmount.setTitle(getString(com.cxincx.jz.R.string.account_create_amount_credit));
        this.mBinding.switchInclude.setChecked(accountEditViewModel.getEntity().isInclude);
        this.mBinding.tvLimit.setText(com.cxincx.jz.utils.b.a(accountEditViewModel.getEntity().limit));
        this.mBinding.tvBilling.setText(getString(com.cxincx.jz.R.string.account_create_credit_date, Integer.valueOf(accountEditViewModel.getEntity().billingDate)));
        this.mBinding.switchRanking.setChecked(!accountEditViewModel.getEntity().isNotRanking);
        this.mBinding.tvLimitShare.setText(accountEditViewModel.getShareAccountName());
        this.mBinding.tvLimitShare.setOnClickListener(new x(this, accountEditViewModel, i11));
        this.mBinding.tvLimit.setOnClickListener(new y(this, i13));
        this.mBinding.tvBilling.setOnClickListener(new x(this, accountEditViewModel, i10));
        this.mBinding.tvRepay.setOnClickListener(new x(this, accountEditViewModel, 3));
        String[] strArr = {getString(com.cxincx.jz.R.string.account_create_credit_repay_type_fix), getString(com.cxincx.jz.R.string.account_create_credit_repay_type_delay)};
        this.mBinding.tvRepayType.setText(strArr[accountEditViewModel.getEntity().repayDayType]);
        this.mBinding.tvRepayType.setOnClickListener(new a0(this, strArr, i13));
        updateRepayType();
        String[] strArr2 = {getString(com.cxincx.jz.R.string.account_create_credit_repay_notify_none), getString(com.cxincx.jz.R.string.account_create_credit_repay_notify_current), getString(com.cxincx.jz.R.string.account_create_credit_repay_notify_current_3), getString(com.cxincx.jz.R.string.account_create_credit_repay_notify_current_7)};
        this.mBinding.tvRepayNotify.setText(strArr2[accountEditViewModel.getEntity().notifyType]);
        this.mBinding.tvRepayNotify.setOnClickListener(new a0(this, strArr2, i11));
        this.mBinding.tvAmount.setSubTitle(com.cxincx.jz.R.string.account_create_credit_tip);
    }
    public void initContentView() {
        AccountCreateActivityBinding accountCreateActivityBindingInflate = AccountCreateActivityBinding.inflate(getLayoutInflater());
        this.mBinding = accountCreateActivityBindingInflate;
        setContentView(accountCreateActivityBindingInflate.getRoot());
    }

    /* JADX DEBUG: Method merged with bridge method: initView(Lcom/cxincx/base/activity/BaseViewModel;)V */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public void initView(AccountEditViewModel accountEditViewModel) {
        int i10 = 8;
        int i11 = 7;
        int i12 = 4;
        int i13 = 2;
        int i14 = 0;
        char c = 1;
        char c10 = 1;
        int i15 = accountEditViewModel.getEntity().type;
        if (accountEditViewModel.isEditMode()) {
            setActionBarTitle(getString(com.cxincx.jz.R.string.account_edit_title));
        } else {
            setActionBarTitle(getString(com.cxincx.jz.R.string.account_create_title, accountEditViewModel.getTypeName()));
            if (i15 == 2) {
                this.mBinding.tvTip.setText("信用卡的消费与还款如何记账？");
                this.mBinding.tvTip.setOnClickListener(new y(this, c != 0 ? 1 : 0));
                this.mBinding.tvTip.autoVisibility("account_create_credit_tip");
            } else if (i15 == 4) {
                this.mBinding.tvTip.setText("理财场景如何记账？");
                this.mBinding.tvTip.setOnClickListener(new y(this, i13));
                this.mBinding.tvTip.autoVisibility("account_create_invest_tip");
            }
        }
        if (i15 == 7 || !accountEditViewModel.isEditMode()) {
            this.mBinding.layoutType.setVisibility(8);
        } else {
            this.mBinding.layoutType.setVisibility(0);
            this.mBinding.layoutType.setOnClickListener(new y(this, 3));
        }
        if (com.cxincx.jz.core.state.d.O) {
            this.mBinding.tvCurrency.setVisibility(8);
        } else {
            this.mBinding.tvCurrency.setText(com.cxincx.jz.setting.currency.c.d(accountEditViewModel.getEntity().currency).name);
            this.mBinding.tvCurrency.setOnClickListener(new y(this, i12));
        }
        this.mBinding.edtName.setText(accountEditViewModel.getEntity().name);
        TextInputEditText textInputEditText = this.mBinding.edtName;
        textInputEditText.setSelection(textInputEditText.getText().length());
        if (!accountEditViewModel.isEditMode() && TextUtils.isEmpty(accountEditViewModel.getEntity().name)) {
            kotlin.collections.z.n(this.mBinding.edtName, getActivity());
        }
        this.mBinding.edtRemark.setText(accountEditViewModel.getEntity().remark);
        this.mBinding.edtOther.setText(accountEditViewModel.getEntity().otherInfo);
        com.cxincx.jz.core.db.a.l(accountEditViewModel.getEntity(), this.mBinding.imgIcon);
        this.mBinding.layoutIcon.setOnClickListener(new y(this, 5));
        this.mBinding.tvAmount.setOnClickListener(new y(this, 6));
        this.mBinding.switchHide.setChecked(accountEditViewModel.getEntity().isHide);
        this.mBinding.switchHideAuto.setOnCheckedChangeListener(new c(this, c10 != 0 ? 1 : 0));
        this.mBinding.switchHideAuto.setChecked(accountEditViewModel.getEntity().hideType == 1);
        this.mBinding.switchRecord.setChecked(accountEditViewModel.getEntity().isRecordNetAssets);
        this.mRootBinding.btnSave.setOnClickListener(new y(this, i11));
        if (accountEditViewModel.isEditMode()) {
            this.mRootBinding.btnCancel.setVisibility(0);
            this.mRootBinding.btnCancel.setText(com.cxincx.jz.R.string.action_delete);
            this.mRootBinding.btnCancel.setOnClickListener(new y(this, i10));
        }
        if (com.cxincx.jz.core.state.d.I) {
            this.mBinding.layoutBook.setVisibility(8);
        } else {
            this.mBinding.layoutBook.setText(accountEditViewModel.getBooksName());
            this.mBinding.layoutBook.setOnClickListener(new x(this, accountEditViewModel, i14));
        }
        updateView(accountEditViewModel);
    }

    /* JADX DEBUG: Method merged with bridge method: initViewModel(Landroid/os/Bundle;)Lcom/cxincx/base/activity/BaseViewModel; */
    public AccountEditViewModel initViewModel(Bundle bundle) {
        AccountEditViewModel accountEditViewModel = (AccountEditViewModel) new ViewModelProvider(this).get(AccountEditViewModel.class);
        Intent intent = getIntent();
        boolean booleanExtra = intent.getBooleanExtra(KEY_CREATE, true);
        String stringExtra = intent.getStringExtra("init4");
        if (!booleanExtra) {
            accountEditViewModel.init(intent.getLongExtra("init", -1L), intent.getDoubleExtra("init2", 0.0d), stringExtra);
            return accountEditViewModel;
        }
        accountEditViewModel.init(intent.getStringExtra("init3"), intent.getIntExtra("init", 0), intent.getIntExtra("init2", 0), stringExtra);
        return accountEditViewModel;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r4v1, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r4v12, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r4v4, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r4v6, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r5v1, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r5v11, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r5v8, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public void onActivityResult(int i10, int i11, @Nullable Intent intent) {
        super.onActivityResult(i10, i11, intent);
        if (i10 == 0 && i11 == -1 && intent != null) {
            AccountEntity entity = ((AccountEditViewModel) getViewModel()).getEntity();
            if (entity != null) {
                entity.icon = intent.getStringExtra("result");
                com.cxincx.jz.core.db.a.l(entity, this.mBinding.imgIcon);
                return;
            }
            return;
        }
        if (i10 == 1 && i11 == -1 && intent != null) {
            long[] longArrayExtra = intent.getLongArrayExtra("result");
            ((AccountEditViewModel) getViewModel()).getEntity().books = k0.a.K(longArrayExtra);
            this.mBinding.layoutBook.setText(((AccountEditViewModel) getViewModel()).getBooksName());
            return;
        }
        if (i10 == 2 && i11 == -1 && intent != null) {
            ((AccountEditViewModel) getViewModel()).getEntity().type = intent.getIntExtra("result", ((AccountEditViewModel) getViewModel()).getEntity().type);
            ((AccountEditViewModel) getViewModel()).setTypeName(intent.getStringExtra("result2"));
            updateView((AccountEditViewModel) getViewModel());
        }
    }
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        da.e.b().i(this);
    }
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(com.cxincx.jz.R.menu.common_action_menu_save, menu);
        return true;
    }
    public void onDestroy() {
        super.onDestroy();
        da.e.b().k(this);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r0v3, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r0v7, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    @da.k(threadMode = ThreadMode.MAIN)
    public void onEventTypeNameChanged(z2.c cVar) {
        if (((AccountEditViewModel) getViewModel()).isEditMode() && ((AccountEditViewModel) getViewModel()).getEntity().type == cVar.f9568a) {
            AccountEditViewModel accountEditViewModel = (AccountEditViewModel) getViewModel();
            String str = cVar.f9569b;
            accountEditViewModel.setTypeName(str);
            this.mBinding.layoutType.setText(str);
        }
    }
    public boolean onOptionsItemSelected(@NonNull MenuItem menuItem) {
        if (menuItem.getItemId() != com.cxincx.jz.R.id.action_save) {
            return super.onOptionsItemSelected(menuItem);
        }
        save();
        return true;
    }
    public boolean useBottomBar() {
        return true;
    }
}
