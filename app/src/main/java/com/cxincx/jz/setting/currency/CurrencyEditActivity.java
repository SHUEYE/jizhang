package com.cxincx.jz.setting.currency;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import androidx.lifecycle.ViewModelProvider;
import com.cxincx.jz.databinding.CurrencyEditActivityBinding;
import com.cxincx.jz.main.budget.g;
import com.cxincx.jz.setting.auto.s;
import com.cxincx.jz.setting.base.BaseEditActivity;
import com.cxincx.jz.setting.currency.vm.CurrencyEditViewModel;
import com.hjq.toast.Toaster;
import kotlin.collections.z;

/* JADX INFO: loaded from: classes3.dex */
public class CurrencyEditActivity extends BaseEditActivity<CurrencyEditViewModel> {
    public CurrencyEditActivityBinding mBinding;

    public static Intent create(Context context, long j3) {
        return com.cxincx.jz.account.vm.e.a(context, CurrencyEditActivity.class, "init", j3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showDeleteDialog() {
        com.cxincx.jz.widget.dialog.d.e(this, getString(com.cxincx.jz.R.string.currency_delete), new s(9, this));
    }

    /* JADX DEBUG: Method merged with bridge method: getCreateTitle(Lcom/cxincx/jz/setting/base/BaseEditViewModel;)Ljava/lang/String; */
    public String getCreateTitle(CurrencyEditViewModel currencyEditViewModel) {
        return null;
    }

    /* JADX DEBUG: Method merged with bridge method: getEditTitle(Lcom/cxincx/jz/setting/base/BaseEditViewModel;)Ljava/lang/String; */
    public String getEditTitle(CurrencyEditViewModel currencyEditViewModel) {
        return null;
    }
    public void initContentView() {
        CurrencyEditActivityBinding currencyEditActivityBindingInflate = CurrencyEditActivityBinding.inflate(getLayoutInflater());
        this.mBinding = currencyEditActivityBindingInflate;
        setContentView(currencyEditActivityBindingInflate.getRoot());
    }

    /* JADX DEBUG: Method merged with bridge method: initView(Lcom/cxincx/base/activity/BaseViewModel;)V */
    /* JADX DEBUG: Method merged with bridge method: initView(Lcom/cxincx/jz/setting/base/BaseEditViewModel;)V */
    public void initView(CurrencyEditViewModel currencyEditViewModel) {
        super.initView(currencyEditViewModel);
        if (!currencyEditViewModel.getEntity().custom) {
            setActionBarTitle(currencyEditViewModel.getEntity().name);
            this.mBinding.switchAuto.setVisibility(0);
            this.mBinding.edtNameLayout.setVisibility(8);
            this.mBinding.edtCodeLayout.setVisibility(8);
            this.mBinding.edtRate.setText(String.valueOf(currencyEditViewModel.getEntity().f()));
            this.mBinding.switchAuto.setChecked(currencyEditViewModel.getEntity().auto);
            this.mBinding.switchAuto.setOnCheckedChangeListener(new g(this, currencyEditViewModel, 2));
            this.mBinding.edtRateLayout.setEnabled(!currencyEditViewModel.getEntity().auto);
            return;
        }
        this.mBinding.edtName.setText(currencyEditViewModel.getEntity().name);
        this.mBinding.edtCode.setText(currencyEditViewModel.getEntity().code);
        this.mBinding.switchAuto.setVisibility(8);
        this.mBinding.edtNameLayout.setVisibility(0);
        this.mBinding.edtCodeLayout.setVisibility(0);
        this.mBinding.edtRateLayout.setEnabled(true);
        if (currencyEditViewModel.isNewCreate()) {
            setActionBarTitle(com.cxincx.jz.R.string.currency_create_label);
            z.n(this.mBinding.edtName, this);
        } else {
            this.mBinding.edtRate.setText(String.valueOf(currencyEditViewModel.getEntity().f()));
            this.mBinding.btnDelete.setVisibility(0);
            this.mBinding.btnDelete.setOnClickListener(new com.cxincx.jz.book.a(23, this));
        }
    }

    /* JADX DEBUG: Method merged with bridge method: initViewModel(Landroid/os/Bundle;)Lcom/cxincx/base/activity/BaseViewModel; */
    public CurrencyEditViewModel initViewModel(Bundle bundle) {
        return (CurrencyEditViewModel) new ViewModelProvider(this).get(CurrencyEditViewModel.class);
    }

    /* JADX DEBUG: Method merged with bridge method: onClickSave(Lcom/cxincx/jz/setting/base/BaseEditViewModel;)V */
    public void onClickSave(CurrencyEditViewModel currencyEditViewModel) {
        String str;
        String str2;
        if (currencyEditViewModel.getEntity().custom) {
            Editable text = this.mBinding.edtName.getText();
            if (text == null) {
                Toaster.show(com.cxincx.jz.R.string.currency_name_empty);
                return;
            }
            String strTrim = text.toString().trim();
            if (TextUtils.isEmpty(strTrim)) {
                Toaster.show(com.cxincx.jz.R.string.currency_name_empty);
                return;
            }
            if (currencyEditViewModel.verifyName(strTrim)) {
                Toaster.show(com.cxincx.jz.R.string.currency_name_same);
                return;
            }
            Editable text2 = this.mBinding.edtCode.getText();
            if (TextUtils.isEmpty(text2)) {
                Toaster.show(com.cxincx.jz.R.string.currency_code_empty);
                return;
            }
            String upperCase = text2.toString().toUpperCase();
            if (currencyEditViewModel.verifyCode(upperCase)) {
                Toaster.show(com.cxincx.jz.R.string.currency_code_same);
                return;
            } else {
                str = strTrim;
                str2 = upperCase;
            }
        } else {
            str = null;
            str2 = null;
        }
        Editable text3 = this.mBinding.edtRate.getText();
        if (TextUtils.isEmpty(text3)) {
            Toaster.show(com.cxincx.jz.R.string.currency_rate_empty);
            return;
        }
        float f3 = Float.parseFloat(text3.toString());
        if (f3 <= 0.0f || f3 > 99999.0f) {
            Toaster.show(com.cxincx.jz.R.string.currency_rate_error);
        } else {
            if (currencyEditViewModel.isNewCreate()) {
                o1.a.w(this, 23, new a(this, currencyEditViewModel, str, str2, f3), null, true);
                return;
            }
            currencyEditViewModel.save(str, str2, f3);
            setResult(-1);
            finish();
        }
    }
}
