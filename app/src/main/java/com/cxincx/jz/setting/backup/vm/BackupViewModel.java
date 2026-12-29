package com.cxincx.jz.setting.backup.vm;

import com.cxincx.base.activity.BaseViewModel;
import i4.d;

/* JADX INFO: loaded from: classes3.dex */
public class BackupViewModel extends BaseViewModel {
    public final d mSyncConfig = new d();

    public d getSyncConfig() {
        return this.mSyncConfig;
    }

    public String getWebUserName() {
        if (isLoginWeb()) {
            return "ali".equals(this.mSyncConfig.f()) ? this.mSyncConfig.f6494a.getString("name", "") : this.mSyncConfig.g();
        }
        return "";
    }

    public boolean isLoginWeb() {
        return this.mSyncConfig.a();
    }
    public void loadData() {
    }

    public void logoutWeb() {
        this.mSyncConfig.b();
    }
}
