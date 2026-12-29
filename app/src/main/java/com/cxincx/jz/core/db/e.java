package com.cxincx.jz.core.db;

import android.appwidget.AppWidgetManager;
import android.content.ComponentName;
import android.content.Intent;
import android.os.Build;
import android.text.TextUtils;
import androidx.core.os.EnvironmentCompat;
import androidx.exifinterface.media.ExifInterface;
import com.cxincx.base.activity.BaseApplication;
import com.cxincx.jz.account.AccountDetailActivity;
import com.cxincx.jz.entity.AccountBookEntity;
import com.cxincx.jz.entity.AccountEntity;
import com.cxincx.jz.entity.AccountEntity_;
import com.cxincx.jz.entity.AppConfigEntity;
import com.cxincx.jz.entity.AutoDraftEntity;
import com.cxincx.jz.entity.BudgetItemEntity;
import com.cxincx.jz.entity.BudgetItemEntity_;
import com.cxincx.jz.entity.DbFixEntity;
import com.cxincx.jz.entity.DetailEntity;
import com.cxincx.jz.entity.HookEntity;
import com.cxincx.jz.entity.SearchHistoryEntity;
import com.cxincx.jz.entity.SearchHistoryEntity_;
import com.cxincx.jz.entity.SmsEntity;
import com.cxincx.jz.main.blacklist.BlackListModel;
import com.cxincx.jz.main.budget.vm.BudgetTransferViewModel;
import com.cxincx.jz.main.voice.VoiceCounter$Data;
import com.cxincx.jz.setting.auto.AutoWidget;
import com.cxincx.jz.widget.appwidget.MiuiWidget2;
import com.cxincx.jz.z.vm.VipSecretModel;
import com.hjq.toast.Toaster;
import com.umeng.analytics.MobclickAgent;
import com.umeng.analytics.pro.bv;
import com.umeng.commonsdk.UMConfigure;
import io.objectbox.query.Query;
import io.objectbox.query.QueryBuilder;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import kotlin.reflect.w;

/* JADX INFO: loaded from: classes3.dex */
public final class e implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f308a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [com.cxincx.jz.core.db.e.run():void, com.cxincx.jz.account.p.onClick(android.content.DialogInterface, int):void, com.cxincx.jz.account.vm.AccountEditViewModel.autoNotifyUpdate():void, com.cxincx.jz.detail.search.vm.SearchViewModel.clearHistory():void, com.cxincx.jz.detail.selector.h.onCheckedChanged(android.widget.CompoundButton, boolean):void, com.cxincx.jz.entity.h0.l(int, java.lang.Object):void, com.cxincx.jz.entity.h0.onActiveComplete():void, com.cxincx.jz.main.MainActivity.onEventVipChanged(o5.b):void, com.cxincx.jz.main.MainActivity.onStart():void, com.cxincx.jz.setting.HomeDataSettingActivity.onActivityResult(int, int, android.content.Intent):void, com.cxincx.jz.setting.m0.onClick(android.view.View):void, com.cxincx.jz.setting.v0.onClick(android.content.DialogInterface, int):void, com.cxincx.jz.startup.StartupActivity.handleUpgradeAfter(int):void, com.cxincx.jz.startup.StartupActivity.initConfigAsync():void, com.tencent.bugly.proguard.at.f():void, com.tencent.bugly.proguard.at.g():void, h4.b.I(android.content.Context, java.lang.String, boolean):boolean, l5.a.l():void, v3.a.onClick(android.view.View):void, com.cxincx.jz.core.state.d.t():void] */
    public /* synthetic */ e(int i10) {
        this.f308a = i10;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x00a1  */
    public final void run() {
        long j3;
        BlackListModel.Item item;
        List<BlackListModel.Item> list;
        VipSecretModel vipSecretModelK;
        switch (this.f308a) {
            case 0:
                w.E("start fix data");
                h.D(1L, true);
                h.A(1L, true);
                h.G(1L, true);
                h.y(1L, true);
                w.E("finish fix data");
                break;
            case 1:
                w.E("start init data");
                AccountBookEntity accountBookEntity = new AccountBookEntity(1L, "日常账本");
                accountBookEntity.theme = 1;
                h.n(AccountBookEntity.class).j(accountBookEntity);
                ArrayList arrayList = new ArrayList(1);
                arrayList.add(new AccountEntity("现金", 0, 0, 1L, false));
                h.n(AccountEntity.class).k(arrayList);
                h.B(1L);
                h.F(1L);
                h.C(1L);
                h.E(1L);
                h.D(1L, false);
                h.A(1L, false);
                h.G(1L, false);
                h.y(1L, false);
                h.z(1L);
                com.cxincx.jz.setting.currency.c.m(true);
                w.E("finish init data");
                break;
            case 2:
                QueryBuilder queryBuilderL = h.n(AccountEntity.class).l();
                queryBuilderL.greater(AccountEntity_.bookId, 0L);
                queryBuilderL.isNull(AccountEntity_.books);
                Query queryD = queryBuilderL.build();
                List<AccountEntity> listR = queryD.find();
                queryD.close();
                if (listR.size() > 0) {
                    for (AccountEntity accountEntity : listR) {
                        ArrayList arrayList2 = new ArrayList();
                        accountEntity.books = arrayList2;
                        arrayList2.add(Long.valueOf(accountEntity.bookId));
                        accountEntity.bookId = 0L;
                    }
                    h.n(AccountEntity.class).k(listR);
                }
                break;
            case 3:
                BaseApplication.f1092a.sendBroadcast(new Intent((com.cxincx.jz.BuildConfig.APPLICATION_ID + ".auto.action.UPDATE")));
                break;
            case 4:
                com.cxincx.jz.core.state.d.f9443b = AppConfigEntity.b("fab_position", 0);
                com.cxincx.jz.core.state.d.f9460p = AppConfigEntity.a("remove_recent", false);
                com.cxincx.jz.core.state.d.f9441a = AppConfigEntity.b("type_count", f1.b.o() ? 12 : 8);
                com.cxincx.jz.core.state.d.f9447e = AppConfigEntity.a("theme_amount", true);
                com.cxincx.jz.core.state.d.f9449f = AppConfigEntity.a("haptic", true);
                com.cxincx.jz.core.state.d.f9461q = AppConfigEntity.a("item_show_account", true);
                com.cxincx.jz.core.state.d.f9462r = AppConfigEntity.a("item_show_rec", false);
                com.cxincx.jz.core.state.d.f9465u = AppConfigEntity.a("item_show_tag", true);
                com.cxincx.jz.core.state.d.v = AppConfigEntity.a("item_show_micrometer", true);
                com.cxincx.jz.core.state.d.f9463s = AppConfigEntity.a("item_show_remark", true);
                com.cxincx.jz.core.state.d.f9464t = AppConfigEntity.a("item_remark_single", false);
                com.cxincx.jz.core.state.d.f9466w = AppConfigEntity.a("item_show_shop", true);
                com.cxincx.jz.core.state.d.f9467x = AppConfigEntity.a("item_show_image", true);
                com.cxincx.jz.core.state.d.f9468y = AppConfigEntity.a("item_show_member", false);
                com.cxincx.jz.core.state.d.f9469z = AppConfigEntity.a("item_show_type", false);
                com.cxincx.jz.core.state.d.A = AppConfigEntity.a("surprise", false);
                com.cxincx.jz.core.state.d.B = AppConfigEntity.a("keyboard_desc", false);
                com.cxincx.jz.core.state.d.C = AppConfigEntity.a("keyboard_show_calculate", false);
                com.cxincx.jz.core.state.d.D = AppConfigEntity.a("keyboard_large", false);
                com.cxincx.jz.core.state.d.f9450h = Long.parseLong(AppConfigEntity.c("auto_book", String.valueOf(0L)));
                com.cxincx.jz.core.state.d.f9459o = AppConfigEntity.a("auto_repeat", true);
                com.cxincx.jz.core.state.d.f9451i = AppConfigEntity.b("auto_notify_text", 0);
                com.cxincx.jz.core.state.d.f9453j = AppConfigEntity.b("auto_notify_text2", -1);
                com.cxincx.jz.core.state.d.f9455k = Long.parseLong(AppConfigEntity.c("auto_notify_book", String.valueOf(-1L)));
                com.cxincx.jz.core.state.d.H = AppConfigEntity.a("hide_system_type", true);
                com.cxincx.jz.core.state.d.I = AppConfigEntity.a("hide_book", false);
                com.cxincx.jz.core.state.d.J = AppConfigEntity.a("hide_time", false);
                com.cxincx.jz.core.state.d.L = AppConfigEntity.a("hide_shop", false);
                com.cxincx.jz.core.state.d.O = AppConfigEntity.a("hide_currency", false);
                com.cxincx.jz.core.state.d.P = AppConfigEntity.a("hide_preferential", false);
                com.cxincx.jz.core.state.d.M = AppConfigEntity.a("hide_tag", false);
                com.cxincx.jz.core.state.d.N = AppConfigEntity.a("auto_channel_tag", false);
                com.cxincx.jz.core.state.d.K = AppConfigEntity.a("hide_member", false);
                com.cxincx.jz.core.state.d.R = AppConfigEntity.b("long_click_action", -1);
                com.cxincx.jz.core.state.d.S = AppConfigEntity.b("auto_remark_mode", 0);
                com.cxincx.jz.core.state.d.T = AppConfigEntity.b("auto_tag_mode", 0);
                com.cxincx.jz.core.state.d.U = AppConfigEntity.b("auto_shop_mode", 0);
                com.cxincx.jz.core.state.d.V = AppConfigEntity.b("auto_member_mode", 0);
                com.cxincx.jz.core.state.d.W = AppConfigEntity.b("create_default_tab", 0);
                com.cxincx.jz.core.state.d.Q = AppConfigEntity.a("income_type", false);
                com.cxincx.jz.core.state.d.X = AppConfigEntity.a("remark_link", true);
                com.cxincx.jz.core.state.d.Y = AppConfigEntity.a("remark_link_empty", false);
                com.cxincx.jz.core.state.d.Z = AppConfigEntity.a("remark_common", false);
                com.cxincx.jz.core.state.d.f9442a0 = AppConfigEntity.a("image_quality_low", false);
                com.cxincx.jz.core.state.d.f9444b0 = AppConfigEntity.a("chart_summary", false);
                com.cxincx.jz.core.state.d.d = AppConfigEntity.a("location_show_detail", false);
                com.cxincx.jz.core.state.d.f9446d0 = AppConfigEntity.a("calendar_show_lunar", true);
                com.cxincx.jz.core.state.d.g0 = AppConfigEntity.a("click_detail_to_link", true);
                o1.h.c = AppConfigEntity.a("date_format", true);
                boolean zA = AppConfigEntity.a("icon_round", true);
                com.cxincx.jz.core.state.d.f9448e0 = AppConfigEntity.a("icon_round_account", zA);
                com.cxincx.jz.core.state.d.f0 = AppConfigEntity.a("icon_round_type", zA);
                break;
            case 5:
                Map<String, ?> all = BaseApplication.f1092a.getSharedPreferences("jz_config", 0).getAll();
                if (all != null && !all.isEmpty()) {
                    String[] strArr = {"secret", "open_jz", "show_operation", AccountDetailActivity.TIP, "currency_rate_data", "backup_tip_need_show_web", "backup_tip_ali_invalid", "show_home_setting_tip", "location", "write_log", "currency_rate_data_update_time", "backup_device_name", "upload_secret", "auto_config", AutoWidget.INIT_AUTO, "dynamic_theme", "font_scale", "font_scale_need_tip", "amount_system_font", "init_data", "request_notification", "dark_mode", "open_sms", "open_sms_clip", "sms_clip_last", "quick_sync", "quick_sync_time", "show_guide", "last_backup_time", "last_backup_time_web", "home_backup_click", "backup_hour", "transfer_index", "hide_account_amount", "last_account_group", "hide_cycle", "theme", "auto_backup", "auto_backup_web", "home_refresh", "auto_backup_web_wifi", "bottom_bar_style", "show_praise", "backup_upgrade_jgy", "show_beta", "fix_120_type", "auto_edit_tip", "show_speeding_manage_tip", "show_income_manage_tip", "show_tag_manage_tip", "show_shop_manage_tip", "ignore_auto_dialog_tip", "need_budget_update_tip", "show_budget_edit_tip", "show_installment_edit_tip", "show_active_tip", "show_web_import_tip", "lock", "lock_can_create", "lock_finger", "order"};
                    for (Map.Entry<String, ?> entry : all.entrySet()) {
                        String key = entry.getKey();
                        int i10 = 0;
                        while (true) {
                            if (i10 >= 61) {
                                if (entry.getValue() == null) {
                                }
                                AppConfigEntity.d(String.valueOf(entry.getValue()), entry.getKey());
                                break;
                            } else if (!Objects.equals(strArr[i10], key)) {
                                i10++;
                            }
                        }
                    }
                }
                DbFixEntity.b("fixConfig3230");
                break;
            case 6:
                AppConfigEntity.d(Integer.valueOf(com.cxincx.jz.core.state.d.l("bottom_bar_style", 0)), "bottom_bar_style");
                DbFixEntity.b("fixConfig3240");
                break;
            case 7:
                AppConfigEntity.d(Boolean.valueOf(com.cxincx.jz.core.state.d.d), "location_show_detail");
                break;
            case 8:
                com.cxincx.jz.core.state.d.F(true);
                break;
            case 9:
                com.cxincx.jz.core.state.d.A(Boolean.TRUE, "open_url_scheme");
                break;
            case 10:
                h.n(AutoDraftEntity.class).r();
                da.e.b().e(new z3.a());
                Toaster.show(com.cxincx.jz.R.string.delete_success);
                break;
            case 11:
                h.n(SmsEntity.class).r();
                da.e.b().e(new z3.b());
                Toaster.show(com.cxincx.jz.R.string.delete_success);
                break;
            case 12:
                com.cxincx.jz.setting.currency.c.m(true);
                break;
            case 13:
                com.cxincx.jz.setting.cycle.m.y();
                break;
            case 14:
                break;
            case 15:
                break;
            case 16:
                BaseApplication baseApplication = BaseApplication.f1092a;
                try {
                    AppWidgetManager appWidgetManager = AppWidgetManager.getInstance(baseApplication);
                    int i11 = MiuiWidget2.f2444a;
                    int[] appWidgetIds = appWidgetManager.getAppWidgetIds(new ComponentName(baseApplication, (Class<?>) MiuiWidget2.class));
                    if (appWidgetIds.length > 0) {
                        new k5.f(k5.d.a(), appWidgetIds, baseApplication, appWidgetManager).f(new Void[0]);
                    }
                } catch (Exception e2) {
                    e2.printStackTrace();
                    return;
                }
                break;
            case 17:
                QueryBuilder queryBuilderL2 = h.n(SearchHistoryEntity.class).l();
                queryBuilderL2.equal(SearchHistoryEntity_.bookId, com.cxincx.jz.core.state.d.s().a().id);
                Query queryD2 = queryBuilderL2.build();
                queryD2.remove();
                queryD2.close();
                break;
            case 18:
                QueryBuilder queryBuilderL3 = h.n(BudgetItemEntity.class).l();
                queryBuilderL3.equal(BudgetItemEntity_.isRepeat, true);
                queryBuilderL3.equal(BudgetItemEntity_.isCarryOver, true);
                Query queryD3 = queryBuilderL3.build();
                List<BudgetItemEntity> listR2 = queryD3.find();
                queryD3.close();
                if (k0.a.C(listR2)) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    for (BudgetItemEntity budgetItemEntity : listR2) {
                        budgetItemEntity.nextCarryOverTime = budgetItemEntity.a(jCurrentTimeMillis);
                        j7.c.a(budgetItemEntity.name + " update nextCarryOverTime " + o1.h.y(budgetItemEntity.nextCarryOverTime));
                    }
                    h.n(BudgetItemEntity.class).k(listR2);
                }
                BudgetTransferViewModel.updateNextTime();
                break;
            case 19:
                com.bumptech.glide.c.j();
                break;
            case 20:
                AppConfigEntity.d(Boolean.TRUE, "praise_finish");
                break;
            case 21:
                VoiceCounter$Data voiceCounter$Data = new VoiceCounter$Data();
                voiceCounter$Data.date = o1.h.v(System.currentTimeMillis());
                VoiceCounter$Data voiceCounter$Data2 = (VoiceCounter$Data) com.cxincx.jz.utils.a.b(VoiceCounter$Data.class, AppConfigEntity.c("voice_data", null));
                if (voiceCounter$Data2 != null && voiceCounter$Data.date.equals(voiceCounter$Data2.date)) {
                    voiceCounter$Data.count = voiceCounter$Data2.count;
                }
                voiceCounter$Data.count++;
                AppConfigEntity.d(com.cxincx.jz.utils.a.f(voiceCounter$Data), "voice_data");
                j7.c.a("voice today use " + voiceCounter$Data.count);
                break;
            case 22:
                System.exit(0);
                break;
            default:
                String strV = o1.h.v(System.currentTimeMillis());
                boolean zEquals = com.cxincx.jz.core.state.d.q("open_jz", "").equals(strV);
                String uMIDString = null;
                if (uMIDString == null) {
                    item = null;
                    j3 = 1;
                } else {
                    j3 = 1;
                    BlackListModel blackListModel = (BlackListModel) com.cxincx.jz.utils.a.b(BlackListModel.class, c0.b.e(d3.b.c("blc"), com.cxincx.jz.core.state.l.safeSub(com.cxincx.jz.core.state.l.u(4), 1, 15) + "q6"));
                    if (blackListModel != null && (list = blackListModel.f1965s) != null) {
                        Iterator<BlackListModel.Item> it = list.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                BlackListModel.Item next = it.next();
                                if (uMIDString.equals(next.id)) {
                                    item = next;
                                }
                            } else if (o1.a.f7875i) {
                                item = null;
                            } else {
                                item = null;
                            }
                        }
                    } else if (o1.a.f7875i || (h.n(HookEntity.class).c(0L) <= 0 && !com.cxincx.jz.main.blacklist.a.a())) {
                        item = null;
                    } else {
                        item = new BlackListModel.Item();
                        item.id = uMIDString;
                        item.f1966t = 1;
                    }
                }
                if (item != null) {
                    int i12 = item.f1966t;
                    if (i12 != 1 || zEquals) {
                        if (i12 == 2) {
                            if (o1.a.f7875i) {
                                VipSecretModel vipSecretModelK2 = o1.a.k();
                                if (vipSecretModelK2 == null || TextUtils.isEmpty(vipSecretModelK2.f2562o) || !(vipSecretModelK2.f2562o.contains(ExifInterface.GPS_MEASUREMENT_IN_PROGRESS) || vipSecretModelK2.f2562o.contains(ExifInterface.LONGITUDE_WEST))) {
                                    try {
                                        com.cxincx.jz.core.state.l.d(new File(c0.b.h() + File.separator + BaseApplication.f1092a.getString(com.cxincx.jz.R.string.app_name)));
                                    } catch (Exception e5) {
                                        d3.b.f(e5);
                                    }
                                    new i4.d().b();
                                    h.n(DetailEntity.class).r();
                                    h.n(AccountEntity.class).r();
                                    com.cxincx.jz.core.state.d.E(false);
                                    d3.b.b("bl_observe2", "stop", item.id + " D");
                                    Toaster.showLong(com.cxincx.jz.R.string.main_hook);
                                    com.cxincx.jz.core.util.i.m().postDelayed(new e(22), 5000L);
                                } else {
                                    d3.b.b("bl_observe2", "stop", item.id + " " + vipSecretModelK2.f2562o);
                                }
                            } else {
                                d3.b.b("bl_observe2", "stop", item.id + " NV");
                            }
                        }
                        break;
                    } else {
                        boolean z4 = o1.a.f7875i && com.cxincx.jz.main.blacklist.a.a();
                        StringBuilder sb = new StringBuilder();
                        sb.append(item.id);
                        sb.append(" ");
                        if (o1.a.f7875i) {
                            sb.append("T-");
                            sb.append(z4);
                            VipSecretModel vipSecretModelK3 = o1.a.k();
                            String str = vipSecretModelK3 != null ? vipSecretModelK3.f2562o : "null";
                            sb.append(" ");
                            sb.append(str);
                        } else {
                            sb.append("F");
                        }
                        long jC = h.n(DetailEntity.class).c(0L);
                        boolean z7 = z4;
                        if (jC <= s5.a.q(50, -50)) {
                            sb.append(" detail:min");
                        } else {
                            sb.append(" detail:");
                            sb.append((jC / 1000) + j3);
                            sb.append("k");
                        }
                        sb.append(" count:");
                        sb.append(h.n(HookEntity.class).c(0L));
                        sb.append(" local:");
                        sb.append(com.cxincx.jz.core.state.d.b("auto_backup", false));
                        sb.append(" web:");
                        sb.append(com.cxincx.jz.core.state.d.y());
                        sb.append(" ");
                        sb.append(f1.b.k());
                        if (z7) {
                            d3.b.b("bl_observe2", "new_h", sb.toString());
                        } else {
                            d3.b.b("bl_observe2", "new_nk", sb.toString());
                        }
                    }
                }
                if (!zEquals) {
                    com.cxincx.jz.core.state.d.A(strV, "open_jz");
                    HashMap map = new HashMap(4);
                    if (!o1.a.f7875i || (vipSecretModelK = o1.a.k()) == null) {
                        map.put("type", "-1");
                        map.put(bv.aC, "N");
                    } else {
                        map.put("type", String.valueOf(vipSecretModelK.type));
                        map.put(bv.aC, "Y");
                    }
                    String str2 = Build.MANUFACTURER;
                    if (TextUtils.isEmpty(str2)) {
                        str2 = EnvironmentCompat.MEDIA_UNKNOWN;
                    }
                    map.put("op_device", str2);
                    String string = BaseApplication.f1092a.getSharedPreferences("jz_webdav", 0).getString("type", "webdav");
                    if (TextUtils.isEmpty(string)) {
                        string = "empty";
                    }
                    map.put("web", string);
                    break;
                }
                break;
        }
    }
}
