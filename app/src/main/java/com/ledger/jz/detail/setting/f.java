package com.ledger.jz.detail.setting;

import android.widget.CompoundButton;
import com.ledger.jz.core.db.h;
import com.ledger.jz.core.db.m;
import com.ledger.jz.entity.AppConfigEntity;
import com.ledger.jz.entity.ConfigEntity;
import com.ledger.jz.core.event.g;
import com.ledger.jz.core.event.o;
import com.ledger.jz.core.event.q;
import com.ledger.jz.core.event.s;

/* JADX INFO: loaded from: classes3.dex */
public final class f implements CompoundButton.OnCheckedChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1521a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [com.ledger.jz.setting.DetailCreateSettingActivity.initView(com.ledger.base.activity.BaseViewModel):void, com.ledger.jz.setting.FeatureSettingActivity.initView(com.ledger.base.activity.BaseViewModel):void, com.ledger.jz.setting.HomeDataSettingActivity.initView(com.ledger.base.activity.BaseViewModel):void, com.ledger.jz.setting.SettingCreateActivity.initView(com.ledger.base.activity.BaseViewModel):void, com.ledger.jz.setting.SettingLockActivity.initView(com.ledger.base.activity.BaseViewModel):void, com.ledger.jz.setting.SettingMoreActivity.initView(com.ledger.base.activity.BaseViewModel):void, com.ledger.jz.setting.SettingNotifyActivity.initView(com.ledger.base.activity.BaseViewModel):void, com.ledger.jz.setting.SettingThemeActivity.initView(com.ledger.base.activity.BaseViewModel):void, com.ledger.jz.setting.auto.AutoSettingActivity.initView(com.ledger.base.activity.BaseViewModel):void] */
    public /* synthetic */ f(int i10) {
        this.f1521a = i10;
    }
    public final void onCheckedChanged(CompoundButton compoundButton, boolean z4) {
        switch (this.f1521a) {
            case 0:
                com.ledger.jz.core.state.d.X = z4;
                AppConfigEntity.d(Boolean.valueOf(z4), "remark_link");
                break;
            case 1:
                com.ledger.jz.core.state.d.Y = z4;
                AppConfigEntity.d(Boolean.valueOf(z4), "remark_link_empty");
                break;
            case 2:
                com.ledger.jz.core.state.d.Z = z4;
                AppConfigEntity.d(Boolean.valueOf(z4), "remark_common");
                break;
            case 3:
                ConfigEntity configEntityS = com.ledger.jz.core.state.d.s();
                configEntityS.bxNotInclude = !z4;
                h.n(ConfigEntity.class).j(configEntityS);
                m.h();
                break;
            case 4:
                ConfigEntity configEntityS2 = com.ledger.jz.core.state.d.s();
                configEntityS2.bxNotShow = !z4;
                h.n(ConfigEntity.class).j(configEntityS2);
                da.e.b().e(new z2.e());
                break;
            case 5:
                com.ledger.jz.core.state.d.f9444b0 = z4;
                com.ledger.jz.account.vm.e.b("chart_summary", z4).e(new g());
                break;
            case 6:
                com.ledger.jz.account.vm.e.b("hide_tag_none", !z4).e(new k3.g());
                break;
            case 7:
                com.ledger.jz.account.vm.e.b("hide_shop_none", !z4).e(new k3.g());
                break;
            case 8:
                com.ledger.jz.core.state.d.f9449f = z4;
                AppConfigEntity.d(Boolean.valueOf(z4), "haptic");
                break;
            case 9:
                AppConfigEntity.d(Boolean.valueOf(z4), "copy_save_time");
                break;
            case 10:
                AppConfigEntity.d(Boolean.valueOf(z4), "tag_multi");
                break;
            case 11:
                AppConfigEntity.d(Boolean.valueOf(z4), "image_auto_delete");
                break;
            case 12:
                com.ledger.jz.account.vm.e.b("hide_budget", !z4).e(new com.ledger.jz.core.event.e());
                break;
            case 13:
                boolean z7 = !z4;
                com.ledger.jz.core.state.d.I = z7;
                com.ledger.jz.account.vm.e.b("hide_book", z7).e(new com.ledger.jz.core.event.c(z7));
                break;
            case 14:
                com.ledger.jz.account.vm.e.b("home_show_quick_entry", z4).e(new q());
                break;
            case 15:
                da.e eVarB = com.ledger.jz.account.vm.e.b("hide_budget_more", z4);
                s sVar = new s();
                sVar.f8396a = z4;
                eVarB.e(sVar);
                break;
            case 16:
                AppConfigEntity.d(Boolean.valueOf(z4), "click_cover_to_book");
                break;
            case 17:
                com.ledger.jz.core.state.d.g0 = z4;
                AppConfigEntity.d(Boolean.valueOf(z4), "click_detail_to_link");
                break;
            case 18:
                AppConfigEntity.d(Boolean.valueOf(z4), "voice_remark");
                break;
            case 19:
                com.ledger.jz.core.state.d.G = z4;
                com.ledger.jz.core.state.d.A(Boolean.valueOf(z4), "lock_can_create");
                break;
            case 20:
                com.ledger.jz.core.state.d.f9460p = z4;
                AppConfigEntity.d(Boolean.valueOf(z4), "remove_recent");
                break;
            case 21:
                AppConfigEntity.d(Boolean.valueOf(z4), "notify_credit");
                break;
            case 22:
                AppConfigEntity.d(Boolean.valueOf(z4), "notify_borrow");
                break;
            case 23:
                boolean z10 = !z4;
                com.ledger.jz.core.state.d.J = z10;
                com.ledger.jz.account.vm.e.b("hide_time", z10).e(new com.ledger.jz.core.event.h(5));
                break;
            case 24:
                o1.h.c = z4;
                com.ledger.jz.account.vm.e.b("date_format", z4).e(new com.ledger.jz.core.event.h(5));
                break;
            case 25:
                com.ledger.jz.account.vm.e.b("hide_home_bottom_tab", !z4).e(new o());
                break;
            case 26:
                com.ledger.jz.core.state.d.f0 = z4;
                com.ledger.jz.account.vm.e.b("icon_round_type", z4).e(new k3.g());
                break;
            case 27:
                com.ledger.jz.core.state.d.f9448e0 = z4;
                com.ledger.jz.account.vm.e.b("icon_round_account", z4).e(new k3.g());
                break;
            case 28:
                com.ledger.jz.core.state.d.H = z4;
                com.ledger.jz.account.vm.e.b("hide_system_type", z4).e(new k3.g());
                break;
            case 101:
                AppConfigEntity.d(Boolean.valueOf(!z4), "hide_drawer_backup");
                break;
            case 102:
                AppConfigEntity.d(Boolean.valueOf(!z4), "hide_drawer_export");
                break;
            case 103:
                AppConfigEntity.d(Boolean.valueOf(!z4), "hide_drawer_recycle");
                break;
            case 104:
                AppConfigEntity.d(Boolean.valueOf(!z4), "hide_drawer_feedback");
                break;
            case 105:
                AppConfigEntity.d(Boolean.valueOf(!z4), "hide_drawer_vip");
                break;
            default:
                com.ledger.jz.core.state.d.A(Boolean.valueOf(z4), "open_sms");
                break;
        }
    }
}
