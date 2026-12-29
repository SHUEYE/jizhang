package com.cxincx.jz.startup;

import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.text.TextUtils;
import com.cxincx.jz.core.db.e;
import com.cxincx.jz.core.db.f;
import com.cxincx.jz.core.db.g;
import com.cxincx.jz.core.db.h;
import com.cxincx.base.activity.BaseApplication;
import com.cxincx.base.activity.BaseViewModel;
import com.cxincx.jz.account.AccountDetailActivity;
import com.cxincx.jz.base.XxActivity;
import com.cxincx.jz.entity.AccountBookEntity;
import com.cxincx.jz.entity.AppConfigEntity;
import com.cxincx.jz.entity.ConfigEntity;
import com.cxincx.jz.entity.CreditManageFeeEntity;
import com.cxincx.jz.main.budget.vm.BudgetViewModel;
import com.cxincx.jz.main.praise.PraiseModel;
import com.cxincx.jz.setting.backup.worker.WebBackupWorker;
import com.cxincx.jz.setting.currency.c;
import com.cxincx.jz.setting.export.vm.ExportViewModel;
import com.cxincx.jz.setting.export.vm.ImportViewModel;
import com.cxincx.jz.setting.push.worker.CreateWorker;
import com.cxincx.jz.setting.recycle.j;
import com.hjq.permissions.Permission;
import com.hjq.permissions.XXPermissions;
import com.umeng.analytics.pro.cl;
import com.cxincx.jz.core.util.DeviceUtil;
import java.io.File;
import kotlin.reflect.w;
import kotlin.text.m;
import com.cxincx.jz.core.util.i;
import t0.a;
import t0.b;
import com.cxincx.jz.core.state.d;

/* JADX INFO: loaded from: classes3.dex */
public class StartupActivity extends XxActivity<BaseViewModel> {
    public void handleUpgradeAfter(int i10) {
        PraiseModel praiseModel;
        w.E("reset worker");
        CreateWorker.putRequest();
        c.m(true);
        if (i10 < 143) {
            j7.c.a("handleUpgrade 143");
            if (d.s().a().id != 1) {
                w.K("create book 1");
                AccountBookEntity accountBookEntity = (AccountBookEntity) h.n(AccountBookEntity.class).d(1L);
                ConfigEntity configEntityS = d.s();
                configEntityS.defaultBook.setTarget(accountBookEntity);
                h.n(ConfigEntity.class).j(configEntityS);
            }
            ConfigEntity configEntityS2 = d.s();
            int iL = d.l("theme", 1);
            AccountBookEntity accountBookEntityA = configEntityS2.a();
            if (iL != accountBookEntityA.theme) {
                accountBookEntityA.theme = iL;
                h.n(AccountBookEntity.class).j(accountBookEntityA);
            }
            h.c();
        }
        if (i10 < 152) {
            h.I(new f());
        }
        if (i10 < 176) {
            h.I(new e(2));
        }
        if (i10 < 2000 && Build.VERSION.SDK_INT < 31) {
            AppConfigEntity.d(1, "auto_notify_style");
        }
        if (i10 < 2100) {
            h.I(new g());
        }
        if (i10 < 2130 && BudgetViewModel.hasOldBudgetData()) {
            d.A(Boolean.TRUE, "need_budget_update_tip");
        }
        if (i10 < 2140) {
            h.k();
        }
        if (i10 < 2300) {
            h.h();
            h.e();
        }
        if (i10 < 2360) {
            h.m();
        }
        if (i10 == 2400) {
            h.g();
        }
        if (i10 < 2410) {
            h.j();
        }
        if (i10 < 2440) {
            h.f();
        }
        if (i10 < 2480) {
            d.A(Boolean.FALSE, "show_pre_income_tip");
        }
        if (i10 < 2490) {
            if (d.b("show_praise", false)) {
                ConfigEntity configEntityS3 = d.s();
                configEntityS3.showPraise = true;
                h.n(ConfigEntity.class).j(configEntityS3);
            }
            h.l();
        }
        if (i10 < 3000) {
            h.i();
        }
        if (i10 < 3010) {
            h.d();
        }
        if (i10 < 3100) {
            i.i();
            i.g();
            i.j();
            i.h();
        }
        if (i10 < 3101) {
            d.s().hideBudgetItem = d.s().hideBudgetItem && d.s().hideBudget;
            h.n(ConfigEntity.class).j(d.s());
        }
        if (i10 < 3200) {
            WebBackupWorker.cancelRequest();
            d.A(Boolean.TRUE, "backup_upgrade_jgy");
        }
        if (i10 < 3300) {
            m.m();
        }
        if (i10 < 3304) {
            m.l();
        }
        if (i10 < 3305) {
            m.k();
        }
        if (i10 < 3400) {
            a.h();
            if (d.b("home_calender_tip", false)) {
                AppConfigEntity.d(Boolean.TRUE, "home_calender_tip");
            }
            if (d.b("tip_date_select_bottom_layout2", false)) {
                AppConfigEntity.d(Boolean.TRUE, "tip_date_select_bottom_layout2");
            }
            if (d.b("show_pre_income_tip", false)) {
                AppConfigEntity.d(Boolean.TRUE, "show_pre_income_tip");
            }
            if (d.b("show_account_rec_tip", false)) {
                AppConfigEntity.d(Boolean.TRUE, "show_account_rec_tip");
            }
            AppConfigEntity.d(Boolean.TRUE, "chart_click_tip");
        }
        if (i10 < 3502 && h.n(CreditManageFeeEntity.class).c(0L) > 0) {
            d.A(Boolean.TRUE, AccountDetailActivity.TIP);
        }
        if (i10 < 3550) {
            AppConfigEntity.d(1, "auto_notify_action");
        }
        if (i10 < 3600) {
            b.d();
        }
        if (i10 < 3690) {
            i.t(new j(23, this));
        }
        if (i10 < 4005) {
            com.cxincx.jz.core.db.c.b();
            com.cxincx.jz.core.db.c.a();
        }
        if (i10 >= 4011 || (praiseModel = (PraiseModel) com.cxincx.jz.utils.a.b(PraiseModel.class, d.q("praise_data", ""))) == null || !praiseModel.finish) {
            return;
        }
        AppConfigEntity.d(Boolean.TRUE, "praise_finish");
    }

    public void handleUpgradeBefore(int i10) {
        if (i10 == 5) {
            d.A(Boolean.TRUE, "fix_120_type");
        }
        if (i10 < 2370) {
            try {
                if (XXPermissions.isGranted(this, Permission.MANAGE_EXTERNAL_STORAGE)) {
                    StringBuilder sb = new StringBuilder();
                    File externalStorageDirectory = Environment.getExternalStorageDirectory();
                    sb.append(externalStorageDirectory == null ? "/sdcard" : externalStorageDirectory.getAbsolutePath());
                    String str = File.separator;
                    sb.append(str);
                    sb.append(BaseApplication.f1092a.getString(com.cxincx.jz.R.string.app_name));
                    String string = sb.toString();
                    if (com.cxincx.jz.core.state.l.s(string)) {
                        t2.a.a(new File(string), new File(ImportViewModel.getTemplateDir()), null);
                        com.cxincx.jz.core.state.l.b(string + str + "【注意】新版数据已迁移至Documents文件夹内，此文件夹可删除");
                    }
                    String str2 = string + str + "数据备份" + str + "主动备份";
                    if (com.cxincx.jz.core.state.l.s(str2)) {
                        t2.a.a(new File(str2), new File(h4.b.B(true, false)), null);
                    }
                    String str3 = string + str + "数据备份" + str + "自动备份";
                    if (com.cxincx.jz.core.state.l.s(str3)) {
                        t2.a.a(new File(str3), new File(h4.b.B(false, false)), null);
                    }
                    String str4 = string + str + "数据备份" + str + "账单图片";
                    if (com.cxincx.jz.core.state.l.s(str4)) {
                        t2.a.a(new File(str4), new File(h4.b.D()), null);
                    }
                    String str5 = string + str + "账单导出";
                    if (com.cxincx.jz.core.state.l.s(str5)) {
                        t2.a.a(new File(str5), new File(ExportViewModel.getExportDir()), null);
                    }
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void initConfigAsync() {
        int iIntValue;
        if (TextUtils.isEmpty((String) h1.a.q(BaseApplication.f1092a, "jz_app_config", "id", ""))) {
            String androidId = DeviceUtil.getAndroidId(BaseApplication.f1092a);
            if (TextUtils.isEmpty(androidId) || "0000000000000000".equals(androidId)) {
                w.K("android id is null, no put");
            } else {
                t0.d.o(androidId, "id");
                j7.c.a("put android id");
            }
        }
        int iC = com.bumptech.glide.c.c(BaseApplication.f1092a);
        if (BaseApplication.f1092a.getSharedPreferences("jz_app_config", 0).contains("install_time")) {
            iIntValue = ((Integer) h1.a.q(BaseApplication.f1092a, "jz_app_config", cl.f5028n, -1)).intValue();
            if (iIntValue == iC) {
                iIntValue = 0;
            } else {
                t0.d.o(Integer.valueOf(iC), cl.f5028n);
            }
        } else {
            try {
                try {
                t0.d.o(Long.valueOf(com.cxincx.jz.setting.cycle.m.m()), "install_time");
            } catch (Throwable _t) {
                throw new RuntimeException(_t);
            }
            } catch (Throwable _t) {
                throw new RuntimeException(_t);
            }
            j7.c.a("init install time");
            t0.d.o(Integer.valueOf(iC), cl.f5028n);
            iIntValue = -1;
        }
        j7.c.a("start type:" + iIntValue);
        if (iIntValue > 0) {
            handleUpgradeBefore(iIntValue);
        } else if (iIntValue == -1 && XXPermissions.isGranted(BaseApplication.f1092a, Permission.MANAGE_EXTERNAL_STORAGE)) {
            d.A(Boolean.TRUE, "auto_backup");
        }
        if (h.w()) {
            w.E("has init data");
            if (d.b("fix_120_type", false)) {
                h.f309a.runInTx(new e(0));
                d.A(Boolean.FALSE, "fix_120_type");
            }
        } else {
            h.f309a.runInTx(new e(1));
        }
        d.u();
        if (!BaseApplication.f1092a.getSharedPreferences("jz_config", 0).contains("praise_init_time")) {
            d.A(Long.valueOf(System.currentTimeMillis()), "praise_init_time");
            j7.c.a("PraiseHelper init time");
        }
        if (iIntValue > 0) {
            handleUpgradeAfter(iIntValue);
        }
    }

    /** Kept as a compatibility entry point; startup goes directly to the local ledger. */
    public void showPrivacyDialog() {
        startMainActivity();
    }
    public void initContentView() {
        setContentView(com.cxincx.jz.R.layout.startup_activity);
    }
    public void initView(BaseViewModel baseViewModel) {
        startMainActivity();
    }
    public BaseViewModel initViewModel(Bundle bundle) {
        return null;
    }
    public boolean onBackPressedCompat() {
        return true;
    }

    public void startMainActivity() {
        new com.cxincx.jz.setting.backup.i(1, this).f(new Void[0]);
    }
    public boolean useSystemActionBar() {
        return false;
    }
}
