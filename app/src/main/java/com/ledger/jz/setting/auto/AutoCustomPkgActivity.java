package com.ledger.jz.setting.auto;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import androidx.annotation.NonNull;
import com.ledger.base.activity.BaseViewModel;
import com.ledger.jz.base.XxSettingActivity;
import com.ledger.jz.databinding.AutoCustomPkgActivityBinding;
import com.hjq.toast.Toaster;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes3.dex */
public class AutoCustomPkgActivity extends XxSettingActivity<BaseViewModel> {
    public AutoCustomPkgActivityBinding mBinding;

    public static Intent create(Context context, int i10, ArrayList<String> arrayList) {
        Intent intent = new Intent(context, (Class<?>) AutoCustomPkgActivity.class);
        intent.putExtra("init", i10);
        intent.putExtra("init2", arrayList);
        return intent;
    }

    public boolean isValidPackageName(String str) {
        return Pattern.compile("^[a-z][a-z0-9_]*(\\.[a-z][a-z0-9_]*)*$").matcher(str).matches();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void save() {
        String[] strArrSplit = this.mBinding.edt.getText().toString().trim().split("\n");
        ArrayList arrayList = new ArrayList();
        for (String str : strArrSplit) {
            if (str != null && !str.trim().isEmpty()) {
                if (!isValidPackageName(str)) {
                    Toaster.show((CharSequence) getString(com.ledger.jz.R.string.auto_config_pkg_error, str));
                    return;
                }
                arrayList.add(str);
            }
        }
        Intent intent = new Intent();
        if (!arrayList.isEmpty()) {
            intent.putExtra("result", arrayList);
        }
        setResult(-1, intent);
        finish();
    }
    public void initContentView() {
        AutoCustomPkgActivityBinding autoCustomPkgActivityBindingInflate = AutoCustomPkgActivityBinding.inflate(getLayoutInflater());
        this.mBinding = autoCustomPkgActivityBindingInflate;
        setContentView(autoCustomPkgActivityBindingInflate.getRoot());
    }
    public void initView(BaseViewModel baseViewModel) {
        this.mBinding.tvTip.setOnClickListener(new f(this, 0));
        setActionBarTitle(getString(getIntent().getIntExtra("init", com.ledger.jz.R.string.auto_config_wx_pkg)));
        ArrayList<String> stringArrayListExtra = getIntent().getStringArrayListExtra("init2");
        StringBuilder sb = new StringBuilder();
        if (k0.a.C(stringArrayListExtra)) {
            Iterator<String> it = stringArrayListExtra.iterator();
            while (it.hasNext()) {
                sb.append(it.next());
                sb.append("\n");
            }
        }
        this.mBinding.edt.setText(sb.toString());
        this.mBinding.btnSave.setOnClickListener(new f(this, 1));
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
