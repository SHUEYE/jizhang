package com.ledger.jz.detail.selector;

import android.view.View;
import com.ledger.jz.entity.MemberEntity;
import com.ledger.jz.setting.member.vm.MemberManageViewModel;

/* JADX INFO: loaded from: classes3.dex */
public final class i implements View.OnClickListener {
    public MemberSelectDialog _outer() { return this.c._outer(); }

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MemberSelectDialog.ViewHolder f1494a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ MemberEntity f1495b;
    public final /* synthetic */ MemberSelectDialog.ItemAdapter c;

    public i(MemberSelectDialog.ItemAdapter itemAdapter, MemberSelectDialog.ViewHolder viewHolder, MemberEntity memberEntity) {
        this.c = itemAdapter;
        this.f1494a = viewHolder;
        this.f1495b = memberEntity;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v1, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public final void onClick(View view) {
        MemberSelectDialog.ItemAdapter itemAdapter = this.c;
        boolean zIsFromApp = ((MemberManageViewModel) this.c._outer().getViewModel()).isFromApp();
        MemberEntity memberEntity = this.f1495b;
        MemberSelectDialog.ViewHolder viewHolder = this.f1494a;
        if (zIsFromApp) {
            itemAdapter.editAmountInApp(viewHolder, memberEntity);
        } else {
            itemAdapter.editAmountInAuto(viewHolder, memberEntity);
        }
    }
}
