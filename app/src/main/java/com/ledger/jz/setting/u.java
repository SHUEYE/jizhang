package com.ledger.jz.setting;

import android.content.Intent;
import android.widget.RadioGroup;
import com.ledger.jz.entity.AppConfigEntity;
import com.ledger.jz.setting.backup.BackupLoginActivity;
import com.ledger.jz.setting.export.ImportFragment;

/* JADX INFO: loaded from: classes3.dex */
public final class u implements RadioGroup.OnCheckedChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2389a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f2390b;

    public /* synthetic */ u(int i10, Object obj) {
        this.f2389a = i10;
        this.f2390b = obj;
    }
    public final void onCheckedChanged(RadioGroup radioGroup, int i10) {
        switch (this.f2389a) {
            case 0:
                if (i10 == com.ledger.jz.R.id.rb_action1) {
                    AppConfigEntity.d(0, "auto_notify_action");
                } else if (i10 == com.ledger.jz.R.id.rb_action2) {
                    AppConfigEntity.d(1, "auto_notify_action");
                } else {
                    AppConfigEntity.d(2, "auto_notify_action");
                }
                ((AutoNotifySettingActivity) this.f2390b).sendBroadcast(new Intent((com.ledger.jz.BuildConfig.APPLICATION_ID + ".auto.action.UPDATE")));
                break;
            case 1:
                int i11 = com.ledger.jz.R.id.aliyunpan;
                BackupLoginActivity backupLoginActivity = (BackupLoginActivity) this.f2390b;
                if (i10 == i11) {
                    backupLoginActivity.mBinding.btnConfirm.setText(com.ledger.jz.R.string.backup_login_btn_ali);
                } else if (i10 == com.ledger.jz.R.id.jgy) {
                    backupLoginActivity.mBinding.btnConfirm.setText(com.ledger.jz.R.string.backup_login_btn_jgy);
                } else if (i10 == com.ledger.jz.R.id.webdav) {
                    backupLoginActivity.mBinding.btnConfirm.setText(com.ledger.jz.R.string.backup_login_btn_webdav);
                }
                break;
            default:
                int i12 = com.ledger.jz.R.id.tv_custom;
                ImportFragment importFragment = (ImportFragment) this.f2390b;
                if (i10 != i12) {
                    importFragment.mBinding.tvGetExcel.setVisibility(8);
                    if (i10 == com.ledger.jz.R.id.tv_alipay) {
                        importFragment.mBinding.tvTip.setText(com.ledger.jz.R.string.import_bill_tip_alipay);
                        importFragment.mBinding.btnImport.setText(com.ledger.jz.R.string.import_button_alipay);
                        importFragment.mBinding.ckbOnlySpeedingIncome.setVisibility(0);
                    } else if (i10 == com.ledger.jz.R.id.tv_wx) {
                        importFragment.mBinding.tvTip.setText(com.ledger.jz.R.string.import_bill_tip_wx);
                        importFragment.mBinding.btnImport.setText(com.ledger.jz.R.string.import_button_wx);
                        importFragment.mBinding.ckbOnlySpeedingIncome.setVisibility(0);
                    } else if (i10 != com.ledger.jz.R.id.tv_jz) {
                        importFragment.mBinding.tvTip.setText(com.ledger.jz.R.string.import_bill_tip_other);
                        importFragment.mBinding.btnImport.setText(com.ledger.jz.R.string.import_button_other);
                        importFragment.mBinding.ckbOnlySpeedingIncome.setVisibility(8);
                    } else {
                        importFragment.mBinding.tvTip.setText(com.ledger.jz.R.string.import_bill_tip_jz);
                        importFragment.mBinding.btnImport.setText(com.ledger.jz.R.string.import_button_jz);
                        importFragment.mBinding.ckbOnlySpeedingIncome.setVisibility(8);
                    }
                } else {
                    importFragment.mBinding.ckbOnlySpeedingIncome.setVisibility(8);
                    importFragment.mBinding.tvGetExcel.setVisibility(0);
                    importFragment.mBinding.tvTip.setText(com.ledger.jz.R.string.import_bill_tip_custom);
                    importFragment.mBinding.btnImport.setText(com.ledger.jz.R.string.import_button_custom);
                }
                break;
        }
    }
}
