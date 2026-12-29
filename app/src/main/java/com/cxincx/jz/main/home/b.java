package com.cxincx.jz.main.home;

import android.view.View;
import com.cxincx.jz.entity.BudgetItemEntity;
import kotlin.collections.z;

/* JADX INFO: loaded from: classes3.dex */
public final class b implements com.yanzhenjie.recyclerview.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ HomeFragment f1995a;

    public b(HomeFragment homeFragment) {
        this.f1995a = homeFragment;
    }
    public final void e(int i10, View view) {
        HomeFragment homeFragment = this.f1995a;
        BudgetItemEntity item = homeFragment.mBudgetListAdapter.getItem(i10);
        if (item != null) {
            z.l(homeFragment.getXxActivity(), item);
        }
    }
}
