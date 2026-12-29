package com.ledger.jz.main.home;

import android.app.Activity;
import android.app.Dialog;
import android.content.DialogInterface;
import android.text.TextUtils;
import com.ledger.jz.detail.widget.m;
import com.ledger.jz.entity.AccountBookEntity;
import com.ledger.jz.entity.AccountEntity;
import com.ledger.jz.entity.ConfigEntity;
import com.ledger.jz.entity.CurrencyEntity;
import com.ledger.jz.entity.CycleEntity;
import com.ledger.jz.setting.DetailCreateSettingActivity;
import com.ledger.jz.setting.SettingBookActivity;
import com.ledger.jz.setting.auto.AutoSettingActivity;
import com.ledger.jz.setting.auto.AutoWidget;
import com.ledger.jz.setting.auto.q;
import com.ledger.jz.setting.auto.s;
import com.ledger.jz.setting.auto.w;
import com.ledger.jz.setting.b1;
import com.ledger.jz.setting.backup.BackupActivity;
import com.ledger.jz.setting.backup.BackupFragment;
import com.ledger.jz.setting.backup.BackupLoginActivity;
import com.ledger.jz.setting.backup.vm.BackupFragmentViewModel;
import com.ledger.jz.setting.base.BaseManageActivity;
import com.ledger.jz.setting.base.BaseManageViewModel;
import com.ledger.jz.setting.bx.BxActivity;
import com.ledger.jz.setting.bx.BxConfirmActivity;
import com.ledger.jz.setting.bx.vm.BxConfirmViewModel;
import com.ledger.jz.setting.cycle.CycleEditActivity;
import com.ledger.jz.setting.cycle.FamilyCardActivity;
import com.ledger.jz.setting.cycle.InstallmentCreateActivity;
import com.ledger.jz.setting.cycle.n;
import com.ledger.jz.setting.cycle.o;
import com.ledger.jz.setting.cycle.r;
import com.ledger.jz.setting.cycle.t;
import com.ledger.jz.setting.cycle.vm.FamilyCardViewModel;
import com.ledger.jz.setting.cycle.vm.InstallmentCreateViewModel;
import com.ledger.jz.setting.export.ExportFragment;
import com.ledger.jz.setting.export.vm.ExportViewModel;
import com.ledger.jz.setting.update.VersionModel;
import com.hjq.permissions.OnPermissionCallback;
import com.hjq.permissions.XXPermissions;
import com.hjq.toast.Toaster;
import java.util.Date;
import java.util.List;
import com.ledger.jz.core.state.l;

/* JADX INFO: loaded from: classes3.dex */
public final class f implements v2.a, i5.b, com.ledger.jz.detail.selector.base.b, v2.b, com.ledger.biometricprompt.fingerprint.b, OnPermissionCallback, m, com.ledger.jz.widget.dialog.b, com.ledger.base.adapter.f, l5.e, com.ledger.jz.widget.dialog.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1999a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f2000b;

    public /* synthetic */ f(int i10, Object obj) {
        this.f1999a = i10;
        this.f2000b = obj;
    }
    public void a() {
        com.ledger.jz.core.state.d.F = true;
        com.ledger.jz.core.state.d.A(Boolean.TRUE, "lock_finger");
        l.C();
        if (TextUtils.isEmpty(com.ledger.jz.core.state.d.n())) {
            com.ledger.jz.widget.dialog.d.g(((b1) this.f2000b).f2101b.f2011b.getActivity(), com.ledger.jz.R.string.lock_create_success_title, com.ledger.jz.R.string.setting_finger_success, com.ledger.jz.R.string.action_confirm, new com.ledger.jz.book.f(19, this));
        } else {
            Toaster.show(com.ledger.jz.R.string.lock_create_success_title);
        }
    }
    public void b(boolean z4) {
        AutoWidget autoWidget = ((w) this.f2000b).f2091b;
        autoWidget.vm.f6127b.isReimbursement = z4;
        autoWidget.updateIncludeText();
    }
    public void c(String str) {
        ((r) this.f2000b).c.mBinding.tvHandlingFee.setText(str);
    }
    public void d() {
        Toaster.show(com.ledger.jz.R.string.lock_finger_not_set);
        onCancel();
    }
    public void e(boolean z4, VersionModel versionModel) {
        if (z4) {
            com.ledger.jz.core.state.d.G(((com.ledger.jz.setting.a) this.f2000b).f2008b.getActivity(), versionModel, true);
        } else {
            Toaster.show(com.ledger.jz.R.string.setting_update_already_last);
        }
    }
    public void f(Dialog dialog, String str) {
        boolean z4 = false;
        Object obj = this.f2000b;
        switch (this.f1999a) {
            case 11:
                String strReplace = str.replace(" ", "");
                if (!TextUtils.isEmpty(strReplace)) {
                    if (!TextUtils.isEmpty(strReplace) && strReplace.length() <= 255) {
                        z4 = !strReplace.matches(".*[\\/:*?\"<>|].*");
                    }
                    if (!z4) {
                        Toaster.show(com.ledger.jz.R.string.setting_backup_device_name_error);
                    } else {
                        com.ledger.jz.core.state.d.A(strReplace, "backup_device_name");
                        ((com.ledger.jz.setting.backup.a) obj).f2103b.mBinding.tvDevice.setText(strReplace);
                    }
                }
                dialog.dismiss();
                break;
            case 19:
                int iD = com.ledger.jz.core.util.d.D(str);
                if (iD <= 0) {
                    Toaster.show(com.ledger.jz.R.string.cycle_end_custom_edit_tip);
                } else {
                    com.ledger.jz.setting.cycle.l lVar = (com.ledger.jz.setting.cycle.l) obj;
                    CycleEntity cycleEntity = lVar.f2182b;
                    cycleEntity.num = iD;
                    CycleEditActivity cycleEditActivity = lVar.c;
                    cycleEditActivity.mBinding.tvCustom.setText(cycleEditActivity.getString(com.ledger.jz.R.string.cycle_end_custom, Integer.valueOf(cycleEntity.num)));
                    dialog.dismiss();
                }
                break;
            case 20:
                int iD2 = com.ledger.jz.core.util.d.D(str);
                if (iD2 <= 0) {
                    Toaster.show(com.ledger.jz.R.string.cycle_end_count_edit_tip);
                } else {
                    com.ledger.jz.setting.cycle.l lVar2 = (com.ledger.jz.setting.cycle.l) obj;
                    lVar2.f2182b.executeCount = iD2;
                    lVar2.c.updateEndMode();
                    dialog.dismiss();
                }
                break;
            default:
                int iD3 = com.ledger.jz.core.util.d.D(str);
                r rVar = (r) obj;
                CycleEntity cycleEntity2 = rVar.f2191b;
                int i10 = cycleEntity2.executeCount;
                if (iD3 > i10) {
                    iD3 = i10;
                }
                cycleEntity2.addCount = iD3;
                InstallmentCreateActivity installmentCreateActivity = rVar.c;
                installmentCreateActivity.mBinding.tvAddCount.setText(installmentCreateActivity.getString(com.ledger.jz.R.string.cycle_installment_count_text, Integer.valueOf(iD3)));
                dialog.dismiss();
                break;
        }
    }
    public void g(Date date) {
        switch (this.f1999a) {
            case 26:
                com.ledger.jz.setting.export.c cVar = (com.ledger.jz.setting.export.c) this.f2000b;
                ExportViewModel exportViewModel = cVar.f2244b;
                exportViewModel.getStartDate().setTime(com.ledger.jz.setting.cycle.m.o(date));
                cVar.c.mBinding.tvStartDate.setText(o1.h.v(exportViewModel.getStartDate().getTimeInMillis()));
                break;
            default:
                com.ledger.jz.setting.export.c cVar2 = (com.ledger.jz.setting.export.c) this.f2000b;
                ExportViewModel exportViewModel2 = cVar2.f2244b;
                exportViewModel2.getEndDate().setTime(com.ledger.jz.setting.cycle.m.n(date));
                cVar2.c.mBinding.tvEndDate.setText(o1.h.v(exportViewModel2.getEndDate().getTimeInMillis()));
                break;
        }
    }
    public void h(boolean z4) {
        AutoWidget autoWidget = ((w) this.f2000b).f2091b;
        autoWidget.vm.f6127b.isNotInclude = z4;
        autoWidget.updateIncludeText();
        autoWidget.updateAmountTextColor();
        autoWidget.updateTypeText();
    }
    public void i(Object obj) {
        switch (this.f1999a) {
            case 3:
                if (!((Boolean) obj).booleanValue()) {
                    ((DetailCreateSettingActivity) this.f2000b).mBinding.layoutLocation.getSwitch().setChecked(false);
                } else {
                    com.ledger.jz.core.state.d.A(Boolean.TRUE, "location");
                }
                break;
            case 10:
                ((w) this.f2000b).f2091b.updateBorrowDateText();
                break;
            default:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                BackupLoginActivity backupLoginActivity = (BackupLoginActivity) this.f2000b;
                if (!zBooleanValue) {
                    backupLoginActivity.dismissLoadingDialog();
                } else {
                    backupLoginActivity.loadAliyunpanSecret();
                }
                break;
        }
    }

    /* JADX DEBUG: Class process forced to load method for inline: com.ledger.jz.setting.auto.AutoAccountSettingActivity.h(com.ledger.jz.setting.auto.AutoAccountSettingActivity):void */
    /* JADX DEBUG: Class process forced to load method for inline: com.ledger.jz.setting.bx.BxActivity.j(com.ledger.jz.setting.bx.BxActivity, long):void */
    /* JADX DEBUG: Multi-variable search result rejected for r0v2, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r5v10, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r6v12, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r6v14, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r6v8, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public void j(long j3, Object obj) {
        Object obj2 = this.f2000b;
        switch (this.f1999a) {
            case 2:
                ((DialogInterface.OnClickListener) ((com.ledger.jz.setting.auto.accessibility.f) obj2).f259b).onClick(null, (int) ((j3 + 100) * (-1)));
                break;
            case 6:
                AccountEntity accountEntity = (AccountEntity) obj;
                if (j3 != -1 && accountEntity != null) {
                    ConfigEntity configEntityS = com.ledger.jz.core.state.d.s();
                    configEntityS.defaultAccount.setTarget(accountEntity);
                    com.ledger.jz.core.db.h.n(ConfigEntity.class).j(configEntityS);
                    ((com.ledger.jz.setting.auto.a) obj2).f2013b.updateAccount();
                }
                break;
            case 16:
                AccountBookEntity accountBookEntity = (AccountBookEntity) obj;
                if (j3 != -1 && accountBookEntity != null) {
                    long j4 = accountBookEntity.id;
                    com.ledger.jz.setting.base.f fVar = (com.ledger.jz.setting.base.f) obj2;
                    long bookId = ((BaseManageViewModel) fVar.f2127b.getViewModel()).getBookId();
                    BaseManageActivity baseManageActivity = fVar.f2127b;
                    if (j4 != bookId) {
                        ((BaseManageViewModel) baseManageActivity.getViewModel()).copyAll(accountBookEntity.id);
                    } else {
                        Toaster.show((CharSequence) baseManageActivity.getString(com.ledger.jz.R.string.batch_migrate_tip_some_book, accountBookEntity.name));
                    }
                }
                break;
            case 17:
                BxActivity bxActivity = (BxActivity) ((com.ledger.jz.book.a) obj2).f1245b;
                bxActivity.mBookId = j3;
                bxActivity.mBinding.title.tvTitle.setText(((AccountBookEntity) obj).name);
                da.e eVarB = da.e.b();
                long j9 = bxActivity.mBookId;
                l4.a aVar = new l4.a();
                aVar.f7594a = j9;
                eVarB.e(aVar);
                break;
            case 18:
                AccountEntity accountEntity2 = (AccountEntity) obj;
                if (j3 != -1 && accountEntity2 != null) {
                    BxConfirmActivity bxConfirmActivity = (BxConfirmActivity) ((com.ledger.jz.book.a) obj2).f1245b;
                    ((BxConfirmViewModel) bxConfirmActivity.getViewModel()).setAccountEntity(accountEntity2);
                    bxConfirmActivity.mBinding.tvBxAccount.setText(accountEntity2.name);
                    bxConfirmActivity.updateCurrency();
                }
                break;
            case 22:
                FamilyCardActivity familyCardActivity = ((o) obj2).f2187b;
                ((FamilyCardViewModel) familyCardActivity.getViewModel()).setAccountEntity((AccountEntity) obj);
                familyCardActivity.updateDetail();
                familyCardActivity.updateTip();
                break;
            case 23:
                InstallmentCreateActivity installmentCreateActivity = ((t) obj2).f2194b;
                ((InstallmentCreateViewModel) installmentCreateActivity.getViewModel()).setAccountEntity((AccountEntity) obj);
                installmentCreateActivity.updateDetail();
                break;
            default:
                AccountBookEntity accountBookEntity2 = (AccountBookEntity) obj;
                com.ledger.jz.setting.export.c cVar = (com.ledger.jz.setting.export.c) obj2;
                cVar.f2244b.setAccountBookEntity(accountBookEntity2);
                ExportFragment exportFragment = cVar.c;
                if (accountBookEntity2 != null) {
                    exportFragment.mBinding.tvBook.setText(accountBookEntity2.name);
                } else {
                    exportFragment.mBinding.tvBook.setText(com.ledger.jz.R.string.chart_all_book);
                }
                break;
        }
    }
    public void k() {
        Toaster.show(com.ledger.jz.R.string.lock_finger_not_support);
        onCancel();
    }
    public void l(int i10, Object obj) {
        switch (this.f1999a) {
            case 0:
                ((a) this.f2000b).f1994b.mBinding.layoutPraise.hide();
                break;
            case 4:
                ((SettingBookActivity) this.f2000b).updateBaseCurrency((CurrencyEntity) obj);
                break;
            case 8:
                CurrencyEntity currencyEntity = (CurrencyEntity) obj;
                AutoWidget autoWidget = ((w) this.f2000b).f2091b;
                autoWidget.vm.f6127b.currency = (int) currencyEntity.id;
                autoWidget.mBinding.chips.f1621u.setText(currencyEntity.name);
                break;
            default:
                n nVar = (n) this.f2000b;
                FamilyCardViewModel familyCardViewModel = nVar.f2185b;
                CycleEntity cycleEntity = familyCardViewModel.getCycleEntity();
                CycleEntity cycleEntity2 = familyCardViewModel.getCycleEntity();
                long time = familyCardViewModel.getTime(((Integer) obj).intValue());
                cycleEntity2.startTime = time;
                cycleEntity.nextCreateTime = time;
                FamilyCardActivity familyCardActivity = nVar.c;
                familyCardActivity.updateDate();
                familyCardActivity.updateTip();
                break;
        }
    }
    public void m() {
    }
    public boolean n(int i10, int i11, Object obj) {
        i4.a aVar = (i4.a) obj;
        if ("我的密钥".equals(aVar.d)) {
            return false;
        }
        ((BackupFragment) this.f2000b).showDeleteDialog(aVar, i10);
        return true;
    }
    public void onCancel() {
        ((b1) this.f2000b).f2101b.f2011b.mBinding.switchFinger.setChecked(false);
    }
    public void onDenied(List list, boolean z4) {
        switch (this.f1999a) {
            case 7:
                if (!z4) {
                    Toaster.show(com.ledger.jz.R.string.sms_permission_request_failure);
                } else {
                    Toaster.show(com.ledger.jz.R.string.sms_permission_denied_never);
                    XXPermissions.startPermissionActivity((Activity) ((q) this.f2000b).f2059b.getActivity(), (List<String>) list);
                }
                break;
            case 12:
                if (!z4) {
                    Toaster.show(com.ledger.jz.R.string.permission_sd_request_failure);
                } else {
                    Toaster.show(com.ledger.jz.R.string.permission_sd_denied_never);
                    BackupActivity backupActivity = (BackupActivity) this.f2000b;
                    if (backupActivity.getActivity() != null) {
                        XXPermissions.startPermissionActivity((Activity) backupActivity.getActivity(), (List<String>) list);
                    }
                }
                break;
            case 14:
                if (!z4) {
                    Toaster.show(com.ledger.jz.R.string.permission_sd_request_failure);
                } else {
                    Toaster.show(com.ledger.jz.R.string.permission_sd_denied_never);
                    XXPermissions.startPermissionActivity((Activity) ((BackupFragment) ((s) this.f2000b).f2063b).getActivity(), (List<String>) list);
                }
                break;
            default:
                if (!z4) {
                    Toaster.show(com.ledger.jz.R.string.permission_sd_request_failure);
                } else {
                    Toaster.show(com.ledger.jz.R.string.permission_sd_denied_never);
                    ExportFragment exportFragment = (ExportFragment) this.f2000b;
                    if (exportFragment.getActivity() != null) {
                        XXPermissions.startPermissionActivity((Activity) exportFragment.getActivity(), (List<String>) list);
                    }
                }
                break;
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r7v9, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public void onGranted(List list, boolean z4) {
        switch (this.f1999a) {
            case 7:
                if (z4) {
                    AutoSettingActivity autoSettingActivity = ((q) this.f2000b).f2059b;
                    autoSettingActivity.mBinding.switchSms.setChecked(true);
                    if (f1.b.q()) {
                        com.ledger.jz.widget.dialog.d.g(autoSettingActivity.getActivity(), com.ledger.jz.R.string.permission_tip_title, com.ledger.jz.R.string.sms_permission_tip_miui, com.ledger.jz.R.string.auto_permission_overlay_go, new com.ledger.jz.setting.auto.accessibility.f(7, this, list, false));
                    }
                }
                break;
            case 12:
                if (z4) {
                    ((BackupActivity) this.f2000b).mBinding.switchLocalAuto.setChecked(true);
                }
                break;
            case 14:
                if (z4) {
                    s sVar = (s) this.f2000b;
                    ((BackupFragment) sVar.f2063b).showContentLoading();
                    ((BackupFragmentViewModel) ((BackupFragment) sVar.f2063b).getViewModel()).loadData();
                }
                break;
            default:
                if (z4) {
                    ((ExportFragment) this.f2000b).runExportData();
                }
                break;
        }
    }
}
