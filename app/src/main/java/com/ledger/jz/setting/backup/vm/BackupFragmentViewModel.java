package com.ledger.jz.setting.backup.vm;

import a8.e;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.lifecycle.MutableLiveData;
import com.ledger.base.activity.BaseApplication;
import com.ledger.base.activity.BaseViewModel;
import com.ledger.jz.base.XXBaseActivity;
import com.ledger.jz.setting.recycle.j;
import com.hjq.toast.Toaster;
import com.ledger.jz.core.util.DeviceUtil;
import com.ledger.jz.setting.backup.backend.c;
import com.ledger.jz.setting.backup.backend.f;
import i4.a;
import java.util.List;
import com.ledger.jz.core.util.g;

/* JADX INFO: loaded from: classes3.dex */
public class BackupFragmentViewModel extends BaseViewModel {
    public final MutableLiveData<List<a>> mLiveData = new MutableLiveData<>();
    public c mManager;

    public void activeBySecret(XXBaseActivity<?> xXBaseActivity, a aVar) {
        if (o1.a.f7875i) {
            Toaster.show(com.ledger.jz.R.string.setting_backup_already_active);
        } else if (!DeviceUtil.isOnline(xXBaseActivity)) {
            Toaster.show(com.ledger.jz.R.string.network_not_connect);
        } else {
            xXBaseActivity.showLoadingDialog(com.ledger.jz.R.string.setting_backup_getting);
            new f(this, aVar, xXBaseActivity).f(new Void[0]);
        }
    }

    public void delete(a aVar) {
        g.f8650a.execute(new e(24, this, aVar));
    }

    public MutableLiveData<List<a>> getLiveData() {
        return this.mLiveData;
    }

    public c getManager() {
        return this.mManager;
    }

    public boolean isLocal() {
        return this.mManager instanceof com.ledger.jz.setting.backup.backend.g;
    }
    public void loadData() {
        g.f8650a.execute(new j(19, this));
    }

    public void resetManage() {
        this.mManager = c.k(BaseApplication.f1092a.getSharedPreferences("jz_webdav", 0).getString("type", "webdav"));
    }
    public void setArguments(@NonNull Bundle bundle) {
        this.mManager = c.k(bundle.getString("init"));
    }
}
