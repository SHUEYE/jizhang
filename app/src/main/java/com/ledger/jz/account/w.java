package com.ledger.jz.account;

import android.app.Activity;
import android.content.DialogInterface;
import com.ledger.jz.account.vm.AccountDetailCheckViewModel;
import com.ledger.jz.setting.cycle.CycleEditActivity;
import com.ledger.jz.setting.cycle.FamilyCardActivity;
import com.ledger.jz.setting.cycle.InstallmentCreateActivity;
import com.ledger.jz.setting.cycle.vm.CycleEditViewModel;
import com.ledger.jz.setting.cycle.vm.FamilyCardViewModel;
import com.ledger.jz.setting.cycle.vm.InstallmentCreateViewModel;
import com.hjq.permissions.Permission;
import com.hjq.permissions.XXPermissions;

/* JADX INFO: loaded from: classes3.dex */
public final class w implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1234a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f1235b;
    public final /* synthetic */ Activity c;

    public /* synthetic */ w(Activity activity, boolean z4, int i10) {
        this.f1234a = i10;
        this.c = activity;
        this.f1235b = z4;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r2v4, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r3v10, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r3v2, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r3v6, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public final void onClick(DialogInterface dialogInterface, int i10) {
        switch (this.f1234a) {
            case 0:
                ((AccountDetailCheckViewModel) ((AccountDetailCheckActivity) this.c).getViewModel()).updateAll(this.f1235b);
                break;
            case 1:
                CycleEditActivity cycleEditActivity = (CycleEditActivity) this.c;
                com.ledger.jz.core.db.m.f(((CycleEditViewModel) cycleEditActivity.getViewModel()).getCycleEntity(), this.f1235b);
                cycleEditActivity.setResult(-1);
                cycleEditActivity.finish();
                break;
            case 2:
                FamilyCardActivity familyCardActivity = (FamilyCardActivity) this.c;
                com.ledger.jz.core.db.m.f(((FamilyCardViewModel) familyCardActivity.getViewModel()).getCycleEntity(), this.f1235b);
                familyCardActivity.setResult(-1);
                familyCardActivity.finish();
                break;
            case 3:
                InstallmentCreateActivity installmentCreateActivity = (InstallmentCreateActivity) this.c;
                com.ledger.jz.core.db.m.f(((InstallmentCreateViewModel) installmentCreateActivity.getViewModel()).getCycleEntity(), this.f1235b);
                installmentCreateActivity.setResult(-1);
                installmentCreateActivity.finish();
                break;
            default:
                XXPermissions.with(this.c).permission(Permission.MANAGE_EXTERNAL_STORAGE).request(new com.ledger.jz.widget.g(3, this));
                break;
        }
    }
}
