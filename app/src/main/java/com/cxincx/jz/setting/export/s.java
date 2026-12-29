package com.cxincx.jz.setting.export;

import android.app.Dialog;
import com.cxincx.jz.entity.ImportBillEntity;

/* JADX INFO: loaded from: classes3.dex */
public final class s implements com.cxincx.jz.widget.dialog.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ImportBillEntity f2269a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f2270b;
    public final /* synthetic */ ImportManageActivity c;

    public s(ImportManageActivity importManageActivity, ImportBillEntity importBillEntity, int i10) {
        this.c = importManageActivity;
        this.f2269a = importBillEntity;
        this.f2270b = i10;
    }
    public final void f(Dialog dialog, String str) {
        ImportBillEntity importBillEntity = this.f2269a;
        importBillEntity.remark = str;
        com.cxincx.jz.core.db.h.n(ImportBillEntity.class).j(importBillEntity);
        this.c.mAdapter.notifyItemChanged(this.f2270b);
        dialog.dismiss();
    }
}
