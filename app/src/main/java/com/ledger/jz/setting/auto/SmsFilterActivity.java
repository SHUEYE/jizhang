package com.ledger.jz.setting.auto;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.Menu;
import android.view.MenuItem;
import androidx.annotation.NonNull;
import com.ledger.base.activity.BaseViewModel;
import com.ledger.jz.base.XxSettingActivity;
import com.ledger.jz.databinding.SmsFilterActivityBinding;
import com.ledger.jz.entity.ConfigEntity;

/* JADX INFO: loaded from: classes3.dex */
public class SmsFilterActivity extends XxSettingActivity<BaseViewModel> {
    public SmsFilterActivityBinding mBinding;

    /* JADX INFO: Access modifiers changed from: private */
    public void save() {
        String[] strArrSplit = this.mBinding.edt.getText().toString().trim().split("\n");
        if (strArrSplit.length > 0) {
            StringBuilder sb = new StringBuilder(strArrSplit[0]);
            if (strArrSplit.length > 1) {
                int length = strArrSplit.length;
                for (int i10 = 1; i10 < length; i10++) {
                    String strTrim = strArrSplit[i10].trim();
                    if (!TextUtils.isEmpty(strTrim)) {
                        sb.append("\n");
                        sb.append(strTrim);
                    }
                }
            }
            com.ledger.jz.core.state.d.s().smsFilter = sb.toString();
        } else {
            com.ledger.jz.core.state.d.s().smsFilter = null;
        }
        com.ledger.jz.core.db.h.n(ConfigEntity.class).j(com.ledger.jz.core.state.d.s());
        finish();
    }
    public void initContentView() {
        SmsFilterActivityBinding smsFilterActivityBindingInflate = SmsFilterActivityBinding.inflate(getLayoutInflater());
        this.mBinding = smsFilterActivityBindingInflate;
        setContentView(smsFilterActivityBindingInflate.getRoot());
    }
    public void initView(BaseViewModel baseViewModel) {
        this.mBinding.edt.setText(com.ledger.jz.core.state.d.s().smsFilter);
        this.mBinding.btnSave.setOnClickListener(new com.ledger.jz.book.a(18, this));
    }
    public BaseViewModel initViewModel(Bundle bundle) {
        return null;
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
}
