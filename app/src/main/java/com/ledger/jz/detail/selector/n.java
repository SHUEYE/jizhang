package com.ledger.jz.detail.selector;

import com.ledger.base.adapter.BaseObjectRecyclerViewAdapter;
import com.ledger.jz.detail.selector.base.BaseManageEntitySelectDialog;
import com.ledger.jz.entity.ShopEntity;
import com.ledger.jz.entity.ShopGroupEntity;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class n extends com.ledger.jz.base.adapter.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1502a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ShopSelectDialog f1503b;

    public /* synthetic */ n(ShopSelectDialog shopSelectDialog, int i10) {
        this.f1502a = i10;
        this.f1503b = shopSelectDialog;
    }
    public final BaseObjectRecyclerViewAdapter c() {
        switch (this.f1502a) {
            case 0:
                return ((BaseManageEntitySelectDialog) this.f1503b).mGroupAdapter;
            default:
                return ((BaseManageEntitySelectDialog) this.f1503b).mAdapter;
        }
    }
    public final void d(List list) {
        switch (this.f1502a) {
            case 0:
                com.ledger.jz.core.db.h.n(ShopGroupEntity.class).k(list);
                da.e.b().e(new com.ledger.jz.core.event.r());
                break;
            default:
                com.ledger.jz.core.db.h.n(ShopEntity.class).k(list);
                da.e.b().e(new com.ledger.jz.core.event.r());
                break;
        }
    }
    public void e(int i10, int i11) {
        switch (this.f1502a) {
            case 0:
                super.e(i10, i11);
                ShopSelectDialog shopSelectDialog = this.f1503b;
                int selectPosition = ((BaseManageEntitySelectDialog) shopSelectDialog).mGroupAdapter.getSelectPosition();
                if (selectPosition == i10) {
                    ((BaseManageEntitySelectDialog) shopSelectDialog).mGroupAdapter.setSelectPosition(i11);
                } else if (selectPosition == i11) {
                    ((BaseManageEntitySelectDialog) shopSelectDialog).mGroupAdapter.setSelectPosition(i10);
                }
                break;
            default:
                super.e(i10, i11);
                break;
        }
    }
}
