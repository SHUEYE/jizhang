package com.ledger.jz.widget;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import androidx.core.content.FileProvider;
import com.ledger.jz.account.w;
import com.ledger.jz.base.XXBaseActivity;
import com.hjq.permissions.OnPermissionCallback;
import com.hjq.permissions.XXPermissions;
import com.hjq.toast.Toaster;
import java.io.File;
import java.util.List;
import kotlin.collections.c0;

/* JADX INFO: loaded from: classes3.dex */
public final class g implements w2.b, OnPermissionCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2488a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f2489b;

    public /* synthetic */ g(int i10, Object obj) {
        this.f2488a = i10;
        this.f2489b = obj;
    }

    public void a(int i10) {
        ((CommonWebViewActivity) this.f2489b).dismissContentLoading();
        if (i10 == -6 || i10 == -8) {
            Toaster.show(com.ledger.jz.R.string.network_not_connect);
        }
    }

    public void b() {
        CommonWebViewActivity commonWebViewActivity = (CommonWebViewActivity) this.f2489b;
        if (commonWebViewActivity.mMenuClose != null) {
            boolean zCanGoBack = commonWebViewActivity.mBinding.webView.canGoBack();
            commonWebViewActivity.mMenuClose.setVisible(zCanGoBack);
            commonWebViewActivity.onCloseBtnUpdate(zCanGoBack);
        }
    }
    public void onDenied(List list, boolean z4) {
        switch (this.f2488a) {
            case 1:
                if (!z4) {
                    Toaster.show(com.ledger.jz.R.string.permission_camera_request_failure);
                } else {
                    Toaster.show(com.ledger.jz.R.string.permission_camera_denied_never);
                    XXPermissions.startPermissionActivity((Activity) this.f2489b, (List<String>) list);
                }
                break;
            case 2:
                if (!z4) {
                    Toaster.show(com.ledger.jz.R.string.permission_sd_request_failure);
                } else {
                    Toaster.show(com.ledger.jz.R.string.permission_sd_denied_never);
                    XXPermissions.startPermissionActivity((Activity) ((com.ledger.jz.setting.export.a) this.f2489b).f2241b, (List<String>) list);
                }
                break;
            default:
                if (!z4) {
                    Toaster.show(com.ledger.jz.R.string.permission_sd_request_failure);
                } else {
                    Toaster.show(com.ledger.jz.R.string.permission_sd_denied_never);
                    XXPermissions.startPermissionActivity(((w) this.f2489b).c, (List<String>) list);
                }
                break;
        }
    }
    public void onGranted(List list, boolean z4) {
        switch (this.f2488a) {
            case 1:
                if (z4) {
                    try {
                        Intent intent = new Intent("android.media.action.IMAGE_CAPTURE");
                        File fileA = h1.a.a();
                        h1.a.f6316e = fileA.getAbsolutePath();
                        int i10 = Build.VERSION.SDK_INT;
                        Activity activity = (Activity) this.f2489b;
                        Uri uriForFile = i10 >= 24 ? FileProvider.getUriForFile(activity, com.ledger.jz.BuildConfig.APPLICATION_ID + ".fileprovider", fileA) : Uri.fromFile(fileA);
                        if (uriForFile != null) {
                            intent.putExtra("output", uriForFile);
                            activity.startActivityForResult(intent, 5001);
                        }
                    } catch (Exception e2) {
                        e2.printStackTrace();
                        return;
                    }
                }
                break;
            case 2:
                if (z4) {
                    com.ledger.jz.setting.export.a aVar = (com.ledger.jz.setting.export.a) this.f2489b;
                    String str = aVar.c;
                    boolean zStartsWith = str.startsWith("http");
                    XXBaseActivity xXBaseActivity = aVar.f2241b;
                    if (!zStartsWith) {
                        com.ledger.jz.core.util.g.a(new n(str, xXBaseActivity));
                    } else {
                        com.ledger.jz.core.util.g.a(new n(xXBaseActivity, str));
                    }
                }
                break;
            default:
                if (z4) {
                    w wVar = (w) this.f2489b;
                    c0.i(wVar.c, wVar.f1235b);
                }
                break;
        }
    }
}
