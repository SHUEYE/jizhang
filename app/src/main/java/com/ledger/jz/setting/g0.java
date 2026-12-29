package com.ledger.jz.setting;

import android.widget.CompoundButton;

/* JADX INFO: loaded from: classes3.dex */
public final class g0 implements CompoundButton.OnCheckedChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2278a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ DetailStyleSettingActivity f2279b;

    public /* synthetic */ g0(DetailStyleSettingActivity detailStyleSettingActivity, int i10) {
        this.f2278a = i10;
        this.f2279b = detailStyleSettingActivity;
    }

    /* JADX DEBUG: Class process forced to load method for inline: com.ledger.jz.setting.DetailStyleSettingActivity.h(com.ledger.jz.setting.DetailStyleSettingActivity):void */
    public final void onCheckedChanged(CompoundButton compoundButton, boolean z4) {
        switch (this.f2278a) {
            case 0:
                com.ledger.jz.core.state.d.f9467x = z4;
                com.ledger.jz.account.vm.e.b("item_show_image", z4).e(new com.ledger.jz.core.event.h(9));
                this.f2279b.updateView();
                break;
            case 1:
                com.ledger.jz.core.state.d.f9462r = z4;
                com.ledger.jz.account.vm.e.b("item_show_rec", z4).e(new com.ledger.jz.core.event.h(10));
                this.f2279b.updateView();
                break;
            case 2:
                com.ledger.jz.core.state.d.f9461q = z4;
                com.ledger.jz.account.vm.e.b("item_show_account", z4).e(new com.ledger.jz.core.event.h(0));
                this.f2279b.updateView();
                break;
            case 3:
                com.ledger.jz.core.state.d.f9463s = z4;
                com.ledger.jz.account.vm.e.b("item_show_remark", z4).e(new com.ledger.jz.core.event.h(7));
                this.f2279b.updateView();
                break;
            case 4:
                com.ledger.jz.core.state.d.f9464t = z4;
                com.ledger.jz.account.vm.e.b("item_remark_single", z4).e(new com.ledger.jz.core.event.h(7));
                this.f2279b.updateView();
                break;
            case 5:
                com.ledger.jz.core.state.d.f9465u = z4;
                com.ledger.jz.account.vm.e.b("item_show_tag", z4).e(new com.ledger.jz.core.event.h(1));
                this.f2279b.updateView();
                break;
            case 6:
                com.ledger.jz.core.state.d.v = z4;
                com.ledger.jz.account.vm.e.b("item_show_micrometer", z4).e(new com.ledger.jz.core.event.h(8));
                this.f2279b.updateView();
                break;
            case 7:
                com.ledger.jz.core.state.d.f9469z = z4;
                com.ledger.jz.account.vm.e.b("item_show_type", z4).e(new com.ledger.jz.core.event.h(2));
                this.f2279b.updateView();
                break;
            case 8:
                com.ledger.jz.core.state.d.f9468y = z4;
                com.ledger.jz.account.vm.e.b("item_show_member", z4).e(new com.ledger.jz.core.event.h(3));
                this.f2279b.updateView();
                break;
            default:
                com.ledger.jz.core.state.d.f9466w = z4;
                com.ledger.jz.account.vm.e.b("item_show_shop", z4).e(new com.ledger.jz.core.event.h(6));
                this.f2279b.updateView();
                break;
        }
    }
}
