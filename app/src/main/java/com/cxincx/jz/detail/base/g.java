package com.cxincx.jz.detail.base;

import android.content.DialogInterface;
import com.hjq.permissions.Permission;
import com.hjq.permissions.XXPermissions;

/* JADX INFO: loaded from: classes3.dex */
public final class g implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ l f1325a;

    public g(l lVar) {
        this.f1325a = lVar;
    }
    public final void onClick(DialogInterface dialogInterface, int i10) {
        l lVar = this.f1325a;
        XXPermissions.with(lVar.f1330a).permission(Permission.MANAGE_EXTERNAL_STORAGE).request(new h(lVar));
    }
}
