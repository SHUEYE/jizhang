package com.ledger.jz.setting.auto;

import android.widget.CompoundButton;
import com.ledger.jz.entity.AppConfigEntity;

/* JADX INFO: loaded from: classes3.dex */
public final class p implements CompoundButton.OnCheckedChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2053a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [com.ledger.jz.setting.auto.AutoSettingActivity.initView(com.ledger.base.activity.BaseViewModel):void, com.ledger.jz.setting.backup.BackupActivity.initView(com.ledger.jz.setting.backup.vm.BackupViewModel):void] */
    public /* synthetic */ p(int i10) {
        this.f2053a = i10;
    }
    public final void onCheckedChanged(CompoundButton compoundButton, boolean z4) {
        switch (this.f2053a) {
            case 0:
                com.ledger.jz.core.state.d.f9459o = z4;
                AppConfigEntity.d(Boolean.valueOf(z4), "auto_repeat");
                break;
            case 1:
                com.ledger.jz.core.state.d.A(Boolean.valueOf(z4), "open_sms_clip");
                break;
            case 2:
                AppConfigEntity.d(Boolean.valueOf(z4), "auto_show_common_type");
                break;
            case 3:
                AppConfigEntity.d(Boolean.valueOf(z4), "auto_show_balance_tip");
                break;
            case 4:
                AppConfigEntity.d(Boolean.valueOf(z4), "auto_setting");
                break;
            case 5:
                com.ledger.jz.core.state.d.f9460p = z4;
                AppConfigEntity.d(Boolean.valueOf(z4), "remove_recent");
                break;
            case 6:
                com.ledger.jz.core.state.d.N = z4;
                AppConfigEntity.d(Boolean.valueOf(z4), "auto_channel_tag");
                break;
            case 7:
                com.ledger.jz.core.state.d.A(Boolean.valueOf(z4), "auto_backup_web");
                break;
            case 8:
                com.ledger.jz.core.state.d.f9445c0 = z4;
                com.ledger.jz.core.state.d.A(Boolean.valueOf(z4), "quick_sync");
                break;
            case 101:
                AppConfigEntity.d(Boolean.valueOf(z4), "auto_card_dim");
                break;
            default:
                com.ledger.jz.core.state.d.A(Boolean.valueOf(z4), "auto_backup_web_wifi");
                break;
        }
    }
}
