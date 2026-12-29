package com.ledger.jz.setting.export;

import android.content.DialogInterface;
import com.ledger.jz.base.XXBaseActivity;
import com.ledger.jz.setting.export.vm.ExportViewModel;
import com.hjq.permissions.Permission;
import com.hjq.permissions.XXPermissions;

/* JADX INFO: loaded from: classes3.dex */
public final class a implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2240a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ XXBaseActivity f2241b;
    public final /* synthetic */ String c;

    public /* synthetic */ a(XXBaseActivity xXBaseActivity, String str, int i10) {
        this.f2240a = i10;
        this.f2241b = xXBaseActivity;
        this.c = str;
    }
    public final void onClick(DialogInterface dialogInterface, int i10) {
        switch (this.f2240a) {
            case 0:
                ExportViewModel.shareFile(this.f2241b, this.c, "application/vnd.ms-excel");
                break;
            default:
                XXPermissions.with(this.f2241b).permission(Permission.MANAGE_EXTERNAL_STORAGE).request(new com.ledger.jz.widget.g(2, this));
                break;
        }
    }
}
