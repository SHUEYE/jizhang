package com.ledger.jz.setting;

import android.app.Activity;
import com.hjq.permissions.OnPermissionCallback;
import com.hjq.permissions.XXPermissions;
import com.hjq.toast.Toaster;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class b implements OnPermissionCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AboutActivity f2098a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [com.ledger.jz.setting.AboutActivity.initView(com.ledger.base.activity.BaseViewModel):void, com.ledger.jz.setting.AboutActivity.openLog():void] */
    public /* synthetic */ b(AboutActivity aboutActivity) {
        this.f2098a = aboutActivity;
    }
    public void onDenied(List list, boolean z4) {
        if (!z4) {
            Toaster.show(com.ledger.jz.R.string.permission_sd_request_failure);
            return;
        }
        Toaster.show(com.ledger.jz.R.string.permission_sd_denied_never);
        AboutActivity aboutActivity = this.f2098a;
        if (aboutActivity.getActivity() != null) {
            XXPermissions.startPermissionActivity((Activity) aboutActivity.getActivity(), (List<String>) list);
        }
    }

    /* JADX DEBUG: Class process forced to load method for inline: com.ledger.jz.setting.AboutActivity.j(com.ledger.jz.setting.AboutActivity):void */
    public void onGranted(List list, boolean z4) {
        this.f2098a.openLogSuccess();
    }
}
