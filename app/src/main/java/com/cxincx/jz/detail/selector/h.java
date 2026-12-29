package com.cxincx.jz.detail.selector;

import android.content.Intent;
import android.widget.CompoundButton;
import com.cxincx.jz.entity.ConfigEntity;
import com.cxincx.jz.setting.HomeDataSettingActivity;
import com.cxincx.jz.setting.SettingMoreActivity;
import com.cxincx.jz.setting.SettingThemeActivity;
import com.cxincx.jz.setting.auto.AutoSettingActivity;
import com.cxincx.jz.setting.backup.BackupActivity;
import com.cxincx.jz.setting.bx.BxWaitFragment;
import com.cxincx.jz.setting.bx.vm.BxWaitViewModel;
import com.cxincx.jz.setting.cycle.InstallmentCreateActivity;
import com.cxincx.jz.setting.export.ImportDetailActivity;
import com.cxincx.jz.setting.export.vm.ImportDetailViewModel;
import com.cxincx.jz.setting.SettingF1;
import com.cxincx.jz.setting.member.vm.MemberManageViewModel;
import com.cxincx.jz.setting.recycle.RecycleForDetailActivity;
import com.cxincx.jz.setting.recycle.vm.RecycleForDetailViewModel;
import com.hjq.permissions.Permission;
import com.hjq.permissions.XXPermissions;

/* JADX INFO: loaded from: classes3.dex */
public final class h implements CompoundButton.OnCheckedChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1492a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f1493b;

    public /* synthetic */ h(int i10, Object obj) {
        this.f1492a = i10;
        this.f1493b = obj;
    }

    /* JADX DEBUG: Class process forced to load method for inline: com.cxincx.jz.setting.bx.BxWaitFragment.a(com.cxincx.jz.setting.bx.BxWaitFragment):com.cxincx.jz.detail.adapter.DetailSelectYearListAdapter */
    /* JADX DEBUG: Multi-variable search result rejected for r6v1, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r6v25, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r6v28, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r6v3, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r6v33, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r6v36, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r6v38, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r6v41, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public final void onCheckedChanged(CompoundButton compoundButton, boolean z4) {
        switch (this.f1492a) {
            case 0:
                MemberSelectDialog memberSelectDialog = (MemberSelectDialog) this.f1493b;
                if (z4) {
                    ((MemberManageViewModel) memberSelectDialog.getViewModel()).selectAllForAmount();
                } else {
                    ((MemberManageViewModel) memberSelectDialog.getViewModel()).selectNoneForAmount();
                }
                memberSelectDialog.updateOnAmountChanged();
                break;
            case 1:
                ((HomeDataSettingActivity) this.f1493b).mBinding.switchBudgetHideMore.setVisibility(z4 ? 0 : 8);
                com.cxincx.jz.core.state.d.s().hideBudgetItem = !z4;
                com.cxincx.jz.core.db.h.n(ConfigEntity.class).j(com.cxincx.jz.core.state.d.s());
                da.e.b().e(new com.cxincx.jz.core.event.q());
                break;
            case 2:
                if (!z4) {
                    com.cxincx.jz.core.state.d.A(Boolean.FALSE, "open_url_scheme");
                } else if (com.cxincx.jz.core.state.d.s().usc >= s5.a.r()) {
                    o1.a.w((SettingMoreActivity) this.f1493b, 47, new com.cxincx.jz.core.db.e(9), new com.cxincx.jz.chart.g(10, this), true);
                } else {
                    com.cxincx.jz.core.state.d.A(Boolean.TRUE, "open_url_scheme");
                }
                break;
            case 3:
                SettingThemeActivity settingThemeActivity = (SettingThemeActivity) this.f1493b;
                if (!z4) {
                    settingThemeActivity.mBinding.ckbTheme.postDelayed(new SettingF1(this, 2), 266L);
                } else {
                    o1.a.w(settingThemeActivity.getActivity(), 55, new SettingF1(this, 0), new SettingF1(this, 1), true);
                }
                break;
            case 4:
                com.cxincx.jz.core.state.d.E(z4);
                if (!z4) {
                    ((AutoSettingActivity) this.f1493b).sendBroadcast(new Intent((com.cxincx.jz.BuildConfig.APPLICATION_ID + ".auto.action.CLOSE")));
                }
                break;
            case 5:
                if (!z4) {
                    com.cxincx.jz.core.state.d.A(Boolean.FALSE, "auto_backup");
                } else {
                    BackupActivity backupActivity = (BackupActivity) this.f1493b;
                    if (!XXPermissions.isGranted(backupActivity.getActivity(), Permission.MANAGE_EXTERNAL_STORAGE)) {
                        backupActivity.mBinding.switchLocalAuto.setChecked(false);
                        com.cxincx.jz.widget.dialog.d.g(backupActivity.getActivity(), com.cxincx.jz.R.string.permission_tip_title, com.cxincx.jz.R.string.setting_backup_permission_tip, com.cxincx.jz.R.string.tip_confirm, new com.cxincx.jz.setting.auto.s(2, this));
                    } else {
                        d3.b.a("backup_auto");
                        com.cxincx.jz.core.state.d.A(Boolean.TRUE, "auto_backup");
                    }
                }
                break;
            case 6:
                BxWaitFragment bxWaitFragment = (BxWaitFragment) this.f1493b;
                if (z4) {
                    ((BxWaitViewModel) bxWaitFragment.getViewModel()).selectAll();
                } else {
                    ((BxWaitViewModel) bxWaitFragment.getViewModel()).selectNone();
                }
                if (bxWaitFragment.mAdapter != null) {
                    bxWaitFragment.mAdapter.notifyDataSetChanged();
                }
                break;
            case 7:
                ((InstallmentCreateActivity) this.f1493b).mBinding.switchInclude.setVisibility(z4 ? 0 : 8);
                break;
            case 8:
                ImportDetailActivity importDetailActivity = (ImportDetailActivity) this.f1493b;
                if (z4) {
                    ((ImportDetailViewModel) importDetailActivity.getViewModel()).selectAll();
                } else {
                    ((ImportDetailViewModel) importDetailActivity.getViewModel()).selectNone();
                }
                if (importDetailActivity.mAdapter != null) {
                    importDetailActivity.mAdapter.notifyDataSetChanged();
                }
                break;
            default:
                RecycleForDetailActivity recycleForDetailActivity = (RecycleForDetailActivity) this.f1493b;
                if (z4) {
                    ((RecycleForDetailViewModel) recycleForDetailActivity.getViewModel()).selectAll();
                } else {
                    ((RecycleForDetailViewModel) recycleForDetailActivity.getViewModel()).selectNone();
                }
                if (recycleForDetailActivity.mAdapter != null) {
                    recycleForDetailActivity.mAdapter.notifyDataSetChanged();
                }
                break;
        }
    }
}
