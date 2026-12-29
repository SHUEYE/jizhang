package com.ledger.jz.setting;

import android.content.DialogInterface;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import androidx.annotation.NonNull;
import com.ledger.base.activity.BaseViewModel;
import com.ledger.jz.base.XxSettingActivity;
import com.ledger.jz.databinding.SettingAutoNotifyActivityBinding;
import com.ledger.jz.entity.AccountBookEntity;
import com.ledger.jz.entity.AccountEntity;
import com.ledger.jz.entity.AppConfigEntity;
import com.ledger.jz.entity.ConfigEntity;

/* JADX INFO: loaded from: classes3.dex */
public class AutoNotifySettingActivity extends XxSettingActivity<BaseViewModel> {
    public SettingAutoNotifyActivityBinding mBinding;

    /* JADX INFO: Access modifiers changed from: private */
    public String getNotifyTypeName(int i10) {
        if (i10 == -1) {
            return getString(com.ledger.jz.R.string.action_no_show);
        }
        if (i10 == -2) {
            return getString(com.ledger.jz.R.string.auto_notify_type_account);
        }
        if (i10 >= 0) {
            return ConfigEntity.TYPE.get(Integer.valueOf(i10));
        }
        AccountEntity accountEntity = (AccountEntity) com.ledger.jz.core.db.h.n(AccountEntity.class).d((i10 * (-1)) - 100);
        return (accountEntity == null || accountEntity.isDelete) ? getString(com.ledger.jz.R.string.action_no_show) : getString(com.ledger.jz.R.string.auto_notify_type_account_balance, accountEntity.name);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showNotifyTypeDialog(DialogInterface.OnClickListener onClickListener) {
        com.ledger.jz.widget.dialog.d.k(this, com.ledger.jz.R.array.auto_notify_type2, new com.ledger.jz.setting.auto.accessibility.f(6, this, onClickListener, false));
    }
    public void initContentView() {
        SettingAutoNotifyActivityBinding settingAutoNotifyActivityBindingInflate = SettingAutoNotifyActivityBinding.inflate(getLayoutInflater());
        this.mBinding = settingAutoNotifyActivityBindingInflate;
        setContentView(settingAutoNotifyActivityBindingInflate.getRoot());
    }
    public void initView(BaseViewModel baseViewModel) {
        this.mBinding.layoutSwitchCreate.getSwitch().setChecked(!AppConfigEntity.a("auto_hide_create", false));
        this.mBinding.layoutSwitchCreate.getSwitch().setOnCheckedChangeListener(new t(this, 0));
        this.mBinding.layoutSwitchLogo.getSwitch().setChecked(!AppConfigEntity.a("auto_hide_logo", false));
        this.mBinding.layoutSwitchLogo.getSwitch().setOnCheckedChangeListener(new t(this, 1));
        this.mBinding.layoutSwitchContent.getSwitch().setChecked(AppConfigEntity.a("auto_notify_only_show_title", false));
        this.mBinding.layoutSwitchContent.getSwitch().setOnCheckedChangeListener(new t(this, 2));
        this.mBinding.layoutSwitchTemplate.getSwitch().setChecked(!AppConfigEntity.a("auto_hide_template", false));
        this.mBinding.layoutSwitchTemplate.getSwitch().setOnCheckedChangeListener(new t(this, 3));
        int iB = AppConfigEntity.b("auto_notify_action", 0);
        if (iB == 0) {
            this.mBinding.rbAction1.setChecked(true);
        } else if (iB == 1) {
            this.mBinding.rbAction2.setChecked(true);
        } else {
            this.mBinding.rbAction3.setChecked(true);
        }
        this.mBinding.rgAction.setOnCheckedChangeListener(new u(0, this));
        this.mBinding.rgStyle.check(AppConfigEntity.b("auto_notify_style", 0) == 0 ? com.ledger.jz.R.id.rb_system : com.ledger.jz.R.id.rb_custom);
        this.mBinding.rgStyle.addOnButtonCheckedListener(new com.ledger.jz.chart.l(5, this));
        boolean z4 = AppConfigEntity.b("auto_notify_style", 0) == 0;
        this.mBinding.layoutSwitchContent.setVisibility(z4 ? 0 : 8);
        this.mBinding.layoutSwitchLogo.setVisibility(!z4 ? 0 : 8);
        this.mBinding.layoutAction.setVisibility(z4 ? 8 : 0);
        this.mBinding.tvTip.setVisibility(z4 ? 0 : 8);
        this.mBinding.layoutNotify.setText(getNotifyTypeName(com.ledger.jz.core.state.d.f9451i));
        this.mBinding.layoutNotify.setOnClickListener(new s(this, 1));
        this.mBinding.layoutNotify2.setText(getNotifyTypeName(com.ledger.jz.core.state.d.f9453j));
        this.mBinding.layoutNotify2.setOnClickListener(new s(this, 2));
        this.mBinding.layoutSetting.setOnClickListener(new s(this, 3));
        boolean z7 = com.ledger.jz.core.state.d.I;
        if (z7) {
            this.mBinding.layoutBook.setVisibility(8);
            return;
        }
        long j3 = z7 ? -1L : com.ledger.jz.core.state.d.f9455k;
        if (j3 > 0) {
            AccountBookEntity accountBookEntity = (AccountBookEntity) com.ledger.jz.core.db.h.n(AccountBookEntity.class).d(j3);
            if (accountBookEntity == null || accountBookEntity.isDelete) {
                com.ledger.jz.core.state.d.f9455k = -1L;
                AppConfigEntity.d(-1L, "auto_notify_book");
                this.mBinding.layoutBook.setText(com.ledger.jz.R.string.auto_book_default_cur);
            } else {
                this.mBinding.layoutBook.setText(accountBookEntity.name);
            }
        } else {
            this.mBinding.layoutBook.setText(com.ledger.jz.R.string.auto_book_default_cur);
        }
        this.mBinding.layoutBook.setOnClickListener(new s(this, 0));
    }
    public BaseViewModel initViewModel(Bundle bundle) {
        return null;
    }
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(com.ledger.jz.R.menu.common_action_menu_info_circle, menu);
        return true;
    }
    public boolean onOptionsItemSelected(@NonNull MenuItem menuItem) {
        if (menuItem.getItemId() != com.ledger.jz.R.id.action_info) {
            return super.onOptionsItemSelected(menuItem);
        }
        HelpActivity.start(getActivity(), "file:///android_asset/support/auto/23.html");
        return true;
    }
}
