package com.ledger.jz.setting.backup;

import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.ViewModelProvider;
import com.ledger.jz.base.XxSettingActivity;
import com.ledger.jz.databinding.BackupActivityBinding;
import com.ledger.jz.entity.AppConfigEntity;
import com.ledger.jz.setting.HelpActivity;
import com.ledger.jz.setting.auto.p;
import com.ledger.jz.setting.backup.vm.BackupViewModel;
import com.hjq.permissions.Permission;
import com.hjq.permissions.XXPermissions;
import da.k;
import org.greenrobot.eventbus.ThreadMode;

/* JADX INFO: loaded from: classes3.dex */
public class BackupActivity extends XxSettingActivity<BackupViewModel> {
    public BackupActivityBinding mBinding;

    /* JADX INFO: Access modifiers changed from: private */
    public void openLocalAutoBackup() {
        XXPermissions.with(this).permission(Permission.MANAGE_EXTERNAL_STORAGE).request(new com.ledger.jz.main.home.f(12, this));
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r1v1, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r1v4, resolved type: ViewModel */
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void updateAccount(boolean z4) {
        int i10;
        if (!((BackupViewModel) getViewModel()).isLoginWeb()) {
            this.mBinding.layoutAccountLogin.setVisibility(8);
            this.mBinding.layoutAccountEmpty.setVisibility(0);
            return;
        }
        this.mBinding.layoutAccountLogin.setVisibility(0);
        this.mBinding.layoutAccountEmpty.setVisibility(8);
        this.mBinding.tvAccount.setText(((BackupViewModel) getViewModel()).getWebUserName());
        TextView textView = this.mBinding.tvAccount;
        i4.d syncConfig = ((BackupViewModel) getViewModel()).getSyncConfig();
        i10 = syncConfig.h() ? com.ledger.jz.R.drawable.ic_logo_jgy : com.ledger.jz.R.drawable.ic_cloud_outline;
        Drawable drawable = ContextCompat.getDrawable(textView.getContext(), i10);
        if (drawable != null) {
            drawable.setBounds(0, 0, drawable.getMinimumWidth(), drawable.getMinimumHeight());
            textView.setCompoundDrawables(drawable, null, null, null);
        }
        if (o1.a.f7875i && z4 && !this.mBinding.switchWebAuto.c.isChecked()) {
            this.mBinding.switchWebAuto.setChecked(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateMaxCount() {
        String str;
        if (com.ledger.jz.core.state.d.s().notAutoBackupManage) {
            str = "关闭";
        } else {
            str = "保留" + AppConfigEntity.b("backup_max_count", 50) + "份";
        }
        this.mBinding.ckbData.setText(str);
        this.mBinding.tvCloseManageTip.setVisibility(com.ledger.jz.core.state.d.s().notAutoBackupManage ? 0 : 8);
    }
    public void initContentView() {
        BackupActivityBinding backupActivityBindingInflate = BackupActivityBinding.inflate(getLayoutInflater());
        this.mBinding = backupActivityBindingInflate;
        setContentView(backupActivityBindingInflate.getRoot());
    }

    /* JADX DEBUG: Method merged with bridge method: initView(Lcom/ledger/base/activity/BaseViewModel;)V */
    public void initView(BackupViewModel backupViewModel) {
        int i10 = 1;
        int i11 = 8;
        int i12 = 7;
        int i13 = 5;
        int i14 = 0;
        this.mBinding.switchLocalAuto.setChecked(com.ledger.jz.core.state.d.b("auto_backup", false));
        this.mBinding.switchLocalAuto.setOnCheckedChangeListener(new com.ledger.jz.detail.selector.h(i13, this));
        this.mBinding.tvLocalPath.setOnClickListener(new a(this, 4));
        updateAccount(false);
        this.mBinding.layoutAccount.setOnClickListener(new a(this, i13));
        this.mBinding.switchWebAuto.setChecked(com.ledger.jz.core.state.d.y());
        this.mBinding.switchWebAuto.setOnCheckedChangeListener(new p(i12));
        this.mBinding.switchWebAuto.setOnClickListener(new a(this, 6));
        if (this.mBinding.switchWebAuto.c.isChecked() && !o1.a.f7875i) {
            this.mBinding.switchWebAuto.setChecked(false);
        }
        this.mBinding.switchQuickSync.setChecked(com.ledger.jz.core.state.d.x());
        this.mBinding.switchQuickSync.setOnCheckedChangeListener(new p(i11));
        this.mBinding.switchQuickSync.setOnClickListener(new a(this, i12));
        if (this.mBinding.switchQuickSync.c.isChecked() && !o1.a.f7875i) {
            this.mBinding.switchQuickSync.setChecked(false);
        }
        this.mBinding.ckbWifi.setChecked(com.ledger.jz.core.state.d.b("auto_backup_web_wifi", false));
        this.mBinding.ckbWifi.setOnCheckedChangeListener(new p(9));
        this.mBinding.tvHour.setText(getString(com.ledger.jz.R.string.setting_backup_time_value, Integer.valueOf(com.ledger.jz.core.state.d.l("backup_hour", 12))));
        this.mBinding.tvHour.setOnClickListener(new a(this, i11));
        this.mBinding.tvDevice.setText(h4.b.A());
        this.mBinding.tvDevice.setOnClickListener(new a(this, i14));
        updateMaxCount();
        this.mBinding.ckbData.setOnClickListener(new a(this, i10));
        this.mRootBinding.btnCancel.setText(com.ledger.jz.R.string.setting_backup_btn_import);
        this.mRootBinding.btnCancel.setVisibility(0);
        this.mRootBinding.btnCancel.setOnClickListener(new a(this, 2));
        this.mRootBinding.btnSave.setText(com.ledger.jz.R.string.setting_backup_btn_export);
        this.mRootBinding.btnSave.setOnClickListener(new a(this, 3));

    }

    /* JADX DEBUG: Method merged with bridge method: initViewModel(Landroid/os/Bundle;)Lcom/ledger/base/activity/BaseViewModel; */
    public BackupViewModel initViewModel(Bundle bundle) {
        return (BackupViewModel) new ViewModelProvider(this).get(BackupViewModel.class);
    }
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        da.e.b().i(this);
    }
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(com.ledger.jz.R.menu.common_action_menu_info_circle, menu);
        return true;
    }
    public void onDestroy() {
        super.onDestroy();
        da.e.b().k(this);
    }

    @k(threadMode = ThreadMode.MAIN)
    public void onEventBackupImportCompletedEvent(com.ledger.jz.core.event.b bVar) {
        updateMaxCount();
    }

    @k(threadMode = ThreadMode.MAIN)
    public void onEventVipChanged(o5.b bVar) {
        this.mBinding.switchWebAuto.setChecked(com.ledger.jz.core.state.d.y());
        this.mBinding.switchQuickSync.setChecked(com.ledger.jz.core.state.d.x());
    }

    @k(threadMode = ThreadMode.MAIN)
    public void onEventWebAccountUpdateEvent(f4.a aVar) {
        updateAccount(true);
    }
    public boolean onOptionsItemSelected(@NonNull MenuItem menuItem) {
        if (menuItem.getItemId() != com.ledger.jz.R.id.action_info) {
            return super.onOptionsItemSelected(menuItem);
        }
        HelpActivity.start(getActivity(), "file:///android_asset/support/backup/index.html");
        return true;
    }
    public boolean useBottomBar() {
        return true;
    }
}
