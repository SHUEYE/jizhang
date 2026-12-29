package com.ledger.jz.setting.shop;

import com.ledger.jz.setting.shop.vm.ShopEditViewModel;

/* JADX INFO: loaded from: classes3.dex */
public final class b implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2335a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f2336b;
    public final /* synthetic */ ShopEditActivity c;

    public /* synthetic */ b(ShopEditActivity shopEditActivity, String str, int i10) {
        this.f2335a = i10;
        this.c = shopEditActivity;
        this.f2336b = str;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v3, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r1v1, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public final void run() {
        switch (this.f2335a) {
            case 0:
                this.c.save(this.f2336b);
                break;
            default:
                ShopEditActivity shopEditActivity = this.c;
                ((ShopEditViewModel) shopEditActivity.getViewModel()).save(this.f2336b, ((ShopEditViewModel) shopEditActivity.getViewModel()).getEntity().icon);
                break;
        }
    }
}
