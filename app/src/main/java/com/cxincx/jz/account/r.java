package com.cxincx.jz.account;

import android.content.Intent;
import android.view.View;
import com.cxincx.jz.account.vm.AccountDetailViewModel;
import com.cxincx.jz.setting.BxSettingActivity;

/* JADX INFO: loaded from: classes3.dex */
public final class r implements View.OnLongClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1185a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f1186b;

    public /* synthetic */ r(int i10, Object obj) {
        this.f1185a = i10;
        this.f1186b = obj;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public final boolean onLongClick(View view) {
        switch (this.f1185a) {
            case 0:
                AccountDetailActivity accountDetailActivity = (AccountDetailActivity) this.f1186b;
                double sumBalance = ((AccountDetailViewModel) accountDetailActivity.getViewModel()).getSumBalance();
                if (((AccountDetailViewModel) accountDetailActivity.getViewModel()).getAccountEntity().type == 2 && sumBalance != 0.0d) {
                    sumBalance *= -1.0d;
                }
                kotlin.reflect.w.J(accountDetailActivity.mHeaderBinding.layoutAmount, com.cxincx.jz.utils.b.a(sumBalance), new b(2, this));
                break;
            default:
                AccountFragment accountFragment = (AccountFragment) this.f1186b;
                accountFragment.startActivity(new Intent(accountFragment.getActivity(), (Class<?>) BxSettingActivity.class));
                break;
        }
        return true;
    }
}
