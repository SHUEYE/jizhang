package com.ledger.jz.setting.shop;

import android.view.View;
import com.ledger.jz.setting.auto.s;

/* JADX INFO: loaded from: classes3.dex */
public final class a implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2333a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ShopEditActivity f2334b;

    public /* synthetic */ a(ShopEditActivity shopEditActivity, int i10) {
        this.f2333a = i10;
        this.f2334b = shopEditActivity;
    }
    public final void onClick(View view) {
        switch (this.f2333a) {
            case 0:
                com.ledger.jz.widget.dialog.d.k(this.f2334b.getActivity(), com.ledger.jz.R.array.detail_shop_icon, new s(21, this));
                break;
            default:
                this.f2334b.showGroupSelectDialog();
                break;
        }
    }
}
