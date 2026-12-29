package com.ledger.jz.book;

import android.content.DialogInterface;
import android.content.Intent;
import androidx.appcompat.app.AppCompatDelegate;
import com.ledger.jz.detail.widget.s;
import com.ledger.jz.entity.AppConfigEntity;
import com.ledger.jz.entity.BudgetItemEntity;
import com.ledger.jz.entity.ConfigEntity;
import com.ledger.jz.entity.DetailEntity;
import com.ledger.jz.entity.DetailLinkEntity;
import com.ledger.jz.main.budget.BudgetActivity;
import com.ledger.jz.main.budget.BudgetDetailActivity;
import com.ledger.jz.main.budget.vm.BudgetTransferViewModel;
import com.ledger.jz.setting.AutoNotifySettingActivity;
import com.ledger.jz.setting.DetailCreateSettingActivity;
import com.ledger.jz.setting.SettingCreateActivity;
import com.ledger.jz.setting.SettingNotifyActivity;
import com.ledger.jz.setting.auto.AutoSettingActivity;
import com.ledger.jz.setting.auto.o;
import com.ledger.jz.setting.b1;
import com.ledger.jz.setting.backup.BackupActivity;
import com.ledger.jz.setting.d0;
import com.ledger.jz.setting.d1;
import com.ledger.jz.setting.e0;
import com.ledger.jz.setting.g1;
import com.ledger.jz.setting.SettingH1;
import com.ledger.jz.setting.Setting_K0;
import com.ledger.jz.setting.push.worker.CreateWorker;
import com.ledger.jz.setting.w0;
import com.ledger.jz.widget.CommonSettingTextView;
import com.ledger.jz.widget.appwidget.AppWidget;
import io.objectbox.relation.ToMany;
import com.ledger.jz.core.event.r;

/* JADX INFO: loaded from: classes3.dex */
public final class f implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1253a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f1254b;

    public /* synthetic */ f(int i10, Object obj) {
        this.f1253a = i10;
        this.f1254b = obj;
    }

    /* JADX DEBUG: Class process forced to load method for inline: com.ledger.jz.main.budget.BudgetActivity.h(com.ledger.jz.main.budget.BudgetActivity, int):void */
    /* JADX DEBUG: Class process forced to load method for inline: com.ledger.jz.setting.DetailCreateSettingActivity.i(com.ledger.jz.setting.DetailCreateSettingActivity):void */
    /* JADX DEBUG: Class process forced to load method for inline: com.ledger.jz.setting.HomeDataSettingActivity.h(com.ledger.jz.setting.HomeDataSettingActivity):com.ledger.jz.databinding.SettingHomeDataActivityBinding */
    /* JADX DEBUG: Class process forced to load method for inline: com.ledger.jz.setting.SettingCreateActivity.h(com.ledger.jz.setting.SettingCreateActivity):com.ledger.jz.databinding.SettingBillActivityBinding */
    /* JADX DEBUG: Class process forced to load method for inline: com.ledger.jz.setting.SettingLockActivity.h(com.ledger.jz.setting.SettingLockActivity):com.ledger.jz.databinding.LockConfigActivityBinding */
    /* JADX DEBUG: Class process forced to load method for inline: com.ledger.jz.setting.SettingNotifyActivity.h(com.ledger.jz.setting.SettingNotifyActivity):com.ledger.jz.databinding.SettingNotifyActivityBinding */
    /* JADX DEBUG: Class process forced to load method for inline: com.ledger.jz.setting.SettingThemeActivity.h(com.ledger.jz.setting.SettingThemeActivity):com.ledger.jz.databinding.SettingThemeActivityBinding */
    public final void onClick(DialogInterface dialogInterface, int i10) {
        ToMany<DetailEntity> toMany;
        int i11 = 0;
        int i12 = 1;
        Object obj = this.f1254b;
        switch (this.f1253a) {
            case 0:
                ((e) obj).f1252b.showLoadingDialog(com.ledger.jz.R.string.doing);
                new d(i12, this).f(new Void[0]);
                break;
            case 1:
                ((s) obj).onDelete();
                break;
            case 2:
                DetailEntity detailEntity = (DetailEntity) obj;
                DetailLinkEntity target = detailEntity.link.getTarget();
                if (target != null && (toMany = target.list) != null) {
                    while (true) {
                        if (i11 >= toMany.size()) {
                            i11 = -1;
                            break;
                        } else if (toMany.get(i11).id != detailEntity.id) {
                            i11++;
                        } else {
                            break;
                        }
                    }
                    if (i11 != -1) {
                        target.list.remove(i11);
                        com.ledger.jz.core.db.h.n(DetailLinkEntity.class).j(target);
                    }
                }
                detailEntity.link.setTarget(null);
                com.ledger.jz.core.db.h.n(DetailEntity.class).j(detailEntity);
                da.e.b().e(new k3.g());
                break;
            case 3:
                ((BudgetActivity) ((a) obj).f1245b).add(i10);
                break;
            case 4:
                BudgetDetailActivity budgetDetailActivity = (BudgetDetailActivity) obj;
                com.ledger.jz.core.db.h.n(BudgetItemEntity.class).o(budgetDetailActivity.vm.f8960a.id);
                da.e.b().e(new r3.a());
                budgetDetailActivity.finish();
                break;
            case 5:
                com.ledger.jz.main.budget.k kVar = (com.ledger.jz.main.budget.k) obj;
                BudgetTransferViewModel budgetTransferViewModel = kVar.f1985b;
                budgetTransferViewModel.setFromEntity(budgetTransferViewModel.getList().get(i10));
                kVar.c.updateFrom();
                break;
            case 6:
                com.ledger.jz.main.budget.k kVar2 = (com.ledger.jz.main.budget.k) obj;
                BudgetTransferViewModel budgetTransferViewModel2 = kVar2.f1985b;
                budgetTransferViewModel2.setToEntity(budgetTransferViewModel2.getList().get(i10));
                kVar2.c.updateTo();
                break;
            case 7:
                if (i10 == 0) {
                    BudgetItemEntity budgetItemEntity = (BudgetItemEntity) obj;
                    budgetItemEntity.showHome = false;
                    com.ledger.jz.core.db.h.n(BudgetItemEntity.class).j(budgetItemEntity);
                    da.e.b().e(new r3.a());
                }
                break;
            case 8:
                com.ledger.jz.main.home.a aVar = (com.ledger.jz.main.home.a) obj;
                aVar.f1994b.startActivity(new Intent(aVar.f1994b.getActivity(), (Class<?>) BackupActivity.class));
                break;
            case 9:
                if (i10 > 0) {
                    i10 = ConfigEntity.j(i10);
                }
                if (i10 != com.ledger.jz.core.state.d.f9451i) {
                    com.ledger.jz.core.state.d.f9451i = i10;
                    AppConfigEntity.d(Integer.valueOf(i10), "auto_notify_text");
                    AutoNotifySettingActivity autoNotifySettingActivity = ((com.ledger.jz.setting.s) obj).f2331b;
                    autoNotifySettingActivity.mBinding.layoutNotify.setText(autoNotifySettingActivity.getNotifyTypeName(com.ledger.jz.core.state.d.f9451i));
                    autoNotifySettingActivity.sendBroadcast(new Intent((com.ledger.jz.BuildConfig.APPLICATION_ID + ".auto.action.UPDATE")));
                }
                break;
            case 10:
                if (i10 > 0) {
                    i10 = ConfigEntity.j(i10);
                }
                if (i10 != com.ledger.jz.core.state.d.f9453j) {
                    com.ledger.jz.core.state.d.f9453j = i10;
                    AppConfigEntity.d(Integer.valueOf(i10), "auto_notify_text2");
                    AutoNotifySettingActivity autoNotifySettingActivity2 = ((com.ledger.jz.setting.s) obj).f2331b;
                    autoNotifySettingActivity2.mBinding.layoutNotify2.setText(autoNotifySettingActivity2.getNotifyTypeName(com.ledger.jz.core.state.d.f9453j));
                    autoNotifySettingActivity2.sendBroadcast(new Intent((com.ledger.jz.BuildConfig.APPLICATION_ID + ".auto.action.UPDATE")));
                }
                break;
            case 11:
                d0 d0Var = (d0) obj;
                DetailCreateSettingActivity detailCreateSettingActivity = d0Var.c;
                detailCreateSettingActivity.mChange = true;
                boolean z4 = i10 == 1;
                com.ledger.jz.core.state.d.D = z4;
                AppConfigEntity.d(Boolean.valueOf(z4), "keyboard_large");
                CommonSettingTextView commonSettingTextView = detailCreateSettingActivity.mBinding.tvKeyboardSize;
                boolean z7 = com.ledger.jz.core.state.d.D;
                String[] strArr = d0Var.f2231b;
                commonSettingTextView.setText(z7 ? strArr[1] : strArr[0]);
                break;
            case 12:
                d0 d0Var2 = (d0) obj;
                DetailCreateSettingActivity detailCreateSettingActivity2 = d0Var2.c;
                detailCreateSettingActivity2.mChange = true;
                com.ledger.jz.core.state.d.W = i10;
                AppConfigEntity.d(Integer.valueOf(i10), "create_default_tab");
                detailCreateSettingActivity2.mBinding.layoutDefaultTab.setText(d0Var2.f2231b[i10]);
                break;
            case 13:
                boolean z10 = i10 == 0;
                com.ledger.jz.core.state.d.f9442a0 = z10;
                AppConfigEntity.d(Boolean.valueOf(z10), "image_quality_low");
                DetailCreateSettingActivity detailCreateSettingActivity3 = ((e0) obj).f2237b;
                detailCreateSettingActivity3.mBinding.layoutImageQuality.setText(detailCreateSettingActivity3.getResources().getStringArray(com.ledger.jz.R.array.image_quality)[!com.ledger.jz.core.state.d.f9442a0 ? 1 : 0]);
                break;
            case 14:
                d0 d0Var3 = (d0) obj;
                DetailCreateSettingActivity detailCreateSettingActivity4 = d0Var3.c;
                detailCreateSettingActivity4.mChange = true;
                int i13 = Integer.parseInt(d0Var3.f2231b[i10]);
                com.ledger.jz.core.state.d.f9441a = i13;
                AppConfigEntity.d(Integer.valueOf(i13), "type_count");
                detailCreateSettingActivity4.mBinding.layoutTypeCount.setText(String.valueOf(com.ledger.jz.core.state.d.f9441a));
                break;
            case 15:
                com.ledger.jz.core.state.d.s().homeRefresh = Integer.valueOf(i10);
                com.ledger.jz.core.db.h.n(ConfigEntity.class).j(com.ledger.jz.core.state.d.s());
                Setting_K0 k0Var = (Setting_K0) obj;
                k0Var.c.mBinding.tvRefresh.setText(k0Var.f2295b[i10]);
                break;
            case 16:
                AppConfigEntity.d(Integer.valueOf(4 + i10), "home_detail_count");
                Setting_K0 k0Var2 = (Setting_K0) obj;
                k0Var2.c.mBinding.tvDetailCount.setText(k0Var2.f2295b[i10]);
                da.e.b().e(new r());
                break;
            case 17:
                com.ledger.jz.core.state.d.R = i10;
                AppConfigEntity.d(Integer.valueOf(i10), "long_click_action");
                SettingCreateActivity settingCreateActivity = ((w0) obj).f2398b;
                settingCreateActivity.mBinding.layoutLongClick.setText(settingCreateActivity.getResources().getStringArray(com.ledger.jz.R.array.setting_long_click)[i10]);
                break;
            case 18:
                com.ledger.jz.core.state.d.f9443b = i10;
                AppConfigEntity.d(Integer.valueOf(i10), "fab_position");
                da.e.b().e(new com.ledger.jz.core.event.j());
                SettingCreateActivity settingCreateActivity2 = ((w0) obj).f2398b;
                settingCreateActivity2.mBinding.layoutFabPosition.setText(settingCreateActivity2.getResources().getStringArray(com.ledger.jz.R.array.fab_position)[i10]);
                break;
            case 19:
                ((b1) ((com.ledger.jz.main.home.f) obj).f2000b).f2101b.f2011b.mBinding.switchLock.setChecked(true);
                break;
            case 20:
                d1 d1Var = (d1) obj;
                SettingNotifyActivity settingNotifyActivity = d1Var.c;
                settingNotifyActivity.mBinding.switchNotifyCredit.setSubTitle(settingNotifyActivity.getString(com.ledger.jz.R.string.setting_notify_create_sub_title, d1Var.f2233b[i10]));
                AppConfigEntity.d(Integer.valueOf(i10), "notify_credit_time");
                b3.a.c();
                break;
            case 21:
                d1 d1Var2 = (d1) obj;
                SettingNotifyActivity settingNotifyActivity2 = d1Var2.c;
                settingNotifyActivity2.mBinding.switchNotifyBorrow.setSubTitle(settingNotifyActivity2.getString(com.ledger.jz.R.string.setting_notify_create_sub_title, d1Var2.f2233b[i10]));
                AppConfigEntity.d(Integer.valueOf(i10), "notify_borrow_time");
                q3.a.a();
                break;
            case 22:
                d1 d1Var3 = (d1) obj;
                SettingNotifyActivity settingNotifyActivity3 = d1Var3.c;
                settingNotifyActivity3.mBinding.layoutNotifyCreate.setSubTitle(settingNotifyActivity3.getString(com.ledger.jz.R.string.setting_notify_create_sub_title, d1Var3.f2233b[i10]));
                AppConfigEntity.d(Integer.valueOf(i10), "notify_create_time");
                if (settingNotifyActivity3.mBinding.layoutNotifyCreate.getSwitch().isChecked()) {
                    CreateWorker.putRequest();
                }
                break;
            case 23:
                if (i10 != AppConfigEntity.b("bottom_bar_style", 0)) {
                    AppConfigEntity.d(Integer.valueOf(i10), "bottom_bar_style");
                    g1 g1Var = (g1) obj;
                    g1Var.c.mBinding.tvBarStyle.setText(g1Var.f2281b[i10]);
                    da.e.b().e(new com.ledger.jz.core.event.d(i10));
                }
                break;
            case 24:
                boolean z11 = i10 == 0;
                if (com.ledger.jz.core.state.d.f9447e != z11) {
                    com.ledger.jz.core.state.d.f9447e = z11;
                    com.ledger.jz.account.vm.e.b("theme_amount", z11).e(new com.ledger.jz.core.event.h(4));
                    AppWidget.c(true, false);
                }
                ((SettingH1) obj).f2286b.mBinding.tvAmountColor.setText(com.ledger.jz.core.state.d.f9447e ? com.ledger.jz.R.string.setting_theme_color_speeding_red : com.ledger.jz.R.string.setting_theme_color_speeding_green);
                break;
            case 25:
                boolean z12 = i10 == 1;
                if (com.ledger.jz.core.state.d.c != z12) {
                    com.ledger.jz.core.state.d.c = z12;
                    com.ledger.jz.core.state.d.A(Boolean.valueOf(z12), "amount_system_font");
                    da.e.b().e(new com.ledger.jz.core.event.a());
                }
                ((SettingH1) obj).f2286b.mBinding.tvFont.setText(com.ledger.jz.core.state.d.c ? com.ledger.jz.R.string.setting_theme_dark_system : com.ledger.jz.R.string.setting_theme_font);
                break;
            case 26:
                g1 g1Var2 = (g1) obj;
                g1Var2.c.mBinding.tvDark.setText(g1Var2.f2281b[i10]);
                if (i10 != com.ledger.jz.core.state.d.f9457m) {
                    com.ledger.jz.core.state.d.f9457m = i10;
                    com.ledger.jz.core.state.d.A(Integer.valueOf(i10), "dark_mode");
                    if (i10 == 0) {
                        AppCompatDelegate.setDefaultNightMode(-1);
                    } else if (i10 != 1) {
                        AppCompatDelegate.setDefaultNightMode(2);
                    } else {
                        AppCompatDelegate.setDefaultNightMode(1);
                    }
                }
                break;
            case 27:
                com.ledger.jz.core.state.d.V = i10;
                AppConfigEntity.d(Integer.valueOf(i10), "auto_member_mode");
                c4.a aVar2 = (c4.a) obj;
                ((AutoSettingActivity) aVar2.c).mBinding.layoutMember.setText(((String[]) aVar2.f329b)[com.ledger.jz.core.state.d.V]);
                break;
            case 28:
                com.ledger.jz.core.state.d.S = i10;
                AppConfigEntity.d(Integer.valueOf(i10), "auto_remark_mode");
                o oVar = (o) obj;
                oVar.f2052b.mBinding.layoutRemark.setText(oVar.f2052b.getResources().getStringArray(com.ledger.jz.R.array.auto_remark)[com.ledger.jz.core.state.d.S]);
                break;
            default:
                com.ledger.jz.core.state.d.T = i10;
                AppConfigEntity.d(Integer.valueOf(i10), "auto_tag_mode");
                o oVar2 = (o) obj;
                oVar2.f2052b.mBinding.layoutTag.setText(oVar2.f2052b.getResources().getStringArray(com.ledger.jz.R.array.auto_tag)[com.ledger.jz.core.state.d.T]);
                break;
        }
    }
}
