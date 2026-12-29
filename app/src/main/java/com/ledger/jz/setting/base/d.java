package com.ledger.jz.setting.base;

import android.content.DialogInterface;

/* JADX INFO: loaded from: classes3.dex */
public final class d implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2122a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ i f2123b;
    public final /* synthetic */ BaseManageActivity c;

    public /* synthetic */ d(BaseManageActivity baseManageActivity, i iVar, int i10) {
        this.f2122a = i10;
        this.c = baseManageActivity;
        this.f2123b = iVar;
    }
    public final void onClick(DialogInterface dialogInterface, int i10) {
        switch (this.f2122a) {
            case 0:
                i iVar = this.f2123b;
                BaseManageActivity baseManageActivity = this.c;
                if (i10 == 1) {
                    baseManageActivity.showGroupItemEditActivity(iVar);
                } else if (i10 == 2) {
                    baseManageActivity.showDeleteGroupDialog(iVar);
                } else if (i10 == 0) {
                    baseManageActivity.showGroupItemDetailActivity(iVar);
                }
                break;
            default:
                this.c.showGroupItemDetailActivity(this.f2123b);
                break;
        }
    }
}
