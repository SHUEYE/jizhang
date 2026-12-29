package com.ledger.jz.setting.export;

import android.view.View;

/* JADX INFO: loaded from: classes3.dex */
public final class k implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2254a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ImportDetailActivity f2255b;

    public /* synthetic */ k(ImportDetailActivity importDetailActivity, int i10) {
        this.f2254a = i10;
        this.f2255b = importDetailActivity;
    }
    public final void onClick(View view) {
        switch (this.f2254a) {
            case 0:
                this.f2255b.performBackPressed();
                break;
            default:
                this.f2255b.showLoadingDialog(com.ledger.jz.R.string.setting_importing);
                new com.ledger.jz.book.d(6, this).f(new Void[0]);
                break;
        }
    }
}
