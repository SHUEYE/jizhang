package com.ledger.jz.chart;

import android.content.Intent;
import com.ledger.jz.chart.vm.ChartListViewModel;
import com.ledger.jz.detail.selector.AccountSelectDialog;
import com.ledger.jz.detail.selector.MemberSelectDialog;
import com.ledger.jz.detail.selector.TagSelectDialog;
import com.ledger.jz.detail.selector.base.BaseManageEntitySelectDialog;
import com.ledger.jz.entity.AppConfigEntity;
import com.ledger.jz.main.budget.BudgetFragment;
import com.ledger.jz.main.budget.vm.BudgetViewModel;
import com.ledger.jz.setting.AutoNotifySettingActivity;
import com.ledger.jz.setting.cycle.CycleActivity;
import com.ledger.jz.setting.cycle.vm.CycleViewModel;
import com.ledger.jz.setting.member.vm.MemberManageViewModel;
import com.ledger.jz.setting.tag.vm.TagManageViewModel;
import com.google.android.material.button.MaterialButtonToggleGroup;

/* JADX INFO: loaded from: classes3.dex */
public final class l implements com.google.android.material.button.MaterialButtonToggleGroup.OnButtonCheckedListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1284a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f1285b;

    public /* synthetic */ l(int i10, Object obj) {
        this.f1284a = i10;
        this.f1285b = obj;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v1, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r4v27, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r4v29, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r4v31, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r4v33, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r4v35, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r4v45, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r4v47, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r4v49, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r5v15, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r5v3, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r6v1, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public final void onButtonChecked(MaterialButtonToggleGroup materialButtonToggleGroup, int i10, boolean z4) {
        switch (this.f1284a) {
            case 0:
                if (z4) {
                    ChartListActivity chartListActivity = (ChartListActivity) this.f1285b;
                    ((ChartListViewModel) chartListActivity.getViewModel()).setBalanceLineShowSpeedingIncome(i10 == com.ledger.jz.R.id.btn_speeding_income);
                    chartListActivity.updateLineChar(((ChartListViewModel) chartListActivity.getViewModel()).getLiveData().getValue());
                }
                break;
            case 1:
                if (z4) {
                    int i11 = com.ledger.jz.R.id.rb_many;
                    AccountSelectDialog accountSelectDialog = (AccountSelectDialog) this.f1285b;
                    if (i10 != i11) {
                        accountSelectDialog.mBinding.layoutMulti.setVisibility(8);
                    } else {
                        accountSelectDialog.mBinding.layoutMulti.setVisibility(0);
                    }
                }
                break;
            case 2:
                if (z4) {
                    boolean z7 = i10 == com.ledger.jz.R.id.rb_single;
                    MemberSelectDialog memberSelectDialog = (MemberSelectDialog) this.f1285b;
                    ((MemberManageViewModel) memberSelectDialog.getViewModel()).setSingleMode(z7);
                    if (z7) {
                        memberSelectDialog.mBinding.layoutButton.setVisibility(8);
                    } else {
                        memberSelectDialog.mBinding.layoutButton.setVisibility(0);
                    }
                    if (((BaseManageEntitySelectDialog) memberSelectDialog).mAdapter != null) {
                        ((BaseManageEntitySelectDialog) memberSelectDialog).mAdapter.notifyDataSetChanged();
                    }
                }
                break;
            case 3:
                if (z4) {
                    ((TagManageViewModel) ((TagSelectDialog) this.f1285b).getViewModel()).setSingleMode(i10 == com.ledger.jz.R.id.rb_single);
                }
                break;
            case 4:
                if (z4) {
                    int i12 = com.ledger.jz.R.id.btn_month;
                    BudgetFragment budgetFragment = (BudgetFragment) this.f1285b;
                    if (i10 == i12) {
                        ((BudgetViewModel) budgetFragment.getViewModel()).setDateType(0);
                    } else if (i10 == com.ledger.jz.R.id.btn_year) {
                        ((BudgetViewModel) budgetFragment.getViewModel()).setDateType(1);
                    } else if (i10 == com.ledger.jz.R.id.btn_week) {
                        ((BudgetViewModel) budgetFragment.getViewModel()).setDateType(2);
                    } else if (i10 != com.ledger.jz.R.id.btn_custom) {
                        ((BudgetViewModel) budgetFragment.getViewModel()).setDateType(-2);
                    } else {
                        ((BudgetViewModel) budgetFragment.getViewModel()).setDateType(-1);
                    }
                }
                break;
            case 5:
                if (z4) {
                    int i13 = i10 == com.ledger.jz.R.id.rb_system ? 0 : 1;
                    AppConfigEntity.d(Integer.valueOf(i13), "auto_notify_style");
                    AutoNotifySettingActivity autoNotifySettingActivity = (AutoNotifySettingActivity) this.f1285b;
                    autoNotifySettingActivity.mBinding.layoutSwitchContent.setVisibility(i13 == 0 ? 0 : 8);
                    autoNotifySettingActivity.mBinding.layoutSwitchLogo.setVisibility(i13 != 0 ? 0 : 8);
                    autoNotifySettingActivity.mBinding.layoutAction.setVisibility(i13 == 0 ? 8 : 0);
                    autoNotifySettingActivity.mBinding.tvTip.setVisibility(i13 != 0 ? 8 : 0);
                    autoNotifySettingActivity.sendBroadcast(new Intent((com.ledger.jz.BuildConfig.APPLICATION_ID + ".auto.action.UPDATE")));
                }
                break;
            default:
                if (z4) {
                    int i14 = com.ledger.jz.R.id.btn_all;
                    CycleActivity cycleActivity = (CycleActivity) this.f1285b;
                    if (i10 == i14) {
                        ((CycleViewModel) cycleActivity.getViewModel()).setFilterType(-1);
                    } else if (i10 == com.ledger.jz.R.id.btn_cycle) {
                        ((CycleViewModel) cycleActivity.getViewModel()).setFilterType(0);
                    } else if (i10 == com.ledger.jz.R.id.btn_installment) {
                        ((CycleViewModel) cycleActivity.getViewModel()).setFilterType(1);
                    }
                }
                break;
        }
    }
}
