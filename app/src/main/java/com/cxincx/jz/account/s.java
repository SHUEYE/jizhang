package com.cxincx.jz.account;

/* JADX INFO: loaded from: classes3.dex */
public final class s implements l5.e, l5.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ o f1189a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [com.cxincx.jz.account.o.onClick(android.view.View):void] */
    public /* synthetic */ s(o oVar) {
        this.f1189a = oVar;
    }
    public void a(boolean z4, boolean z7) {
        AccountDetailActivity accountDetailActivity = this.f1189a.f1176b;
        accountDetailActivity.mHeaderBinding.layoutAmount.setVisibility(0);
        accountDetailActivity.mHeaderBinding.tvAmount.setVisibility(8);
        accountDetailActivity.saveBalance(accountDetailActivity.mHeaderBinding.tvAmount.getText().toString(), z7);
    }
    public void c(String str) {
        this.f1189a.f1176b.mHeaderBinding.tvAmount.setText(str);
    }
}
