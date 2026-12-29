package com.ledger.jz.detail.selector;

import com.ledger.base.adapter.BaseObjectRecyclerViewAdapter;
import com.ledger.jz.detail.selector.base.BaseManageEntitySelectDialog;
import com.ledger.jz.entity.TagEntity;
import com.ledger.jz.entity.TagGroupEntity;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class p extends com.ledger.jz.base.adapter.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1506a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ TagSelectDialog f1507b;

    public /* synthetic */ p(TagSelectDialog tagSelectDialog, int i10) {
        this.f1506a = i10;
        this.f1507b = tagSelectDialog;
    }
    public final BaseObjectRecyclerViewAdapter c() {
        switch (this.f1506a) {
            case 0:
                return ((BaseManageEntitySelectDialog) this.f1507b).mGroupAdapter;
            default:
                return ((BaseManageEntitySelectDialog) this.f1507b).mAdapter;
        }
    }
    public final void d(List list) {
        switch (this.f1506a) {
            case 0:
                com.ledger.jz.core.db.h.n(TagGroupEntity.class).k(list);
                da.e.b().e(new com.ledger.jz.core.event.r());
                break;
            default:
                com.ledger.jz.core.db.h.n(TagEntity.class).k(list);
                da.e.b().e(new com.ledger.jz.core.event.r());
                break;
        }
    }
    public void e(int i10, int i11) {
        switch (this.f1506a) {
            case 0:
                super.e(i10, i11);
                TagSelectDialog tagSelectDialog = this.f1507b;
                int selectPosition = ((BaseManageEntitySelectDialog) tagSelectDialog).mGroupAdapter.getSelectPosition();
                if (selectPosition == i10) {
                    ((BaseManageEntitySelectDialog) tagSelectDialog).mGroupAdapter.setSelectPosition(i11);
                } else if (selectPosition == i11) {
                    ((BaseManageEntitySelectDialog) tagSelectDialog).mGroupAdapter.setSelectPosition(i10);
                }
                break;
            default:
                super.e(i10, i11);
                break;
        }
    }
}
