package com.ledger.jz.account;

import com.ledger.jz.account.vm.AccountChartViewModel;
import com.ledger.jz.account.vm.AccountDetailViewModel;

/* JADX INFO: loaded from: classes3.dex */
public final class d implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1143a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f1144b;

    public /* synthetic */ d(int i10, Object obj) {
        this.f1143a = i10;
        this.f1144b = obj;
    }

    /* JADX DEBUG: Class process forced to load method for inline: com.ledger.jz.account.AccountTypeCreateActivity.h(com.ledger.jz.account.AccountTypeCreateActivity):void */
    /* JADX DEBUG: Multi-variable search result rejected for r1v3, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public final void run() {
        switch (this.f1143a) {
            case 0:
                a aVar = (a) this.f1144b;
                aVar.f1127b.save();
                aVar.c.finish();
                break;
            case 1:
                c4.a aVar2 = (c4.a) this.f1144b;
                ((AccountChartActivity) aVar2.c).updateLineData((AccountChartViewModel) aVar2.f329b);
                break;
            case 2:
                AccountDetailActivity accountDetailActivity = (AccountDetailActivity) this.f1144b;
                AccountDetailCheckActivity.start(accountDetailActivity, ((AccountDetailViewModel) accountDetailActivity.getViewModel()).getAccountEntity().id);
                break;
            case 3:
                ((AccountEditActivity) this.f1144b).doSave();
                break;
            case 4:
                b0 b0Var = (b0) this.f1144b;
                b0Var.f1139b.save();
                b0Var.c.finish();
                break;
            case 5:
                h1.a.w(((AccountIconActivity) ((u) this.f1144b).f1198b).getActivity(), false);
                break;
            case 6:
                ((AccountTypeCreateActivity) ((u) this.f1144b).f1198b).save();
                break;
            default:
                u0 u0Var = (u0) this.f1144b;
                u0Var.f1200b.save();
                u0Var.c.finish();
                break;
        }
    }
}
