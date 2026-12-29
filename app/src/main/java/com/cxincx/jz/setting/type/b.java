package com.cxincx.jz.setting.type;

import com.cxincx.jz.entity.ItemTypeEntity;
import com.cxincx.jz.setting.type.vm.CommonlyTypeViewModel;

/* JADX INFO: loaded from: classes3.dex */
public final class b implements v2.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ CommonlyTypeActivity f2367a;

    public b(CommonlyTypeActivity commonlyTypeActivity) {
        this.f2367a = commonlyTypeActivity;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v1, resolved type: Type */
    /* JADX DEBUG: Multi-variable search result rejected for r6v1, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public final void l(int i10, Object obj) {
        CommonlyTypeActivity commonlyTypeActivity = this.f2367a;
        ItemTypeEntity itemTypeEntity = (ItemTypeEntity) commonlyTypeActivity.mAdapter.getItem(i10);
        if (itemTypeEntity == null || itemTypeEntity.commonlyOrder <= 0) {
            return;
        }
        itemTypeEntity.commonlyOrder = 0L;
        com.cxincx.jz.core.db.h.n(ItemTypeEntity.class).j(itemTypeEntity);
        commonlyTypeActivity.mAdapter.getData().remove(i10);
        commonlyTypeActivity.mAdapter.notifyItemRemoved(i10);
        ((CommonlyTypeViewModel) commonlyTypeActivity.getViewModel()).setEditChanged(true);
        commonlyTypeActivity.updateTitle();
    }
}
