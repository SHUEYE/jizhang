package com.ledger.jz.setting.shop;

import com.ledger.jz.setting.shop.vm.ShopGroupEditViewModel;

/* JADX INFO: loaded from: classes3.dex */
public final class c implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2337a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f2338b;
    public final /* synthetic */ ShopGroupEditActivity c;

    public /* synthetic */ c(ShopGroupEditActivity shopGroupEditActivity, String str, int i10) {
        this.f2337a = i10;
        this.c = shopGroupEditActivity;
        this.f2338b = str;
    }

    /* JADX DEBUG: Class process forced to load method for inline: com.ledger.jz.setting.shop.ShopGroupEditActivity.h(com.ledger.jz.setting.shop.ShopGroupEditActivity, java.lang.String):void */
    /* JADX DEBUG: Multi-variable search result rejected for r0v3, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public final void run() {
        switch (this.f2337a) {
            case 0:
                this.c.save(this.f2338b);
                break;
            default:
                ((ShopGroupEditViewModel) this.c.getViewModel()).save(this.f2338b);
                break;
        }
    }
}
