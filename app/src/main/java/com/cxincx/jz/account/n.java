package com.cxincx.jz.account;

import android.view.View;
import com.cxincx.jz.account.vm.AccountDetailViewModel;
import com.cxincx.jz.setting.cycle.CycleActivity;

/* JADX INFO: loaded from: classes3.dex */
public final class n implements View.OnClickListener {
    public AccountDetailActivity _outer() { return this.f1172b._outer(); }

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1171a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AccountDetailActivity.AnonymousClass10 f1172b;

    public /* synthetic */ n(AccountDetailActivity.AnonymousClass10 anonymousClass10, int i10) {
        this.f1171a = i10;
        this.f1172b = anonymousClass10;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r4v14, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r4v4, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r4v9, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public final void onClick(View view) {
        switch (this.f1171a) {
            case 0:
                AccountDetailActivity.AnonymousClass10 anonymousClass10 = this.f1172b;
                AccountExpireNotifyActivity.start(this.f1172b._outer().getActivity(), ((AccountDetailViewModel) this.f1172b._outer().getViewModel()).getAccountEntity().id);
                break;
            case 1:
                AccountDetailActivity.AnonymousClass10 anonymousClass11 = this.f1172b;
                CycleActivity.start(this.f1172b._outer().getActivity(), ((AccountDetailViewModel) this.f1172b._outer().getViewModel()).getAccountEntity().id);
                break;
            default:
                AccountDetailActivity.AnonymousClass10 anonymousClass12 = this.f1172b;
                CreditManageFeeActivity.start(this.f1172b._outer().getActivity(), ((AccountDetailViewModel) this.f1172b._outer().getViewModel()).getAccountEntity().id);
                break;
        }
    }
}
