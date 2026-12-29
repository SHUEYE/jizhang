package com.cxincx.jz.detail.selector;

import android.view.View;
import com.cxincx.jz.detail.selector.base.BaseManageEntitySelectDialog;
import com.cxincx.jz.entity.ItemTypeEntity;
import com.cxincx.jz.entity.TypeEntity;
import com.cxincx.jz.setting.type.vm.TypeManageViewModel;

/* JADX INFO: loaded from: classes3.dex */
public final class s implements com.cxincx.base.adapter.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1512a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ TypeSelectDialog f1513b;

    public /* synthetic */ s(TypeSelectDialog typeSelectDialog, int i10) {
        this.f1512a = i10;
        this.f1513b = typeSelectDialog;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r6v3, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r6v5, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public final void k(View view, int i10, Object obj, int i11) {
        switch (this.f1512a) {
            case 0:
                TypeEntity typeEntity = (TypeEntity) obj;
                TypeSelectDialog typeSelectDialog = this.f1513b;
                if (i11 != 0) {
                    typeSelectDialog.showGroupItemEditActivity();
                } else if (((BaseManageEntitySelectDialog) typeSelectDialog).mGroupAdapter.getSelectPosition() != i10) {
                    ((TypeManageViewModel) typeSelectDialog.getViewModel()).setCurrentGroupPosition(i10);
                    typeSelectDialog.updateChildView(((TypeManageViewModel) typeSelectDialog.getViewModel()).getItemData(typeEntity));
                    ((BaseManageEntitySelectDialog) typeSelectDialog).mGroupAdapter.setSelectPosition(i10);
                    ((BaseManageEntitySelectDialog) typeSelectDialog).mGroupAdapter.notifyDataSetChanged();
                }
                break;
            default:
                ItemTypeEntity itemTypeEntity = (ItemTypeEntity) obj;
                TypeSelectDialog typeSelectDialog2 = this.f1513b;
                if (i11 != 0) {
                    typeSelectDialog2.showChildItemEditActivity();
                    break;
                } else if (itemTypeEntity != null) {
                    ((BaseManageEntitySelectDialog) typeSelectDialog2).mListener.j(itemTypeEntity.id, itemTypeEntity);
                    typeSelectDialog2.dismiss();
                    break;
                }
                break;
        }
    }
}
