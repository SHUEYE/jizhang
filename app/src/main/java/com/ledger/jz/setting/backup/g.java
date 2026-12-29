package com.ledger.jz.setting.backup;

import android.view.View;
import com.ledger.jz.setting.HelpActivity;
import java.security.NoSuchAlgorithmException;

/* JADX INFO: loaded from: classes3.dex */
public final class g implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2112a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ BackupLoginActivity f2113b;

    public /* synthetic */ g(BackupLoginActivity backupLoginActivity, int i10) {
        this.f2112a = i10;
        this.f2113b = backupLoginActivity;
    }
    public final void onClick(View view) {
        switch (this.f2112a) {
            case 0:
                HelpActivity.start(this.f2113b.getActivity(), "file:///android_asset/support/backup/8.html");
                break;
            default:
                BackupLoginActivity backupLoginActivity = this.f2113b;
                int checkedRadioButtonId = backupLoginActivity.mBinding.rgType.getCheckedRadioButtonId();
                if (checkedRadioButtonId != com.ledger.jz.R.id.aliyunpan) {
                    WebDavSettingActivity.start(backupLoginActivity.getActivity(), checkedRadioButtonId == com.ledger.jz.R.id.jgy);
                } else {
                    try {
                        backupLoginActivity.loginAliyunpan();
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
                break;
        }
    }
}
