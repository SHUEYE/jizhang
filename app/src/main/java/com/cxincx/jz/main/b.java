// Modified for the free edition: billing flows removed; bookkeeping and backup retained.
package com.cxincx.jz.main;

import android.app.Activity;
import android.content.Intent;
import android.view.MenuItem;
import com.cxincx.base.activity.BaseApplication;
import com.cxincx.jz.detail.PreActivity;
import com.cxincx.jz.setting.HelpActivity;
import com.cxincx.jz.setting.SettingHomeActivity;
import com.cxincx.jz.setting.auto.AutoSettingActivity;
import com.cxincx.jz.setting.backup.BackupActivity;
import com.cxincx.jz.setting.bx.BxActivity;
import com.cxincx.jz.setting.cycle.CycleActivity;
import com.cxincx.jz.setting.export.ExportImportHomeActivity;
import com.cxincx.jz.setting.recycle.RecycleTypeActivity;
import com.cxincx.jz.setting.update.VersionModel;
import com.cxincx.jz.about.FreeEditionActivity;
import com.google.android.material.navigation.NavigationBarView;
import com.hjq.permissions.OnPermissionCallback;
import com.hjq.permissions.XXPermissions;
import com.hjq.toast.Toaster;
import java.util.List;
import kotlin.reflect.w;
import com.cxincx.jz.core.state.d;

/* JADX INFO: loaded from: classes3.dex */
public final class b implements OnPermissionCallback, NavigationBarView.OnItemSelectedListener, NavigationBarView.OnItemReselectedListener, com.google.android.material.navigation.NavigationView.OnNavigationItemSelectedListener, i5.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1963a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ MainActivity f1964b;

    public /* synthetic */ b(MainActivity mainActivity, int i10) {
        this.f1963a = i10;
        this.f1964b = mainActivity;
    }
    public boolean onNavigationItemSelected(MenuItem menuItem) {
        if (this.f1963a == 1) {
            int itemId = menuItem.getItemId();
            MainActivity mainActivity = this.f1964b;
            if (itemId == com.cxincx.jz.R.id.navigation_theme_store) {
                mainActivity.mBinding.drawerLayout.closeDrawer(android.view.Gravity.START, false);
                mainActivity.startActivity(new Intent(mainActivity, com.cxincx.jz.ui.ThemeStoreActivity.class));
            } else if (itemId == com.cxincx.jz.R.id.navigation_recycle) {
                mainActivity.startActivity(new Intent(mainActivity.getActivity(), (Class<?>) RecycleTypeActivity.class));
            } else if (itemId == com.cxincx.jz.R.id.navigation_setting) {
                mainActivity.startActivity(new Intent(mainActivity.getActivity(), (Class<?>) SettingHomeActivity.class));
            } else if (itemId == com.cxincx.jz.R.id.navigation_backup) {
                mainActivity.startActivity(new Intent(mainActivity.getActivity(), (Class<?>) BackupActivity.class));
            } else if (itemId == com.cxincx.jz.R.id.navigation_export) {
                mainActivity.startActivity(new Intent(mainActivity.getActivity(), (Class<?>) ExportImportHomeActivity.class));
            } else if (itemId == com.cxincx.jz.R.id.navigation_feedback) {
                HelpActivity.start(mainActivity.getActivity());
            } else if (itemId == com.cxincx.jz.R.id.navigation_vip) {
                mainActivity.startActivity(new Intent(mainActivity.getActivity(), (Class<?>) FreeEditionActivity.class));
            } else if (itemId == com.cxincx.jz.R.id.navigation_auto) {
                mainActivity.startActivity(new Intent(mainActivity.getActivity(), (Class<?>) AutoSettingActivity.class));
            } else if (itemId == com.cxincx.jz.R.id.navigation_cycle) {
                mainActivity.startActivity(new Intent(mainActivity.getActivity(), (Class<?>) CycleActivity.class));
            } else if (itemId == com.cxincx.jz.R.id.navigation_bx) {
                mainActivity.startActivity(new Intent(mainActivity.getActivity(), (Class<?>) BxActivity.class));
            } else if (itemId == com.cxincx.jz.R.id.navigation_pre) {
                mainActivity.startActivity(new Intent(mainActivity.getActivity(), (Class<?>) PreActivity.class));
            } else if (itemId == com.cxincx.jz.R.id.navigation_home) {
                mainActivity.mBinding.drawerLayout.closeDrawer(3, true);
                return true;
            }
            mainActivity.mBinding.drawerLayout.postDelayed(new com.cxincx.jz.chart.g(2, this), 1000L);
            return true;
        }
        a(menuItem);
        return true;
    }
    public void onNavigationItemReselected(MenuItem menuItem) {
        a(menuItem);
    }
    public void a(MenuItem menuItem) {
        int i10;
        int i11;
        int i12;
        switch (this.f1963a) {
            case 2:
                if (menuItem.getItemId() == com.cxincx.jz.R.id.navigation_home) {
                    i10 = 1;
                } else {
                    i10 = menuItem.getItemId() == com.cxincx.jz.R.id.navigation_account ? 0 : 2;
                }
                this.f1964b.mBinding.viewpager.setCurrentItem(i10, false);
                break;
            case 3:
                if (menuItem.getItemId() == com.cxincx.jz.R.id.navigation_home) {
                    i11 = 0;
                } else {
                    i11 = menuItem.getItemId() == com.cxincx.jz.R.id.navigation_account ? 2 : 1;
                }
                this.f1964b.mBinding.viewpager.setCurrentItem(i11, false);
                break;
            default:
                if (menuItem.getItemId() == com.cxincx.jz.R.id.navigation_home) {
                    i12 = 0;
                } else {
                    i12 = menuItem.getItemId() == com.cxincx.jz.R.id.navigation_account ? 1 : 2;
                }
                this.f1964b.mBinding.viewpager.setCurrentItem(i12, false);
                break;
        }
    }
    public void e(boolean z4, VersionModel versionModel) {
        if (!z4 || versionModel.getVersionCode() <= ((Integer) h1.a.q(BaseApplication.f1092a, "jz_config", "update_ignore", -1)).intValue()) {
            return;
        }
        w.E("exist new version! " + versionModel.getVersionName());
        MainActivity mainActivity = this.f1964b;
        if (mainActivity.mUpdateDialog == null || !mainActivity.mUpdateDialog.isShowing()) {
            mainActivity.mUpdateDialog = d.G(mainActivity, versionModel, false);
        }
    }
    public void onDenied(List list, boolean z4) {
        if (!z4) {
            Toaster.show(com.cxincx.jz.R.string.permission_notification_request_failure);
        } else {
            Toaster.show(com.cxincx.jz.R.string.permission_notification_denied_never);
            XXPermissions.startPermissionActivity((Activity) this.f1964b.getActivity(), (List<String>) list);
        }
    }
    public void onGranted(List list, boolean z4) {
    }
}
