// Modified for the free edition: billing flows removed; bookkeeping and backup retained.
package com.cxincx.jz.setting.auto;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.webkit.SslErrorHandler;
import androidx.exifinterface.media.ExifInterface;
import com.cxincx.jz.detail.selector.base.BaseSelectDialog;
import com.cxincx.jz.entity.AppConfigEntity;
import com.cxincx.jz.entity.ConfigEntity;
import com.cxincx.jz.entity.CycleEntity;
import com.cxincx.jz.setting.backup.BackupActivity;
import com.cxincx.jz.setting.backup.BackupFragment;
import com.cxincx.jz.setting.backup.BackupLoginActivity;
import com.cxincx.jz.setting.backup.vm.BackupViewModel;
import com.cxincx.jz.setting.base.BaseManageViewModel;
import com.cxincx.jz.setting.currency.CurrencyEditActivity;
import com.cxincx.jz.setting.currency.vm.CurrencyEditViewModel;
import com.cxincx.jz.setting.cycle.FamilyCardActivity;
import com.cxincx.jz.setting.cycle.vm.FamilyCardViewModel;
import com.cxincx.jz.setting.cycle.vm.InstallmentDetailViewModel;
import com.cxincx.jz.setting.export.ExportFragment;
import com.cxincx.jz.setting.export.ImportAccountActivity;
import com.cxincx.jz.setting.export.ImportFragment;
import com.cxincx.jz.setting.export.vm.ExportViewModel;
import com.cxincx.jz.setting.shop.ShopEditActivity;
import com.cxincx.jz.setting.shop.vm.ShopEditViewModel;
import com.cxincx.jz.setting.type.TypeManageActivity;
import com.cxincx.jz.setting.update.VersionModel;
import com.cxincx.jz.about.FreeEditionActivity;

import com.hjq.permissions.Permission;
import com.hjq.permissions.XXPermissions;
import com.hjq.toast.Toaster;

/* JADX INFO: loaded from: classes3.dex */
public final class s implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2062a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f2063b;

    public /* synthetic */ s(int i10, Object obj) {
        this.f2062a = i10;
        this.f2063b = obj;
    }

    /* JADX DEBUG: Class process forced to load method for inline: com.cxincx.jz.setting.backup.BackupActivity.j(com.cxincx.jz.setting.backup.BackupActivity):void */
    /* JADX DEBUG: Class process forced to load method for inline: com.cxincx.jz.setting.cycle.CycleEditActivity.n(com.cxincx.jz.setting.cycle.CycleEditActivity):void */
    /* JADX DEBUG: Class process forced to load method for inline: com.cxincx.jz.setting.cycle.FamilyCardActivity.m(com.cxincx.jz.setting.cycle.FamilyCardActivity):void */
    /* JADX DEBUG: Class process forced to load method for inline: com.cxincx.jz.about.FreeEditionActivity.m(com.cxincx.jz.about.FreeEditionActivity):void */
    /* JADX DEBUG: Multi-variable search result rejected for r0v8, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r10v11, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r10v26, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r10v40, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r10v51, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r10v57, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r9v39, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public final void onClick(DialogInterface dialogInterface, int i10) {
        int i11 = 3;
        int i12 = 7;
        int i13 = 1;
        switch (this.f2062a) {
            case 0:
                com.cxincx.jz.core.state.d.U = i10;
                AppConfigEntity.d(Integer.valueOf(i10), "auto_shop_mode");
                o oVar = (o) this.f2063b;
                oVar.f2052b.mBinding.layoutShop.setText(oVar.f2052b.getResources().getStringArray(com.cxincx.jz.R.array.auto_tag)[com.cxincx.jz.core.state.d.U]);
                break;
            case 1:
                BaseSelectDialog.showStartActivityTip(((AutoWidget) this.f2063b).mContext, new com.cxincx.jz.main.budget.b(i10, i13, this));
                break;
            case 2:
                ((BackupActivity) ((com.cxincx.jz.detail.selector.h) this.f2063b).f1493b).openLocalAutoBackup();
                break;
            case 3:
                if (i10 == 5) {
                    com.cxincx.jz.core.state.d.s().notAutoBackupManage = true;
                } else {
                    com.cxincx.jz.core.state.d.s().notAutoBackupManage = false;
                    AppConfigEntity.d(Integer.valueOf((i10 + 1) * 10), "backup_max_count");
                }
                com.cxincx.jz.core.db.h.n(ConfigEntity.class).j(com.cxincx.jz.core.state.d.s());
                ((com.cxincx.jz.setting.backup.a) this.f2063b).f2103b.updateMaxCount();
                break;
            case 4:
                com.cxincx.jz.setting.backup.a aVar = (com.cxincx.jz.setting.backup.a) this.f2063b;
                if (i10 != 1) {
                    com.cxincx.jz.setting.backup.backend.c.k(null).d(aVar.f2103b);
                } else {
                    com.cxincx.jz.setting.backup.backend.c cVarK = com.cxincx.jz.setting.backup.backend.c.k(((BackupViewModel) aVar.f2103b.getViewModel()).getSyncConfig().f());
                    if (!cVarK.o()) {
                        aVar.f2103b.startActivity(new Intent(aVar.f2103b.getActivity(), (Class<?>) BackupLoginActivity.class));
                        Toaster.show(com.cxincx.jz.R.string.backup_web_no_login);
                    } else {
                        cVarK.d(aVar.f2103b);
                    }
                }
                break;
            case 5:
                BackupActivity backupActivity = ((com.cxincx.jz.setting.backup.a) this.f2063b).f2103b;
                if (!((BackupViewModel) backupActivity.getViewModel()).isLoginWeb()) {
                    Toaster.show(com.cxincx.jz.R.string.backup_web_no_login);
                    backupActivity.startActivity(new Intent(backupActivity.getActivity(), (Class<?>) BackupLoginActivity.class));
                } else {
                    o1.a.w(backupActivity.getActivity(), 5, new com.cxincx.jz.chart.g(17, this), null, true);
                }
                break;
            case 6:
                com.cxincx.jz.setting.backup.a aVar2 = (com.cxincx.jz.setting.backup.a) this.f2063b;
                int i14 = Integer.parseInt(aVar2.f2103b.getResources().getStringArray(com.cxincx.jz.R.array.setting_backup_hour)[i10]);
                com.cxincx.jz.core.state.d.A(Integer.valueOf(i14), "backup_hour");
                BackupActivity backupActivity2 = aVar2.f2103b;
                backupActivity2.mBinding.tvHour.setText(backupActivity2.getString(com.cxincx.jz.R.string.setting_backup_time_value, Integer.valueOf(i14)));
                break;
            case 7:
                XXPermissions.with((BackupFragment) this.f2063b).permission(Permission.MANAGE_EXTERNAL_STORAGE).request(new com.cxincx.jz.main.home.f(14, this));
                break;
            case 8:
                ((BaseManageViewModel) ((com.cxincx.jz.setting.base.f) this.f2063b).f2127b.getViewModel()).deleteAll();
                break;
            case 9:
                CurrencyEditActivity currencyEditActivity = (CurrencyEditActivity) this.f2063b;
                ((CurrencyEditViewModel) currencyEditActivity.getViewModel()).delete();
                currencyEditActivity.setResult(-1);
                currencyEditActivity.finish();
                break;
            case 10:
                com.cxincx.jz.core.util.g.a(new com.cxincx.jz.core.db.k((CycleEntity) this.f2063b, i11));
                break;
            case 11:
                com.cxincx.jz.setting.cycle.l lVar = (com.cxincx.jz.setting.cycle.l) this.f2063b;
                CycleEntity cycleEntity = lVar.f2182b;
                if (i10 == 5) {
                    i10 = 6;
                } else if (i10 == 6) {
                    i10 = 7;
                } else if (i10 == 7) {
                    i10 = 5;
                }
                cycleEntity.type = i10;
                lVar.c.updateCycleType();
                break;
            case 12:
                com.cxincx.jz.setting.cycle.l lVar2 = (com.cxincx.jz.setting.cycle.l) this.f2063b;
                lVar2.f2182b.endMode = i10;
                lVar2.c.updateEndMode();
                break;
            case 13:
                com.cxincx.jz.setting.cycle.n nVar = (com.cxincx.jz.setting.cycle.n) this.f2063b;
                FamilyCardActivity familyCardActivity = nVar.c;
                FamilyCardViewModel familyCardViewModel = nVar.f2185b;
                if (i10 == 1) {
                    familyCardViewModel.getCycleEntity().type = 0;
                    CycleEntity cycleEntity2 = familyCardViewModel.getCycleEntity();
                    CycleEntity cycleEntity3 = familyCardViewModel.getCycleEntity();
                    long timeEveryDay = familyCardViewModel.getTimeEveryDay();
                    cycleEntity3.startTime = timeEveryDay;
                    cycleEntity2.nextCreateTime = timeEveryDay;
                } else {
                    familyCardViewModel.getCycleEntity().type = 2;
                    CycleEntity cycleEntity4 = familyCardViewModel.getCycleEntity();
                    CycleEntity cycleEntity5 = familyCardViewModel.getCycleEntity();
                    long time = familyCardViewModel.getTime(1);
                    cycleEntity5.startTime = time;
                    cycleEntity4.nextCreateTime = time;
                    familyCardActivity.updateDate();
                }
                familyCardActivity.updateType();
                familyCardActivity.updateTip();
                break;
            case 14:
                com.cxincx.jz.setting.cycle.x xVar = (com.cxincx.jz.setting.cycle.x) this.f2063b;
                ((InstallmentDetailViewModel) xVar.f2223b.getViewModel()).repay();
                Toaster.show(com.cxincx.jz.R.string.cycle_installment_repay_success);
                xVar.f2223b.finish();
                break;
            case 15:
                ((ExportFragment) this.f2063b).requestPermission();
                break;
            case 16:
                ImportFragment importFragment = ((com.cxincx.jz.setting.export.o) this.f2063b).f2263b;
                if (i10 == 0) {
                    importFragment.selectFile(80);
                } else if (i10 == 1) {
                    importFragment.selectFile(81);
                } else if (i10 == 2) {
                    importFragment.selectFile(3);
                } else if (i10 == 3) {
                    importFragment.selectFile(4);
                } else if (i10 == 4) {
                    importFragment.selectFile(82);
                }
                break;
            case 17:
                ((com.cxincx.jz.setting.export.o) this.f2063b).f2263b.requestPermission(true);
                break;
            case 18:
                ((ImportFragment) this.f2063b).requestPermission(false);
                break;
            case 19:
                c5.a aVar3 = (c5.a) this.f2063b;
                ExportViewModel.shareFile(((ImportFragment) aVar3.f335f).getXxActivity(), (String) aVar3.f334e, "application/vnd.ms-excel");
                break;
            case 20:
                com.cxincx.jz.detail.base.d dVar = (com.cxincx.jz.detail.base.d) this.f2063b;
                ((ImportFragment) dVar.g).startActivity(new Intent(((ImportFragment) dVar.g).getActivity(), (Class<?>) ImportAccountActivity.class));
                break;
            case 21:
                ShopEditActivity shopEditActivity = ((com.cxincx.jz.setting.shop.a) this.f2063b).f2334b;
                if (i10 != 0) {
                    h1.a.w(shopEditActivity.getActivity(), false);
                } else {
                    ((ShopEditViewModel) shopEditActivity.getViewModel()).getEntity().icon = null;
                    shopEditActivity.updateIcon();
                }
                break;
            case 22:
                ((TypeManageActivity) this.f2063b).showLoadingDialog(com.cxincx.jz.R.string.doing);
                new com.cxincx.jz.book.d(i12, this).f(new Void[0]);
                break;
            
            
            case 25:
                ((SslErrorHandler) ((c1.a) this.f2063b).c).cancel();
                break;
            case 26:
                com.cxincx.jz.utils.a.d((Context) ((c1.a) this.f2063b).f290b, true);
                break;
            case 27:
                com.cxincx.jz.core.state.d.A(Integer.valueOf(((VersionModel) this.f2063b).getVersionCode()), "update_ignore");
                break;
            default:
                ((com.cxincx.jz.main.home.f) this.f2063b).i(Boolean.FALSE);
                break;
        }
    }
}
