package com.cxincx.jz.widget;

import android.app.Activity;
import android.content.DialogInterface;
import android.view.KeyEvent;
import com.hjq.permissions.Permission;
import com.hjq.permissions.XXPermissions;

/* JADX INFO: loaded from: classes3.dex */
public final class l implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2507a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ KeyEvent.Callback f2508b;

    public /* synthetic */ l(KeyEvent.Callback callback, int i10) {
        this.f2507a = i10;
        this.f2508b = callback;
    }
    public final void onClick(DialogInterface dialogInterface, int i10) {
        switch (this.f2507a) {
            case 0:
                Activity activity = (Activity) this.f2508b;
                if (i10 != 0) {
                    h1.a.w(activity, true);
                } else {
                    h1.a.z(activity);
                }
                break;
            case 1:
                h1.a.f6316e = null;
                Activity activity2 = (Activity) this.f2508b;
                XXPermissions.with(activity2).permission(Permission.CAMERA).request(new g(1, activity2));
                break;
            default:
                ((CommonTextTipView) this.f2508b).hide();
                break;
        }
    }
}
