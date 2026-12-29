package com.ledger.jz.setting.recycle;

import android.view.View;
import com.ledger.jz.entity.AccountEntity;
import com.ledger.jz.setting.recycle.vm.RecycleForAccountViewModel;
import java.util.HashSet;

/* JADX INFO: loaded from: classes3.dex */
public final class c implements com.ledger.base.adapter.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ RecycleForAccountActivity f2312a;

    public c(RecycleForAccountActivity recycleForAccountActivity) {
        this.f2312a = recycleForAccountActivity;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r4v2, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r5v1, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public final void k(View view, int i10, Object obj, int i11) {
        AccountEntity accountEntity = (AccountEntity) obj;
        RecycleForAccountActivity recycleForAccountActivity = this.f2312a;
        HashSet<AccountEntity> value = ((RecycleForAccountViewModel) recycleForAccountActivity.getViewModel()).getSelectSet().getValue();
        if (value.contains(accountEntity)) {
            value.remove(accountEntity);
        } else {
            value.add(accountEntity);
        }
        ((RecycleForAccountViewModel) recycleForAccountActivity.getViewModel()).getSelectSet().setValue(value);
        recycleForAccountActivity.mAdapter.notifyItemChanged(i10);
    }
}
