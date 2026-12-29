package com.cxincx.jz.account;

import android.view.View;

/* JADX INFO: loaded from: classes3.dex */
public final class e implements com.cxincx.base.adapter.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AccountBankSelectActivity f1147a;

    public e(AccountBankSelectActivity accountBankSelectActivity) {
        this.f1147a = accountBankSelectActivity;
    }
    public final void k(View view, int i10, Object obj, int i11) {
        String string;
        CharSequence query;
        f fVar = (f) obj;
        AccountBankSelectActivity accountBankSelectActivity = this.f1147a;
        if (i10 == accountBankSelectActivity.mAdapter.getItemCount() - 1) {
            string = "";
            if (!accountBankSelectActivity.mSearchView.isIconified() && (query = accountBankSelectActivity.mSearchView.getQuery()) != null) {
                string = query.toString();
            }
        } else {
            string = fVar.f1150a;
        }
        AccountEditActivity.start(accountBankSelectActivity.getActivity(), accountBankSelectActivity.mType, fVar.f1151b, string, accountBankSelectActivity.getResources().getStringArray(com.cxincx.jz.R.array.account_type_name)[accountBankSelectActivity.mType]);
    }
}
