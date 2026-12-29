package com.ledger.jz.main.home;

import android.view.View;
import com.ledger.jz.detail.DetailCreateStarter;
import com.ledger.jz.detail.DetailListActivity;
import com.ledger.jz.entity.DetailEntity;

/* JADX INFO: loaded from: classes3.dex */
public final class d implements com.yanzhenjie.recyclerview.e, com.ledger.base.adapter.e, com.ledger.base.adapter.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ HomeFragment f1997a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [com.ledger.jz.main.home.HomeFragment.initView(android.view.View, com.ledger.jz.main.home.HomeViewModel):void, com.ledger.jz.main.home.HomeFragment.updateListView(java.util.List<com.ledger.jz.entity.DetailEntity>):void] */
    public /* synthetic */ d(HomeFragment homeFragment) {
        this.f1997a = homeFragment;
    }
    public void e(int i10, View view) {
        t3.c item;
        HomeFragment homeFragment = this.f1997a;
        if (homeFragment.mQuickEntryAdapter == null || (item = homeFragment.mQuickEntryAdapter.getItem(i10)) == null) {
            return;
        }
        item.g();
    }
    public void k(View view, int i10, Object obj, int i11) {
        DetailEntity detailEntity = (DetailEntity) obj;
        HomeFragment homeFragment = this.f1997a;
        if (i11 == 0) {
            DetailCreateStarter.startToEdit(homeFragment.getActivity(), detailEntity);
        } else {
            DetailListActivity.start(homeFragment.getActivity());
        }
    }
    public boolean n(int i10, int i11, Object obj) {
        DetailEntity detailEntity = (DetailEntity) obj;
        if (i11 != 0) {
            return false;
        }
        this.f1997a.showDeleteDialog(i10, detailEntity);
        return true;
    }
}
