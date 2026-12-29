package com.cxincx.jz.detail;

/* JADX INFO: loaded from: classes3.dex */
public final class f2 implements l5.e, l5.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ PreIncomeConfirmActivity f1361a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [com.cxincx.jz.detail.PreIncomeConfirmActivity.initView(com.cxincx.jz.detail.vm.PreIncomeConfirmViewModel):void] */
    public /* synthetic */ f2(PreIncomeConfirmActivity preIncomeConfirmActivity) {
        this.f1361a = preIncomeConfirmActivity;
    }

    /* JADX DEBUG: Class process forced to load method for inline: com.cxincx.jz.detail.PreIncomeConfirmActivity.i(com.cxincx.jz.detail.PreIncomeConfirmActivity):void */
    public void a(boolean z4, boolean z7) {
        this.f1361a.save();
    }
    public void c(String str) {
        this.f1361a.mBinding.tvAmount.setText(str);
    }
}
