package com.ledger.jz.setting.base;

import android.content.DialogInterface;

/* JADX INFO: loaded from: classes3.dex */
public final class e implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2124a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ h f2125b;
    public final /* synthetic */ BaseManageActivity c;

    public /* synthetic */ e(BaseManageActivity baseManageActivity, h hVar, int i10) {
        this.f2124a = i10;
        this.c = baseManageActivity;
        this.f2125b = hVar;
    }
    public final void onClick(DialogInterface dialogInterface, int i10) {
        switch (this.f2124a) {
            case 0:
                h hVar = this.f2125b;
                BaseManageActivity baseManageActivity = this.c;
                if (i10 == 3) {
                    baseManageActivity.showChildItemEditActivity(hVar);
                } else if (i10 == 4) {
                    baseManageActivity.showDeleteChildDialog(hVar);
                } else if (i10 == 2) {
                    baseManageActivity.setMoveMode(1, hVar);
                } else if (i10 == 1) {
                    baseManageActivity.showChildItemDetailActivity(hVar);
                } else if (i10 == 0) {
                    baseManageActivity.toggleBatch(hVar);
                }
                break;
            default:
                this.c.setMoveMode(2, this.f2125b);
                break;
        }
    }
}
