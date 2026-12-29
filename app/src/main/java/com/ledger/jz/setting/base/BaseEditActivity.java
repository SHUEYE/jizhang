package com.ledger.jz.setting.base;

import android.content.Intent;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.Button;
import androidx.annotation.NonNull;
import com.ledger.jz.base.XxSettingActivity;
import com.ledger.jz.setting.base.BaseEditViewModel;
import kotlin.collections.z;

/* JADX INFO: loaded from: classes3.dex */
public abstract class BaseEditActivity<ViewModel extends BaseEditViewModel<?>> extends XxSettingActivity<ViewModel> {
    /* JADX DEBUG: Method merged with bridge method: checkViewModel(Lcom/ledger/base/activity/BaseViewModel;)Z */
    public boolean checkViewModel(ViewModel viewmodel) {
        return viewmodel.getEntity() != null;
    }

    public abstract String getCreateTitle(ViewModel viewmodel);

    public abstract String getEditTitle(ViewModel viewmodel);

    /* JADX DEBUG: Method merged with bridge method: initView(Lcom/ledger/base/activity/BaseViewModel;)V */
    public void initView(ViewModel viewmodel) {
        String createTitle = viewmodel.isNewCreate() ? getCreateTitle(viewmodel) : getEditTitle(viewmodel);
        if (createTitle != null) {
            setActionBarTitle(createTitle);
        }
        Button button = (Button) findViewById(com.ledger.jz.R.id.btn_save);
        if (button != null) {
            button.setOnClickListener(new com.ledger.jz.book.a(20, this));
        }
    }

    public abstract void onClickSave(ViewModel viewmodel);
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(com.ledger.jz.R.menu.common_action_menu_save, menu);
        return true;
    }
    public boolean onOptionsItemSelected(@NonNull MenuItem menuItem) {
        if (menuItem.getItemId() != com.ledger.jz.R.id.action_save) {
            return super.onOptionsItemSelected(menuItem);
        }
        onClickSave(getViewModel());
        return true;
    }

    public void saveAndClose(Runnable runnable, boolean z4) {
        z.h(this);
        if (z4) {
            showLoadingDialog(com.ledger.jz.R.string.doing);
            new c5.a(4, this, runnable).f(new Void[0]);
            return;
        }
        runnable.run();
        Intent intent = new Intent();
        intent.putExtra("result", getViewModel().getEntity().a());
        setResult(-1, intent);
        finish();
    }
}
