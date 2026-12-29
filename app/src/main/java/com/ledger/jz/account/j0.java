package com.ledger.jz.account;

import android.view.View;
import com.ledger.base.adapter.GroupRecyclerAdapter;
import com.ledger.jz.account.vm.AccountIconViewModel;

/* JADX INFO: loaded from: classes3.dex */
public final class j0 implements com.yanzhenjie.recyclerview.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AccountIconActivity f1163a;

    public j0(AccountIconActivity accountIconActivity) {
        this.f1163a = accountIconActivity;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r4v6, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r4v8, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public final void e(int i10, View view) {
        AccountIconActivity accountIconActivity = this.f1163a;
        if (accountIconActivity.mAdapter.getItemType(i10) != GroupRecyclerAdapter.ItemType.GROUP_TITLE) {
            com.ledger.base.adapter.j groupChildPosition = accountIconActivity.mAdapter.getGroupChildPosition(i10);
            com.ledger.jz.setting.type.h hVar = (com.ledger.jz.setting.type.h) accountIconActivity.mAdapter.getGroup(groupChildPosition.f1106a).f2380b.get(groupChildPosition.f1107b);
            if (!AccountIconViewModel.BUTTON_MORE.equals(hVar.f2377a)) {
                o1.a.w(accountIconActivity, 15, new a8.e(9, this, hVar), null, true);
            } else {
                ((AccountIconViewModel) accountIconActivity.getViewModel()).setLoadAllCustom(true);
                ((AccountIconViewModel) accountIconActivity.getViewModel()).loadData();
            }
        }
    }
}
