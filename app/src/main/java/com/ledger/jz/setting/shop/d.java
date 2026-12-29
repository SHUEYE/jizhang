package com.ledger.jz.setting.shop;

import com.ledger.jz.core.db.h;
import com.ledger.base.adapter.BaseObjectRecyclerViewAdapter;
import com.ledger.jz.entity.ShopEntity;
import com.ledger.jz.entity.ShopGroupEntity;
import com.ledger.jz.setting.base.BaseManageActivity;
import java.util.List;
import com.ledger.jz.core.event.r;

/* JADX INFO: loaded from: classes3.dex */
public final class d extends com.ledger.jz.base.adapter.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2339a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ShopManageActivity f2340b;

    public /* synthetic */ d(ShopManageActivity shopManageActivity, int i10) {
        this.f2339a = i10;
        this.f2340b = shopManageActivity;
    }
    public final BaseObjectRecyclerViewAdapter c() {
        switch (this.f2339a) {
            case 0:
                return ((BaseManageActivity) this.f2340b).mGroupAdapter;
            default:
                return ((BaseManageActivity) this.f2340b).mAdapter;
        }
    }
    public final void d(List list) {
        switch (this.f2339a) {
            case 0:
                h.n(ShopGroupEntity.class).k(list);
                da.e.b().e(new r());
                break;
            default:
                h.n(ShopEntity.class).k(list);
                da.e.b().e(new r());
                break;
        }
    }
    public void e(int i10, int i11) {
        switch (this.f2339a) {
            case 0:
                super.e(i10, i11);
                ShopManageActivity shopManageActivity = this.f2340b;
                int selectPosition = ((BaseManageActivity) shopManageActivity).mGroupAdapter.getSelectPosition();
                if (selectPosition == i10) {
                    ((BaseManageActivity) shopManageActivity).mGroupAdapter.setSelectPosition(i11);
                } else if (selectPosition == i11) {
                    ((BaseManageActivity) shopManageActivity).mGroupAdapter.setSelectPosition(i10);
                }
                break;
            default:
                super.e(i10, i11);
                break;
        }
    }
}
