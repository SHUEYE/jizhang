package com.ledger.jz.detail.widget;

import android.content.DialogInterface;
import com.ledger.jz.base.XXBaseActivity;
import com.ledger.jz.entity.DetailEntity;
import com.ledger.jz.setting.base.BaseManageActivity;

/* JADX INFO: loaded from: classes3.dex */
public final class r implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1669a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f1670b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Cloneable d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f1671e;

    public r(XXBaseActivity xXBaseActivity, String[] strArr, DetailEntity detailEntity, s sVar) {
        this.f1669a = 0;
        this.f1670b = xXBaseActivity;
        this.c = strArr;
        this.d = detailEntity;
        this.f1671e = sVar;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r5v0, resolved type: boolean[] */
    /* JADX WARN: Multi-variable type inference failed */
    public r(BaseManageActivity baseManageActivity, com.ledger.jz.setting.base.h hVar, com.ledger.jz.setting.base.h hVar2, boolean[] zArr) {
        this.f1669a = 1;
        this.f1671e = baseManageActivity;
        this.f1670b = hVar;
        this.c = hVar2;
        this.d = zArr;
    }
    public final void onClick(DialogInterface dialogInterface, int i10) {
        switch (this.f1669a) {
            case 0:
                com.ledger.jz.account.vm.b.m((XXBaseActivity) this.f1670b, ((String[]) this.c)[i10], (DetailEntity) this.d, (s) this.f1671e);
                break;
            default:
                ((BaseManageActivity) this.f1671e).showLoadingDialog(com.ledger.jz.R.string.doing);
                new com.ledger.jz.setting.base.c(this).f(new Void[0]);
                break;
        }
    }
}
