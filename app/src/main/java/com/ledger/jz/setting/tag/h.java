package com.ledger.jz.setting.tag;

import com.ledger.base.adapter.BaseObjectRecyclerViewAdapter;
import com.ledger.jz.entity.TagEntity;
import com.ledger.jz.entity.TagGroupEntity;
import com.ledger.jz.setting.base.BaseManageActivity;
import java.util.List;
import com.ledger.jz.core.event.r;

/* JADX INFO: loaded from: classes3.dex */
public final class h extends com.ledger.jz.base.adapter.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2362a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ TagManageActivity f2363b;

    public /* synthetic */ h(TagManageActivity tagManageActivity, int i10) {
        this.f2362a = i10;
        this.f2363b = tagManageActivity;
    }
    public final BaseObjectRecyclerViewAdapter c() {
        switch (this.f2362a) {
            case 0:
                return ((BaseManageActivity) this.f2363b).mGroupAdapter;
            default:
                return ((BaseManageActivity) this.f2363b).mAdapter;
        }
    }
    public final void d(List list) {
        switch (this.f2362a) {
            case 0:
                com.ledger.jz.core.db.h.n(TagGroupEntity.class).k(list);
                da.e.b().e(new r());
                break;
            default:
                com.ledger.jz.core.db.h.n(TagEntity.class).k(list);
                da.e.b().e(new r());
                break;
        }
    }
    public void e(int i10, int i11) {
        switch (this.f2362a) {
            case 0:
                super.e(i10, i11);
                TagManageActivity tagManageActivity = this.f2363b;
                int selectPosition = ((BaseManageActivity) tagManageActivity).mGroupAdapter.getSelectPosition();
                if (selectPosition == i10) {
                    ((BaseManageActivity) tagManageActivity).mGroupAdapter.setSelectPosition(i11);
                } else if (selectPosition == i11) {
                    ((BaseManageActivity) tagManageActivity).mGroupAdapter.setSelectPosition(i10);
                }
                break;
            default:
                super.e(i10, i11);
                break;
        }
    }
}
