package com.ledger.jz.detail;

import android.view.View;
import com.hjq.toast.Toaster;

/* JADX INFO: loaded from: classes3.dex */
public final class u0 implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1530a;

    public u0(int i10) {
        this.f1530a = i10;
    }

    public final void a(View view) {
    }

    public final void b(View view) {
    }

    public final void c(View view) {
    }
    public final void onClick(View view) {
        switch (this.f1530a) {
            case 0:
                Toaster.show(com.ledger.jz.R.string.detail_refund_amount_tip);
                break;
            case 1:
                Toaster.show(com.ledger.jz.R.string.detail_refund_amount_tip);
                break;
            case 2:
                Toaster.show(com.ledger.jz.R.string.home_backup_exporting);
                break;
            case 3:
                Toaster.show(com.ledger.jz.R.string.detail_refund_amount_tip);
                break;
        }
    }
}
