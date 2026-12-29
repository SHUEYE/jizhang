package com.cxincx.jz.setting.recycle;

import android.view.View;
import com.cxincx.jz.entity.AccountBookEntity;
import com.cxincx.jz.setting.recycle.vm.RecycleForBookViewModel;
import java.util.HashSet;

/* JADX INFO: loaded from: classes3.dex */
public final class g implements com.cxincx.base.adapter.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ RecycleForBookActivity f2318a;

    public g(RecycleForBookActivity recycleForBookActivity) {
        this.f2318a = recycleForBookActivity;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r4v2, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r5v1, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public final void k(View view, int i10, Object obj, int i11) {
        AccountBookEntity accountBookEntity = (AccountBookEntity) obj;
        RecycleForBookActivity recycleForBookActivity = this.f2318a;
        HashSet<AccountBookEntity> value = ((RecycleForBookViewModel) recycleForBookActivity.getViewModel()).getSelectSet().getValue();
        if (value.contains(accountBookEntity)) {
            value.remove(accountBookEntity);
        } else {
            value.add(accountBookEntity);
        }
        ((RecycleForBookViewModel) recycleForBookActivity.getViewModel()).getSelectSet().setValue(value);
        recycleForBookActivity.mAdapter.notifyItemChanged(i10);
    }
}
