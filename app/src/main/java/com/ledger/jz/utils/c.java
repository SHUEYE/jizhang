package com.ledger.jz.utils;

import android.content.DialogInterface;
import com.ledger.jz.base.XXBaseActivity;
import com.ledger.jz.main.MainActivity;
import com.ledger.jz.setting.backup.BackupActivity;
import kotlin.collections.c0;

/* JADX INFO: loaded from: classes3.dex */
public final class c implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2410a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ XXBaseActivity f2411b;

    public /* synthetic */ c(XXBaseActivity xXBaseActivity, int i10) {
        this.f2410a = i10;
        this.f2411b = xXBaseActivity;
    }
    public final void onClick(DialogInterface dialogInterface, int i10) {
        switch (this.f2410a) {
            case 0:
                c0.j(this.f2411b, "https://www.coolapk.com/");
                break;
            default:
                XXBaseActivity xXBaseActivity = this.f2411b;
                if (xXBaseActivity instanceof MainActivity) {
                    ((MainActivity) xXBaseActivity).mQuickSyncDialog = null;
                } else if (xXBaseActivity instanceof BackupActivity) {
                    ((BackupActivity) xXBaseActivity).mBinding.switchQuickSync.setChecked(false);
                }
                break;
        }
    }
}
