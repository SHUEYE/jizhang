package com.ledger.jz.detail.selector;

import com.ledger.jz.entity.MemberEntity;
import com.ledger.jz.setting.member.vm.MemberManageViewModel;

/* JADX INFO: loaded from: classes3.dex */
public final class l implements l5.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ m f1499a;

    public l(m mVar) {
        this.f1499a = mVar;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r5v8, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public final void a(boolean z4, boolean z7) {
        m mVar = this.f1499a;
        MemberEntity memberEntity = mVar.f1501b;
        memberEntity.isCustomAmount = true;
        memberEntity.amount = com.ledger.jz.core.util.d.B(mVar.f1500a.binding.tvAmount.getText().toString());
        MemberSelectDialog.ItemAdapter itemAdapter = mVar.c;
        ((MemberManageViewModel) this.f1499a._outer().getViewModel()).updateMemberAmount();
        this.f1499a._outer().updateOnAmountChanged();
    }
}
