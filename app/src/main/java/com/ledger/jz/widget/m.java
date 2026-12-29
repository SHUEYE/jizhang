package com.ledger.jz.widget;

import com.ledger.jz.base.XXBaseActivity;
import com.ledger.jz.detail.DetailCreateActivity;

/* JADX INFO: loaded from: classes3.dex */
public final class m implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2509a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ XXBaseActivity f2510b;

    public /* synthetic */ m(XXBaseActivity xXBaseActivity, int i10) {
        this.f2509a = i10;
        this.f2510b = xXBaseActivity;
    }
    public final void run() {
        switch (this.f2509a) {
            case 0:
                h1.a.z((DetailCreateActivity) this.f2510b);
                break;
            case 1:
                h1.a.w((DetailCreateActivity) this.f2510b, true);
                break;
            default:
                int i10 = com.ledger.jz.R.array.detail_photo_select_items;
                XXBaseActivity xXBaseActivity = this.f2510b;
                com.ledger.jz.widget.dialog.d.k(xXBaseActivity, i10, new l(xXBaseActivity, 0));
                break;
        }
    }
}
