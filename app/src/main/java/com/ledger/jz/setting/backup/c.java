package com.ledger.jz.setting.backup;

/* JADX INFO: loaded from: classes3.dex */
public final class c implements com.google.android.material.tabs.TabLayout.OnTabSelectedListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ BackupDialog f2106a;

    public c(BackupDialog backupDialog) {
        this.f2106a = backupDialog;
    }
    @Override
    public final void onTabSelected(com.google.android.material.tabs.TabLayout.Tab gVar) {
        int i10 = gVar.getPosition();
        BackupDialog backupDialog = this.f2106a;
        if (i10 == 0) {
            backupDialog.changeFragment(backupDialog.mLocalFragment, "local");
        } else {
            backupDialog.changeFragment(backupDialog.mWebFragment, "web");
        }
    }
    @Override
    public final void onTabUnselected(com.google.android.material.tabs.TabLayout.Tab gVar) {
    }
    @Override
    public final void onTabReselected(com.google.android.material.tabs.TabLayout.Tab gVar) {
    }
}
