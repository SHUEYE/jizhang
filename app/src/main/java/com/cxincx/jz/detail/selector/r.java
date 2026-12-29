package com.cxincx.jz.detail.selector;

import com.cxincx.base.adapter.BaseObjectRecyclerViewAdapter;
import com.cxincx.jz.detail.selector.base.BaseManageEntitySelectDialog;
import com.cxincx.jz.entity.ItemTypeEntity;
import com.cxincx.jz.entity.TypeEntity;
import com.cxincx.jz.setting.type.vm.TypeManageViewModel;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class r extends com.cxincx.jz.base.adapter.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1510a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ TypeSelectDialog f1511b;

    public /* synthetic */ r(TypeSelectDialog typeSelectDialog, int i10) {
        this.f1510a = i10;
        this.f1511b = typeSelectDialog;
    }
    public final BaseObjectRecyclerViewAdapter c() {
        switch (this.f1510a) {
            case 0:
                return ((BaseManageEntitySelectDialog) this.f1511b).mGroupAdapter;
            default:
                return ((BaseManageEntitySelectDialog) this.f1511b).mAdapter;
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v2, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r0v7, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public final void d(List list) {
        switch (this.f1510a) {
            case 0:
                ((TypeManageViewModel) this.f1511b.getViewModel()).setEditChanged(true);
                com.cxincx.jz.core.db.h.n(TypeEntity.class).k(list);
                break;
            default:
                ((TypeManageViewModel) this.f1511b.getViewModel()).setEditChanged(true);
                com.cxincx.jz.core.db.h.n(ItemTypeEntity.class).k(list);
                break;
        }
    }
    public void e(int i10, int i11) {
        switch (this.f1510a) {
            case 0:
                super.e(i10, i11);
                TypeSelectDialog typeSelectDialog = this.f1511b;
                int selectPosition = ((BaseManageEntitySelectDialog) typeSelectDialog).mGroupAdapter.getSelectPosition();
                if (selectPosition == i10) {
                    ((BaseManageEntitySelectDialog) typeSelectDialog).mGroupAdapter.setSelectPosition(i11);
                } else if (selectPosition == i11) {
                    ((BaseManageEntitySelectDialog) typeSelectDialog).mGroupAdapter.setSelectPosition(i10);
                }
                break;
            default:
                super.e(i10, i11);
                break;
        }
    }
}
