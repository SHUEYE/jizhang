// Modified for source publication: local configuration and missing-configuration handling.
package com.ledger.jz.main;

import android.annotation.SuppressLint;
import android.content.DialogInterface;
import android.content.IntentFilter;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.ledger.jz.core.db.h;
import com.bumptech.glide.c;
import com.ledger.base.activity.BaseApplication;
import com.ledger.base.view.SimpleOnPageChangeListener;
import com.ledger.jz.account.AccountFragment;
import com.ledger.jz.base.XxActivity;
import com.ledger.jz.chart.ChartFragment;
import com.ledger.jz.databinding.MainActivityBinding;
import com.ledger.jz.entity.AppConfigEntity;
import com.ledger.jz.entity.ConfigEntity;
import com.ledger.jz.main.home.HomeFragment;
import com.ledger.jz.main.operation.OperationModel;
import com.ledger.jz.main.vm.MainViewModel;
import com.ledger.jz.setting.auto.AutoSettingActivity;
import com.ledger.jz.setting.backup.worker.BackupService;
import com.ledger.jz.setting.cycle.m;
import com.ledger.jz.setting.lock.LockActivity;
import com.ledger.jz.utils.SystemTimeBroadcastReceiver;
import com.ledger.jz.widget.appwidget.AppWidget;

import com.ledger.jz.z.vm.VipSecretModel;
import com.google.android.material.dialog.MaterialAlertDialogBuilder;
import com.hjq.permissions.Permission;
import com.hjq.permissions.XXPermissions;
import com.ogaclejapan.smarttablayout.utils.v4.FragmentPagerItemAdapter;
import com.ogaclejapan.smarttablayout.utils.v4.FragmentPagerItems;


import com.umeng.commonsdk.statistics.common.DeviceConfig;
import da.e;
import da.k;
import kotlin.reflect.w;
import org.greenrobot.eventbus.ThreadMode;
import com.ledger.jz.core.event.i;
import com.ledger.jz.core.event.o;
import com.ledger.jz.core.util.g;
import com.ledger.jz.core.state.d;

/* JADX INFO: loaded from: classes3.dex */
public class MainActivity extends XxActivity<MainViewModel> {
    public static final String INIT_FROM_THEME_CHANGED = "FROM_THEME_CHANGED";
    public static final String KEY_CURRENT_POSITION = "CURRENT_POSITION";
    public MainActivityBinding mBinding;
    public MenuItem mLastMenu;
    public AlertDialog mQuickSyncDialog;
    public SystemTimeBroadcastReceiver mSystemTimeBroadcastReceiver;
    public AlertDialog mTimeVerifyDialog;
    public AlertDialog mUpdateDialog;
    public MenuItem mVipMenu;
    
    public TextView tvUseDay;

    public void checkUpdate() {
        d.B(new b(this, 5));
    }

    public void registerSystemTimeBroadcastReceiver() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.TIME_TICK");
        intentFilter.addAction("android.intent.action.TIMEZONE_CHANGED");
        intentFilter.addAction("android.intent.action.TIME_SET");
        SystemTimeBroadcastReceiver systemTimeBroadcastReceiver = new SystemTimeBroadcastReceiver();
        this.mSystemTimeBroadcastReceiver = systemTimeBroadcastReceiver;
        com.bumptech.glide.d.j(this, systemTimeBroadcastReceiver, intentFilter);
    }

    public void requestNotification() {
        if (!f1.b.s(33) || XXPermissions.isGranted(this, Permission.POST_NOTIFICATIONS) || d.b("request_notification", false)) {
            return;
        }
        d.A(Boolean.TRUE, "request_notification");
        XXPermissions.with(getActivity()).permission(Permission.POST_NOTIFICATIONS).request(new b(this, 0));
    }

    public void showFontScaleTip() {
        if (d.b("font_scale_need_tip", false)) {
            d.A(Boolean.FALSE, "font_scale_need_tip");
            MaterialAlertDialogBuilder materialAlertDialogBuilderA = com.ledger.jz.widget.dialog.d.a(this);
            materialAlertDialogBuilderA.setTitle((CharSequence) "调整字体大小");
            materialAlertDialogBuilderA.setMessage((CharSequence) "应用内默认使用标准字体大小，您可在【主页侧边栏 - 设置 - 主题与显示 - 字体大小】中自由调整。");
            materialAlertDialogBuilderA.setPositiveButton((CharSequence) "立即调整", (DialogInterface.OnClickListener) new a(this, 1));
            materialAlertDialogBuilderA.setNegativeButton((CharSequence) "暂不调整", (DialogInterface.OnClickListener) null);
            materialAlertDialogBuilderA.setCancelable(false);
            materialAlertDialogBuilderA.show();
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r0v3, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r1v4, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r1v8, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public void updateTab() {
        FragmentPagerItems fragmentPagerItems;
        int i10Temp = 1;
        if (((MainViewModel) getViewModel()).getBottomBarStyle() == 2) {
            this.mBinding.bottomNavView.inflateMenu(com.ledger.jz.R.menu.main_bottom_nav_menu2);
            this.mBinding.bottomNavView.setOnItemSelectedListener(new b(this, 2));
            i7.b bVarWith = FragmentPagerItems.with(this);
            bVarWith.b(AccountFragment.class, com.ledger.jz.R.string.menu_account);
            bVarWith.b(HomeFragment.class, com.ledger.jz.R.string.menu_home);
            bVarWith.b(ChartFragment.class, com.ledger.jz.R.string.menu_chart);
            fragmentPagerItems = bVarWith.f6501a;
        } else {
            if (((MainViewModel) getViewModel()).getBottomBarStyle() == 1) {
                this.mBinding.bottomNavView.inflateMenu(com.ledger.jz.R.menu.main_bottom_nav_menu1);
                this.mBinding.bottomNavView.setOnItemSelectedListener(new b(this, 3));
                i7.b bVarWith2 = FragmentPagerItems.with(this);
                bVarWith2.b(HomeFragment.class, com.ledger.jz.R.string.menu_home);
                bVarWith2.b(ChartFragment.class, com.ledger.jz.R.string.menu_chart);
                bVarWith2.b(AccountFragment.class, com.ledger.jz.R.string.menu_account);
                fragmentPagerItems = bVarWith2.f6501a;
            } else {
                this.mBinding.bottomNavView.inflateMenu(com.ledger.jz.R.menu.main_bottom_nav_menu);
                this.mBinding.bottomNavView.setOnItemSelectedListener(new b(this, 4));
                i7.b bVarWith3 = FragmentPagerItems.with(this);
                bVarWith3.b(HomeFragment.class, com.ledger.jz.R.string.menu_home);
                bVarWith3.b(AccountFragment.class, com.ledger.jz.R.string.menu_account);
                bVarWith3.b(ChartFragment.class, com.ledger.jz.R.string.menu_chart);
                fragmentPagerItems = bVarWith3.f6501a;
            }
            i10Temp = 0;
        }
        fragmentPagerItems.add(new i7.a("账单",com.ledger.jz.ui.UiBillsFragment.class.getName(),new android.os.Bundle()));
        this.mBinding.bottomNavView.getMenu().add(0,com.ledger.jz.R.id.ui_bills_tab,3,"账单");
        final int i10 = i10Temp;
        onEventHideTabChangedEvent(null);
        FragmentPagerItemAdapter fragmentPagerItemAdapter = new FragmentPagerItemAdapter(getSupportFragmentManager(), fragmentPagerItems);
        this.mBinding.viewpager.setOffscreenPageLimit(3);
        this.mBinding.viewpager.setAdapter(fragmentPagerItemAdapter);
        this.mLastMenu = this.mBinding.bottomNavView.getMenu().getItem(((MainViewModel) getViewModel()).getCurrentSelectId());
        this.mBinding.viewpager.addOnPageChangeListener(new SimpleOnPageChangeListener() { // from class: com.ledger.jz.main.MainActivity.8
            public void onPageSelected(int i11) {
                if (MainActivity.this.mLastMenu != null) {
                    MainActivity.this.mLastMenu.setChecked(false);
                } else {
                    MainActivity.this.mBinding.bottomNavView.getMenu().getItem(i10).setChecked(false);
                }
                MainActivity mainActivity = MainActivity.this;
                mainActivity.mLastMenu = mainActivity.mBinding.bottomNavView.getMenu().getItem(i11);
                MainActivity.this.mLastMenu.setChecked(true);
            }
        });
        this.mBinding.viewpager.setCurrentItem(((MainViewModel) getViewModel()).getCurrentSelectId());
    
        com.ledger.jz.ui.UiNavigation.configure(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateUseDay(long j3) {
        ConfigEntity configEntityS = d.s();
        if (configEntityS.firstStart == 0) {
            configEntityS.firstStart = j3;
            h.n(ConfigEntity.class).j(configEntityS);
        }
        int iMax = Math.max(1, (int) Math.ceil((j3 - configEntityS.firstStart) / 8.64E7f));
        configEntityS.useDayCache = iMax;
        this.tvUseDay.setText(getString(com.ledger.jz.R.string.user_use_day, Integer.valueOf(iMax)));
    }

    public void updateVipState() {
        if (this.mVipMenu != null) {
            if (o1.a.f7875i) {
                this.mVipMenu.setTitle("免费开源版");
                this.mVipMenu.setIcon(com.ledger.jz.R.drawable.ic_action_eco);
            } else {
                this.mVipMenu.setTitle("免费开源版");
                this.mVipMenu.setIcon(com.ledger.jz.R.drawable.ic_action_eco);
            }
        }
        if (this.mBinding != null && this.mBinding.leftNavView != null) {
            Menu menu = this.mBinding.leftNavView.getMenu();
            if (menu != null) {
                boolean showBackup = !AppConfigEntity.a("hide_drawer_backup", false);
                boolean showExport = !AppConfigEntity.a("hide_drawer_export", false);
                boolean showRecycle = !AppConfigEntity.a("hide_drawer_recycle", false);
                boolean showFeedback = !AppConfigEntity.a("hide_drawer_feedback", false);
                boolean showVip = !AppConfigEntity.a("hide_drawer_vip", false);

                MenuItem item = menu.findItem(com.ledger.jz.R.id.navigation_backup);
                if (item != null) {
                    item.setVisible(showBackup);
                }
                item = menu.findItem(com.ledger.jz.R.id.navigation_export);
                if (item != null) {
                    item.setVisible(showExport);
                }
                item = menu.findItem(com.ledger.jz.R.id.navigation_recycle);
                if (item != null) {
                    item.setVisible(showRecycle);
                }
                item = menu.findItem(com.ledger.jz.R.id.group_data);
                if (item != null) {
                    item.setVisible(showBackup || showExport || showRecycle);
                }
                item = menu.findItem(com.ledger.jz.R.id.navigation_feedback);
                if (item != null) {
                    item.setVisible(showFeedback);
                }
                item = menu.findItem(com.ledger.jz.R.id.navigation_vip);
                if (item != null) {
                    item.setVisible(showVip);
                }
                item = menu.findItem(com.ledger.jz.R.id.item_header);
                if (item != null) {
                    item.setVisible(showFeedback || showVip);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void verifyTime(Long l7) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (Math.abs(l7.longValue() - jCurrentTimeMillis) > 108000000) {
            AlertDialog alertDialog = this.mTimeVerifyDialog;
            if (alertDialog == null) {
                this.mTimeVerifyDialog = com.ledger.jz.widget.dialog.d.f(getActivity(), getString(com.ledger.jz.R.string.main_time_title), getString(com.ledger.jz.R.string.main_time_verify, o1.h.x(jCurrentTimeMillis)), getString(com.ledger.jz.R.string.go_setting), new a(this, 0));
            } else {
                if (alertDialog.isShowing()) {
                    return;
                }
                this.mTimeVerifyDialog.show();
            }
        }
    }
    private boolean isWifiConnected() {
        try {
            android.net.ConnectivityManager cm = (android.net.ConnectivityManager) BaseApplication.f1092a.getSystemService(android.content.Context.CONNECTIVITY_SERVICE);
            android.net.NetworkInfo info = cm != null ? cm.getActiveNetworkInfo() : null;
            return info != null && info.isConnected() && info.getType() == android.net.ConnectivityManager.TYPE_WIFI;
        } catch (Exception e) {
            return false;
        }
    }

    public void initContentView() {
        MainActivityBinding mainActivityBindingInflate = MainActivityBinding.inflate(getLayoutInflater());
        this.mBinding = mainActivityBindingInflate;
        setContentView(mainActivityBindingInflate.getRoot());
    }

    /* JADX DEBUG: Method merged with bridge method: initView(Lcom/ledger/base/activity/BaseViewModel;)V */
    public void initView(MainViewModel mainViewModel) {
        this.mBinding.btnUnlock.setOnClickListener(new com.ledger.jz.book.a(12, this));
        View headerView = this.mBinding.leftNavView.getHeaderView(0);
        this.tvUseDay = (TextView) headerView.findViewById(com.ledger.jz.R.id.tv_use_day);
        headerView.setPadding(headerView.getPaddingLeft(), u2.b.c(this), headerView.getPaddingRight(), headerView.getPaddingBottom());
        this.mBinding.leftNavView.setNavigationItemSelectedListener(new b(this, 1));
        this.mVipMenu = this.mBinding.leftNavView.getMenu().findItem(com.ledger.jz.R.id.navigation_vip);
        updateTab();
        showFontScaleTip();
    }

    /* JADX DEBUG: Method merged with bridge method: initViewModel(Landroid/os/Bundle;)Lcom/ledger/base/activity/BaseViewModel; */
    public MainViewModel initViewModel(Bundle bundle) {
        MainViewModel mainViewModel = (MainViewModel) new ViewModelProvider(this).get(MainViewModel.class);
        if (bundle != null) {
            mainViewModel.setCurrentSelectId(bundle.getInt(KEY_CURRENT_POSITION));
        }
        mainViewModel.getNetTimeLiveData().observe(this, new Observer<Long>() { // from class: com.ledger.jz.main.MainActivity.1
            /* JADX DEBUG: Method merged with bridge method: onChanged(Ljava/lang/Object;)V */
            public void onChanged(Long l7) {
                MainActivity.this.verifyTime(l7);
                MainActivity.this.updateUseDay(l7.longValue());
            }
        });
        return mainViewModel;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v6, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r0v8, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public boolean onBackPressedCompat() {
        if (this.mBinding.drawerLayout.isDrawerOpen(3)) {
            this.mBinding.drawerLayout.closeDrawer(3, true);
            return true;
        }
        if (notifyFragmentOnBackPressed()) {
            return true;
        }
        if(mBinding.viewpager.getCurrentItem()==3){mBinding.viewpager.setCurrentItem(com.ledger.jz.ui.UiNavigation.pageIndex(this,"home"),false);return true;}
        com.ledger.jz.core.state.l.f9476b = -1L;
        if (com.ledger.jz.core.state.l.t()) {
            this.mBinding.layoutLock.setVisibility(0);
        }
        ((MainViewModel) getViewModel()).setExitApp(true);
        ((MainViewModel) getViewModel()).setOpenAccessibilitySetting(false);
        c.k(this, d.f9460p);
        c.h(this);
        return true;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v4, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r0v6, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r0v8, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        com.ledger.jz.base.CrashLogHelper.showIfHasCrash(this);
        e.b().i(this);
        ;
        registerSystemTimeBroadcastReceiver();
        ((MainViewModel) getViewModel()).setupShortcuts(this);
        ((MainViewModel) getViewModel()).requestNetworkTime();
        if (bundle != null && bundle.getBoolean(INIT_FROM_THEME_CHANGED, false)) {
            com.ledger.jz.core.state.l.C();
            return;
        }
        boolean zOpenAccessibilitySetting = AutoSettingActivity.openAccessibilitySetting(this);
        ((MainViewModel) getViewModel()).setOpenAccessibilitySetting(zOpenAccessibilitySetting);
        com.ledger.jz.core.state.l.f9476b = -1L;
        if (zOpenAccessibilitySetting) {
            return;
        }
        requestNotification();
    
        String uiPage = getIntent().getStringExtra("UI_PREVIEW_PAGE");
        if (uiPage != null) this.mBinding.viewpager.post(() -> this.mBinding.viewpager.setCurrentItem(com.ledger.jz.ui.UiNavigation.pageIndex(this, uiPage), false));
    }
    @Override public void onNewIntent(android.content.Intent intent) {
        super.onNewIntent(intent); setIntent(intent);
        if(intent.getBooleanExtra("UI_OPEN_DRAWER",false)&&mBinding!=null){mBinding.drawerLayout.post(()->mBinding.drawerLayout.openDrawer(android.view.Gravity.START));intent.removeExtra("UI_OPEN_DRAWER");}
        String page = intent.getStringExtra("UI_PREVIEW_PAGE");
        if (page != null && mBinding != null) mBinding.viewpager.setCurrentItem(com.ledger.jz.ui.UiNavigation.pageIndex(this, page), false);
    }

    public void onDestroy() {
        super.onDestroy();
        e.b().k(this);
        SystemTimeBroadcastReceiver systemTimeBroadcastReceiver = this.mSystemTimeBroadcastReceiver;
        if (systemTimeBroadcastReceiver != null) {
            unregisterReceiver(systemTimeBroadcastReceiver);
        }
        AlertDialog alertDialog = this.mTimeVerifyDialog;
        if (alertDialog != null && alertDialog.isShowing()) {
            this.mTimeVerifyDialog.dismiss();
        }
        AlertDialog alertDialog2 = this.mUpdateDialog;
        if (alertDialog2 == null || !alertDialog2.isShowing()) {
            return;
        }
        this.mUpdateDialog.dismiss();
    }

    @k(threadMode = ThreadMode.MAIN)
    public void onEventAmountFontUpdated(com.ledger.jz.core.event.a aVar) {
        recreate();
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v1, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    @k(threadMode = ThreadMode.MAIN)
    public void onEventBackupImportCompleted(com.ledger.jz.core.event.b bVar) {
        ((MainViewModel) getViewModel()).requestNetworkTime();
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v1, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    @k(threadMode = ThreadMode.MAIN)
    public void onEventBottomBarStyleChanged(com.ledger.jz.core.event.d dVar) {
        if (dVar.f8394a != ((MainViewModel) getViewModel()).getBottomBarStyle()) {
            ((MainViewModel) getViewModel()).setBottomBarStyle(dVar.f8394a);
            recreate();
        }
    }

    @k(threadMode = ThreadMode.MAIN)
    public void onEventFontScaleUpdated(com.ledger.jz.core.event.k kVar) {
        recreate();
    }

    @k(threadMode = ThreadMode.MAIN)
    public void onEventHideTabChangedEvent(o oVar) {
        if (AppConfigEntity.a("hide_home_bottom_tab", false)) {
            this.mBinding.bottomNavView.setVisibility(8);
        } else {
            this.mBinding.bottomNavView.setVisibility(0);
        }
    
        if (this.mBinding.viewpager.getAdapter() != null) com.ledger.jz.ui.UiNavigation.configure(this);
    }

    @k(threadMode = ThreadMode.MAIN)
    public void onEventRemoteConfigUpdate(d3.a aVar) {
        if (isPaused()) {
            return;
        }
        checkUpdate();
    }

    @k(threadMode = ThreadMode.MAIN)
    public void onEventThemeChanged(i iVar) {
        recreate();
    }

    @k(threadMode = ThreadMode.MAIN)
    public void onEventUnLockSuccessEvent(w4.e eVar) {
        if (this.mBinding.layoutLock.getVisibility() == 0) {
            this.mBinding.layoutLock.setVisibility(8);
        }
    }

    @k(threadMode = ThreadMode.MAIN)
    public void onEventVipChanged(o5.b bVar) {
        updateVipState();
        if (!d.A) {
            AppWidget.c(false, false);
        }
        if (o1.a.f7875i) {
            com.ledger.jz.core.state.l.C();
            g.a(new com.ledger.jz.core.db.e(13));
        }
    }
    @SuppressLint({"MissingSuperCall"})
    public void onSaveInstanceState(@NonNull Bundle bundle) {
        bundle.putInt(KEY_CURRENT_POSITION, this.mBinding.viewpager.getCurrentItem());
        bundle.putBoolean(INIT_FROM_THEME_CHANGED, true);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v46, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r0v7, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public void onStart() {
        OperationModel operationModel;
        boolean z4;
        VipSecretModel vipSecretModelK;
        boolean z7 = false;
        super.onStart();
        String strV = o1.h.v(System.currentTimeMillis());
        if (strV.equals(m.f2183a)) {
            w.K("CycleExecutor runAsyncIfNeed skip");
        } else {
            m.f2183a = strV;
            g.a(new com.ledger.jz.core.db.e(13));
        }
        String strV2 = o1.h.v(System.currentTimeMillis());
        if (strV2.equals(c.f751a)) {
            w.K("BudgetCarryOverExecutor runAsyncIfNeed skip");
        } else {
            c.f751a = strV2;
            g.a(new com.ledger.jz.core.db.e(19));
        }
        this.mSystemTimeBroadcastReceiver.a();
        Object obj = null;
        if (((MainViewModel) getViewModel()).isExitApp()) {
            ((MainViewModel) getViewModel()).setExitApp(false);
            ;
            c.k(this, false);
            checkUpdate();
            AlertDialog alertDialog = this.mUpdateDialog;
            if (alertDialog == null || !alertDialog.isShowing()) {
                String strC = d3.b.c("op");
                if (!TextUtils.isEmpty(strC) && (operationModel = (OperationModel) com.ledger.jz.utils.a.b(OperationModel.class, strC)) != null) {
                    int i10 = operationModel.user;
                    if (i10 == 0) {
                        z4 = !o1.a.f7875i;
                    } else if (i10 == 1) {
                        z4 = o1.a.f7875i;
                    } else {
                        z4 = (i10 == 2 && o1.a.f7875i && ((vipSecretModelK = o1.a.k()) == null || vipSecretModelK.type != 8)) ? false : true;
                    }
                    if (z4) {
                        try {
                            z7 = System.currentTimeMillis() < Long.parseLong(operationModel.id);
                        } catch (Exception unused) {
                        }
                        if (z7) {
                            String strQ = d.q("show_operation", "");
                            if (TextUtils.isEmpty(strQ) || !strQ.equals(operationModel.id)) {
                                MaterialAlertDialogBuilder materialAlertDialogBuilder = new MaterialAlertDialogBuilder(this);
                                materialAlertDialogBuilder.setTitle((CharSequence) operationModel.title);
                                materialAlertDialogBuilder.setMessage((CharSequence) operationModel.msg);
                                materialAlertDialogBuilder.setPositiveButton((CharSequence) operationModel.btn, (DialogInterface.OnClickListener) new com.ledger.jz.setting.auto.accessibility.f(26, this, operationModel));
                                materialAlertDialogBuilder.setNegativeButton(com.ledger.jz.R.string.setting_update_btn_ignore, (DialogInterface.OnClickListener) null);
                                materialAlertDialogBuilder.setCancelable(false);
                                materialAlertDialogBuilder.show();
                                d3.b.b("show_operation", "value", operationModel.title);
                                d.A(operationModel.id, "show_operation");
                            }
                        }
                    }
                }
            }
            AppWidget.b();
        } else if (o1.a.f7875i && !o1.a.g) {
            ;
        }
        updateVipState();
        if (com.ledger.jz.core.state.l.t()) {
            if (this.mBinding.layoutLock.getVisibility() != 0) {
                this.mBinding.layoutLock.setVisibility(0);
            }
            LockActivity.start(getActivity(), false);
        }
        g.a(new com.ledger.jz.core.db.e(23));
        w.t("QuickSyncManager", "check");
        if (!c4.b.u().e(this)) {
            w.L("QuickSyncManager", "aliyunpan token invalid");
        } else if (!d.x()) {
            w.L("QuickSyncManager", "no open");
            BackupService.b(this, false);
        } else if (d.b("auto_backup_web_wifi", false) && !isWifiConnected()) {
            w.L("QuickSyncManager", "no wifi");
            BackupService.b(this, false);
        } else if (o1.a.f7871b) {
            w.L("QuickSyncManager", "is running, skip");
        } else {
            AlertDialog alertDialog2 = this.mQuickSyncDialog;
            if (alertDialog2 != null && alertDialog2.isShowing()) {
                w.L("QuickSyncManager", "dialog is showing, skip");
            } else if (isLoadingShowing()) {
                w.L("QuickSyncManager", "loading is showing, skip");
            } else {
                o1.a.f7871b = true;
                g.f8650a.execute(new com.ledger.jz.setting.recycle.j(15, this));
            }
        }
        w.z(this);
        if (d.O) {
            return;
        }
        if (Math.abs(System.currentTimeMillis() - d.o("currency_rate_data_update_time", 0L)) > 64800000) {
            j7.c.a("request currency rate");
            g.a(new com.ledger.jz.chart.g(22, obj));
        }
    }

    public void openDrawer() {
        updateVipState();
        this.mBinding.drawerLayout.openDrawer(3);
    }
    public boolean useSystemActionBar() {
        return false;
    }
}
