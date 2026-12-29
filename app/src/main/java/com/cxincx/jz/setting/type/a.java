package com.cxincx.jz.setting.type;

import com.cxincx.base.adapter.BaseObjectRecyclerViewAdapter;
import com.cxincx.jz.entity.ItemTypeEntity;
import com.cxincx.jz.setting.type.vm.CommonlyTypeViewModel;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class a extends com.cxincx.jz.base.adapter.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ CommonlyTypeActivity f2366a;

    public a(CommonlyTypeActivity commonlyTypeActivity) {
        this.f2366a = commonlyTypeActivity;
    }
    public final BaseObjectRecyclerViewAdapter c() {
        return this.f2366a.mAdapter;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v1, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public final void d(List list) {
        ((CommonlyTypeViewModel) this.f2366a.getViewModel()).setEditChanged(true);
        com.cxincx.jz.core.db.h.n(ItemTypeEntity.class).k(list);
    }
    public final void e(int i10, int i11) {
        List<ItemTypeEntity> data = this.f2366a.mAdapter.getData();
        long j3 = ((ItemTypeEntity) data.get(i10)).commonlyOrder;
        ((ItemTypeEntity) data.get(i10)).commonlyOrder = ((ItemTypeEntity) data.get(i11)).commonlyOrder;
        ((ItemTypeEntity) data.get(i11)).commonlyOrder = j3;
        Collections.swap(data, i10, i11);
    }
}
