package com.cxincx.jz.setting.type;

import com.cxincx.base.adapter.BaseObjectRecyclerViewAdapter;
import com.cxincx.jz.entity.ItemTypeEntity;
import com.cxincx.jz.entity.TypeEntity;
import com.cxincx.jz.setting.base.BaseManageActivity;
import com.cxincx.jz.setting.type.vm.TypeManageViewModel;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class j extends com.cxincx.jz.base.adapter.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2381a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ TypeManageActivity f2382b;

    public /* synthetic */ j(TypeManageActivity typeManageActivity, int i10) {
        this.f2381a = i10;
        this.f2382b = typeManageActivity;
    }
    public final BaseObjectRecyclerViewAdapter c() {
        switch (this.f2381a) {
            case 0:
                return ((BaseManageActivity) this.f2382b).mGroupAdapter;
            default:
                return ((BaseManageActivity) this.f2382b).mAdapter;
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v2, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r0v7, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public final void d(List list) {
        switch (this.f2381a) {
            case 0:
                ((TypeManageViewModel) this.f2382b.getViewModel()).setEditChanged(true);
                com.cxincx.jz.core.db.h.n(TypeEntity.class).k(list);
                break;
            default:
                ((TypeManageViewModel) this.f2382b.getViewModel()).setEditChanged(true);
                com.cxincx.jz.core.db.h.n(ItemTypeEntity.class).k(list);
                break;
        }
    }
    public void e(int i10, int i11) {
        switch (this.f2381a) {
            case 0:
                super.e(i10, i11);
                TypeManageActivity typeManageActivity = this.f2382b;
                int selectPosition = ((BaseManageActivity) typeManageActivity).mGroupAdapter.getSelectPosition();
                if (selectPosition == i10) {
                    ((BaseManageActivity) typeManageActivity).mGroupAdapter.setSelectPosition(i11);
                } else if (selectPosition == i11) {
                    ((BaseManageActivity) typeManageActivity).mGroupAdapter.setSelectPosition(i10);
                }
                break;
            default:
                super.e(i10, i11);
                break;
        }
    }
}
