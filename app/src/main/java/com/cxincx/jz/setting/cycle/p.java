package com.cxincx.jz.setting.cycle;

import com.cxincx.jz.setting.cycle.vm.FamilyCardViewModel;

/* JADX INFO: loaded from: classes3.dex */
public final class p implements l5.e, l5.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ o f2188a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [com.cxincx.jz.setting.cycle.o.onClick(android.view.View):void] */
    public /* synthetic */ p(o oVar) {
        this.f2188a = oVar;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r4v1, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public void a(boolean z4, boolean z7) {
        FamilyCardActivity familyCardActivity = this.f2188a.f2187b;
        ((FamilyCardViewModel) familyCardActivity.getViewModel()).setAmount(com.cxincx.jz.core.util.d.C(familyCardActivity.mBinding.tvAmount.getText()));
        familyCardActivity.updateTip();
    }
    public void c(String str) {
        this.f2188a.f2187b.mBinding.tvAmount.setText(str);
    }
}
