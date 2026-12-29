package com.cxincx.jz.setting.backup;

import android.content.Intent;
import android.view.View;
import com.cxincx.jz.setting.HelpActivity;

/* JADX INFO: loaded from: classes3.dex */
public final class d implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2107a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ BackupFragment f2108b;

    public /* synthetic */ d(BackupFragment backupFragment, int i10) {
        this.f2107a = i10;
        this.f2108b = backupFragment;
    }
    public final void onClick(View view) {
        switch (this.f2107a) {
            case 0:
                HelpActivity.start(this.f2108b.getActivity(), "file:///android_asset/support/backup/1.html");
                break;
            case 1:
                this.f2108b.onClickPermission();
                break;
            default:
                BackupFragment backupFragment = this.f2108b;
                backupFragment.startActivity(new Intent(backupFragment.getContext(), (Class<?>) BackupLoginActivity.class));
                break;
        }
    }
}
