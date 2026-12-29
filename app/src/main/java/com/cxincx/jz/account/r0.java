package com.cxincx.jz.account;

import android.content.Context;
import android.content.DialogInterface;
import com.cxincx.jz.base.XXBaseActivity;
import com.cxincx.jz.detail.v1;
import com.cxincx.jz.entity.AccountGroupEntity;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class r0 implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1187a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f1188b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public r0(Context context, int i10, List list) {
        this.f1187a = 1;
        this.c = context;
        this.f1188b = i10;
        this.d = list;
    }

    public r0(AccountTypeSelectActivity accountTypeSelectActivity, AccountGroupEntity accountGroupEntity, int i10) {
        this.f1187a = 0;
        this.d = accountTypeSelectActivity;
        this.c = accountGroupEntity;
        this.f1188b = i10;
    }
    public final void onClick(DialogInterface dialogInterface, int i10) {
        switch (this.f1187a) {
            case 0:
                AccountGroupEntity accountGroupEntity = (AccountGroupEntity) this.c;
                AccountTypeSelectActivity accountTypeSelectActivity = (AccountTypeSelectActivity) this.d;
                if (i10 != 0) {
                    accountTypeSelectActivity.showDeleteDialog(accountGroupEntity, this.f1188b);
                } else {
                    AccountTypeCreateActivity.start(accountTypeSelectActivity.getActivity(), accountGroupEntity.id);
                }
                break;
            default:
                o1.a.w((XXBaseActivity) ((Context) this.c), 54, new v1(11, this), null, true);
                break;
        }
    }
}
