// Modified for source publication: local configuration and missing-configuration handling.
package com.ledger.jz.chart;

import android.text.TextUtils;
import androidx.appcompat.widget.SwitchCompat;
import com.ledger.base.activity.BaseApplication;
import com.ledger.base.widget.DayPickerDialog;
import com.ledger.jz.detail.DetailCreateStarter;
import com.ledger.jz.detail.setting.DetailCommonRemarkManageActivity;
import com.ledger.jz.entity.CycleEntity;
import com.ledger.jz.entity.CycleEntity_;
import com.ledger.jz.entity.h0;
import com.ledger.jz.main.home.HomeViewModel;
import com.ledger.jz.setting.AppWidgetDataSettingActivity;
import com.ledger.jz.setting.SettingChartActivity;
import com.ledger.jz.setting.SettingMoreActivity;
import com.ledger.jz.setting.SettingThemeActivity;
import com.ledger.jz.setting.auto.SmsActivity;
import com.ledger.jz.setting.auto.g0;
import com.ledger.jz.setting.auto.j0;
import com.ledger.jz.setting.auto.s;
import com.ledger.jz.setting.backup.BackupActivity;
import com.ledger.jz.setting.backup.BackupLoginActivity;
import com.ledger.jz.setting.backup.vm.BackupFragmentViewModel;
import com.ledger.jz.setting.bx.BxActivity;
import com.ledger.jz.setting.cycle.vm.CycleViewModel;
import com.ledger.jz.setting.cycle.x;
import com.ledger.jz.setting.export.ExportFragment;
import com.ledger.jz.setting.SettingF1;
import com.ledger.jz.setting.i0;
import com.ledger.jz.setting.member.MemberIconActivity;
import com.ledger.jz.setting.u0;
import com.ledger.jz.setting.v0;
import com.ledger.jz.widget.CommonSettingSwitch;
import io.objectbox.Property;
import io.objectbox.query.Query;
import io.objectbox.query.QueryBuilder;
import java.util.List;
import kotlin.reflect.w;

/* JADX INFO: loaded from: classes3.dex */
public final class g implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1275a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f1276b;

    public /* synthetic */ g(int i10, Object obj) {
        this.f1275a = i10;
        this.f1276b = obj;
    }

    /* JADX DEBUG: Class process forced to load method for inline: com.ledger.jz.chart.ChartFragment.e(com.ledger.jz.chart.ChartFragment):void */
    /* JADX DEBUG: Class process forced to load method for inline: com.ledger.jz.main.MainActivity.h(com.ledger.jz.main.MainActivity):com.ledger.jz.databinding.MainActivityBinding */
    /* JADX DEBUG: Class process forced to load method for inline: com.ledger.jz.setting.AppWidgetDataSettingActivity.h(com.ledger.jz.setting.AppWidgetDataSettingActivity):void */
    /* JADX DEBUG: Class process forced to load method for inline: com.ledger.jz.setting.FeatureSettingActivity.h(com.ledger.jz.setting.FeatureSettingActivity):com.ledger.jz.databinding.SettingFeatureActivityBinding */
    /* JADX DEBUG: Class process forced to load method for inline: com.ledger.jz.setting.SettingMoreActivity.h(com.ledger.jz.setting.SettingMoreActivity):com.ledger.jz.databinding.SettingMoreActivityBinding */
    /* JADX DEBUG: Class process forced to load method for inline: com.ledger.jz.setting.backup.BackupLoginActivity.i(com.ledger.jz.setting.backup.BackupLoginActivity):void */
    /* JADX DEBUG: Multi-variable search result rejected for r2v8, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public final void run() {
        String strO = null;
        switch (this.f1275a) {
            case 0:
                ((e) this.f1276b).c.showSummaryDialog();
                break;
            case 1:
                ((DetailCommonRemarkManageActivity) ((com.ledger.jz.book.a) this.f1276b).f1245b).addRemark();
                break;
            case 2:
                com.ledger.jz.main.b bVar = (com.ledger.jz.main.b) this.f1276b;
                if (bVar.f1964b.isPaused()) {
                    bVar.f1964b.mBinding.drawerLayout.closeDrawer(3, false);
                }
                break;
            case 3:
                HomeViewModel homeViewModel = (HomeViewModel) this.f1276b;
                homeViewModel.loadMonthData();
                homeViewModel.loadRecentList();
                homeViewModel.loadTodayData();
                homeViewModel.loadSmsData();
                homeViewModel.loadDraftData();
                homeViewModel.loadRecycleCount();
                homeViewModel.loadBudgetData();
                homeViewModel.mLoadData.postValue(null);
                break;
            case 4:
                ((AppWidgetDataSettingActivity) this.f1276b).handle();
                break;
            case 5:
                ((i0) this.f1276b).f2289b.mBinding.switchIncomeBig.setChecked(false);
                break;
            case 6:
                ((SwitchCompat) this.f1276b).setChecked(true);
                break;
            case 7:
                ((com.ledger.jz.setting.t0) this.f1276b).f2348b.showBaseCurrencyDialog();
                break;
            case 8:
                u0 u0Var = (u0) this.f1276b;
                if (!u0Var.f2392b.isFinishingOrDestroyed()) {
                    DayPickerDialog.showDialog(u0Var.f2392b.getActivity(), new h0(8));
                    break;
                }
                break;
            case 9:
                SettingChartActivity settingChartActivity = ((u0) this.f1276b).f2392b;
                if (!settingChartActivity.isFinishingOrDestroyed()) {
                    com.ledger.jz.widget.dialog.d.k(settingChartActivity.getActivity(), com.ledger.jz.R.array.week_arr, new v0(0));
                    break;
                }
                break;
            case 10:
                ((SettingMoreActivity) ((com.ledger.jz.detail.selector.h) this.f1276b).f1493b).mBinding.ckbScheme.setChecked(false);
                break;
            case 11:
                com.ledger.jz.core.state.d.f9456l = true;
                com.ledger.jz.core.state.d.A(Boolean.TRUE, "dynamic_theme");
                da.e.b().e(new com.ledger.jz.core.event.i());
                com.ledger.jz.detail.selector.h hVar = ((SettingF1) this.f1276b).f2276b;
                if (!((SettingThemeActivity) hVar.f1493b).isFinishingOrDestroyed()) {
                    ((SettingThemeActivity) hVar.f1493b).recreate();
                }
                break;
            case 12:
                ((com.ledger.jz.setting.auto.o) this.f1276b).f2052b.openAutoService();
                break;
            case 13:
                ((com.ledger.jz.setting.auto.o) this.f1276b).f2052b.openSms();
                break;
            case 14:
                ((g0) this.f1276b).f2034b.showAddDialog();
                break;
            case 15:
                j0 j0Var = (j0) this.f1276b;
                SmsActivity.showParseFailureDialog(j0Var.c, j0Var.f2044b.content);
                break;
            case 16:
                CommonSettingSwitch commonSettingSwitch = ((com.ledger.jz.setting.backup.a) this.f1276b).f2103b.mBinding.switchWebAuto;
                commonSettingSwitch.setChecked(!commonSettingSwitch.c.isChecked());
                break;
            case 17:
                BackupActivity backupActivity = ((com.ledger.jz.setting.backup.a) ((s) this.f1276b).f2063b).f2103b;
                w.t("QuickSyncManager", "open");
                backupActivity.showLoadingDialog(com.ledger.jz.R.string.loading);
                com.ledger.jz.core.util.g.f8650a.execute(new com.ledger.jz.setting.recycle.j(16, backupActivity));
                break;
            case 18:
                com.ledger.jz.setting.auto.accessibility.f fVar = (com.ledger.jz.setting.auto.accessibility.f) this.f1276b;
                com.ledger.jz.setting.backup.e eVar = (com.ledger.jz.setting.backup.e) fVar.c;
                if (eVar.f2109a.getXxActivity() != null) {
                    ((BackupFragmentViewModel) eVar.f2109a.getViewModel()).getManager().f(eVar.f2109a.getXxActivity(), (i4.a) fVar.f259b);
                }
                eVar.f2109a.dismiss();
                break;
            case 19:
                BackupLoginActivity backupLoginActivity = (BackupLoginActivity) ((g) this.f1276b).f1276b;
                backupLoginActivity.dismissLoadingDialog();
                backupLoginActivity.finishOnSuccess();
                break;
            case 20:
                new i4.e(BaseApplication.f1092a);
                if (!o1.a.o() && t0.c.o()) {
                    w.t("BackupManager", "loadSecretAndActive");
                    try {
                        String strR = c4.b.u().r("记账备份/我的密钥");
                        if (!TextUtils.isEmpty(strR)) {
                            c4.b.u().getClass();
                            strO = c4.b.o(strR);
                        } else {
                            strO = null;
                        }
                    } catch (Exception e2) {
                        e2.printStackTrace();
                    }
                    if (!TextUtils.isEmpty(strO)) {
                        w.t("BackupManager", "loadSecretAndActive start");
                        int iN = o1.a.n(strO, true, true);
                        if (iN == 0) {
                            o1.a.s(strO);
                        } else if (iN == 7) {
                            d3.b.a("secret_time_out");
                            com.ledger.jz.core.util.i.t(new com.ledger.jz.setting.h0(5, false));
                        }
                    }
                }
                com.ledger.jz.core.util.i.t(new g(19, this));
                break;
            case 21:
                BxActivity bxActivity = (BxActivity) this.f1276b;
                DetailCreateStarter.startToCreateNewBx(bxActivity.getActivity(), bxActivity.getBookId());
                break;
            case 22:
                String strC = d3.b.c("api_rate");
                if (TextUtils.isEmpty(strC)) {
                    strC = (com.ledger.jz.BuildConfig.LEGACY_SERVICE_BASE_URL + "/config/rate");
                }
                String strW;
                try {
                    strW = h4.b.w(strC);
                } catch (Throwable _t) {
                    throw new RuntimeException(_t);
                }
                com.ledger.jz.core.state.d.A(Long.valueOf(System.currentTimeMillis()), "currency_rate_data_update_time");
                boolean zIsEmpty = TextUtils.isEmpty(strW);
                com.ledger.jz.setting.currency.d dVar = (com.ledger.jz.setting.currency.d) this.f1276b;
                if (zIsEmpty) {
                    d3.b.b("rate_refresh", "value", "failed");
                    if (dVar != null) {
                        com.ledger.jz.core.util.i.t(new com.ledger.jz.setting.currency.b(this, 1));
                    }
                } else {
                    d3.b.b("rate_refresh", "value", "success");
                    com.ledger.jz.core.state.d.A(strW, "currency_rate_data");
                    com.ledger.jz.setting.currency.c.m(true);
                    if (dVar != null) {
                        com.ledger.jz.core.util.i.t(new com.ledger.jz.setting.currency.b(this, 0));
                    }
                }
                break;
            case 23:
                com.ledger.jz.setting.cycle.d dVar2 = (com.ledger.jz.setting.cycle.d) this.f1276b;
                dVar2.f2167b.f2174a.showPreExecuteDialog(dVar2.f2166a);
                break;
            case 24:
                ((x) this.f1276b).f2223b.save();
                break;
            case 25:
                QueryBuilder queryBuilderL = com.ledger.jz.core.db.h.n(CycleEntity.class).l();
                if (((CycleViewModel) this.f1276b).mAccountId > 0) {
                    Property<CycleEntity> property = CycleEntity_.cycleType;
                    queryBuilderL.equal(property, 1L);
                    queryBuilderL.or();
                    queryBuilderL.equal(property, 2L);
                    queryBuilderL.equal(CycleEntity_.accountId, ((CycleViewModel) this.f1276b).mAccountId);
                } else if (((CycleViewModel) this.f1276b).mBook != null) {
                    queryBuilderL.in(CycleEntity_.bookId, ((CycleViewModel) this.f1276b).mBook);
                }
                queryBuilderL.order(CycleEntity_.order, 1);
                Query queryD = queryBuilderL.build();
                List<CycleEntity> listR = queryD.find();
                queryD.close();
                int iQ = s5.a.q(1, -1);
                for (int i10 = 0; i10 < listR.size(); i10++) {
                    CycleEntity cycleEntity = listR.get(i10);
                    cycleEntity.j();
                    if (!cycleEntity.error) {
                        cycleEntity.m();
                    }
                    if (i10 >= iQ && !o1.a.f7875i && !cycleEntity.i()) {
                        cycleEntity.disable = true;
                    }
                }
                ((CycleViewModel) this.f1276b).filter(listR);
                break;
            case 26:
                ((ExportFragment) ((com.ledger.jz.book.a) this.f1276b).f1245b).onClickExport();
                break;
            case 27:
                h1.a.w(((MemberIconActivity) ((com.ledger.jz.book.a) this.f1276b).f1245b).getActivity(), false);
                break;
            case 28:
                ((com.ledger.jz.setting.recycle.a) this.f1276b).f2310b.showRollbackDialog();
                break;
            default:
                ((com.ledger.jz.setting.recycle.e) this.f1276b).f2316b.showRollbackDialog();
                break;
        }
    }
}
