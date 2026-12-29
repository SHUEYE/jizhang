package com.ledger.jz.detail;

import android.content.DialogInterface;
import com.ledger.jz.detail.vm.DetailCreateFragmentViewModel;
import com.ledger.jz.detail.vm.DetailTemplateCreateViewModel;
import com.ledger.jz.entity.ItemTypeEntity;
import com.ledger.jz.entity.TemplateEntity;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class z implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1684a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f1685b;
    public final /* synthetic */ Object c;

    public /* synthetic */ z(int i10, Object obj, Object obj2) {
        this.f1684a = i10;
        this.c = obj;
        this.f1685b = obj2;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r4v7, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r5v11, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public final void onClick(DialogInterface dialogInterface, int i10) {
        switch (this.f1684a) {
            case 0:
                ((DetailCreateFragmentViewModel) ((b0) ((x) this.c).f1675b).d.getViewModel()).removeType((ItemTypeEntity) this.f1685b);
                break;
            case 1:
                com.ledger.jz.core.db.h.n(TemplateEntity.class).p((TemplateEntity) this.f1685b);
                da.e.b().e(new k3.d());
                ((DetailTemplateCreateActivity) this.c).finish();
                break;
            default:
                p1 p1Var = (p1) this.c;
                TemplateEntity templateEntity = p1Var.f1409b;
                templateEntity.itemType.setTarget((ItemTypeEntity) ((List) this.f1685b).get(i10));
                DetailTemplateCreateActivity detailTemplateCreateActivity = p1Var.c;
                detailTemplateCreateActivity.mBinding.layoutItemType.setText(templateEntity.itemType.getTarget() != null ? templateEntity.itemType.getTarget().name : "");
                if (templateEntity.detailType == 3) {
                    ((DetailTemplateCreateViewModel) detailTemplateCreateActivity.getViewModel()).initAccount();
                    detailTemplateCreateActivity.updateInterestText();
                    detailTemplateCreateActivity.mBinding.tvAccountFrom.setText(templateEntity.account.getTarget() != null ? templateEntity.account.getTarget().name : "");
                    detailTemplateCreateActivity.mBinding.tvAccountTo.setText(templateEntity.account2.getTarget() != null ? templateEntity.account2.getTarget().name : "");
                }
                break;
        }
    }
}
