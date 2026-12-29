package com.ledger.jz.account;

import android.widget.CompoundButton;
import com.ledger.jz.entity.AppConfigEntity;

/* JADX INFO: loaded from: classes3.dex */
public final class o0 implements CompoundButton.OnCheckedChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1177a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AccountSortHomeActivity f1178b;

    public /* synthetic */ o0(AccountSortHomeActivity accountSortHomeActivity, int i10) {
        this.f1177a = i10;
        this.f1178b = accountSortHomeActivity;
    }
    public final void onCheckedChanged(CompoundButton compoundButton, boolean z4) {
        switch (this.f1177a) {
            case 0:
                if (!z4) {
                    AppConfigEntity.d(Boolean.FALSE, "credit_sort_auto");
                    da.e.b().e(new z2.e());
                } else {
                    o1.a.w(this.f1178b, 42, new n0(this, 0), new n0(this, 1), true);
                }
                break;
            default:
                if (!z4) {
                    AppConfigEntity.d(Boolean.FALSE, "credit_sort_auto_amount");
                    da.e.b().e(new z2.e());
                } else {
                    this.f1178b.mBinding.ckbCredit.setChecked(false);
                    AppConfigEntity.d(Boolean.TRUE, "credit_sort_auto_amount");
                    da.e.b().e(new z2.e());
                }
                break;
        }
    }
}
