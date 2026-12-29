package com.ledger.jz.account;

import android.content.Intent;
import android.view.View;

/* JADX INFO: loaded from: classes3.dex */
public final class p0 implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1181a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AccountSortHomeActivity f1182b;

    public /* synthetic */ p0(AccountSortHomeActivity accountSortHomeActivity, int i10) {
        this.f1181a = i10;
        this.f1182b = accountSortHomeActivity;
    }
    public final void onClick(View view) {
        switch (this.f1181a) {
            case 0:
                AccountSortHomeActivity accountSortHomeActivity = this.f1182b;
                accountSortHomeActivity.startActivity(new Intent(accountSortHomeActivity.getActivity(), (Class<?>) AccountSortActivity.class));
                break;
            case 1:
                AccountSortHomeActivity accountSortHomeActivity2 = this.f1182b;
                accountSortHomeActivity2.startActivity(new Intent(accountSortHomeActivity2.getActivity(), (Class<?>) AccountGroupSortActivity.class));
                break;
            default:
                com.ledger.jz.widget.dialog.d.k(this.f1182b.getActivity(), com.ledger.jz.R.array.sort_type, new t(5, this));
                break;
        }
    }
}
