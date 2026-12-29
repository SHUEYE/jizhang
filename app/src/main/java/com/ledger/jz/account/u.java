package com.ledger.jz.account;

import android.view.View;
import com.ledger.jz.account.vm.AccountDetailCheckViewModel;
import com.ledger.jz.account.vm.AccountFragmentViewModel;
import com.ledger.jz.detail.DetailCreateStarter;

/* JADX INFO: loaded from: classes3.dex */
public final class u implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1197a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f1198b;

    public /* synthetic */ u(int i10, Object obj) {
        this.f1197a = i10;
        this.f1198b = obj;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r5v4, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public final void onClick(View view) {
        switch (this.f1197a) {
            case 0:
                AccountDetailCheckActivity accountDetailCheckActivity = (AccountDetailCheckActivity) this.f1198b;
                DetailCreateStarter.startToCreateNew(accountDetailCheckActivity.getActivity(), ((AccountDetailCheckViewModel) accountDetailCheckActivity.getViewModel()).getAccountEntity());
                break;
            case 1:
                AccountFragmentViewModel accountFragmentViewModel = (AccountFragmentViewModel) this.f1198b;
                accountFragmentViewModel.setHideAmount(!accountFragmentViewModel.isHideAmount());
                break;
            case 2:
                o1.a.w((AccountIconActivity) this.f1198b, 15, new d(5, this), null, true);
                break;
            default:
                o1.a.w((AccountTypeCreateActivity) this.f1198b, 28, new d(6, this), null, true);
                break;
        }
    }
}
