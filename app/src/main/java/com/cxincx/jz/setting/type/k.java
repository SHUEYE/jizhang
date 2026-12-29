package com.cxincx.jz.setting.type;

import android.view.View;
import com.cxincx.jz.entity.ItemTypeEntity;
import com.cxincx.jz.entity.TypeEntity;
import com.cxincx.jz.setting.base.BaseManageActivity;
import com.cxincx.jz.setting.type.vm.TypeManageViewModel;
import com.hjq.toast.Toaster;

/* JADX INFO: loaded from: classes3.dex */
public final class k implements com.cxincx.base.adapter.e, v2.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2383a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ TypeManageActivity f2384b;

    public /* synthetic */ k(TypeManageActivity typeManageActivity, int i10) {
        this.f2383a = i10;
        this.f2384b = typeManageActivity;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r3v1, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r5v3, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r5v5, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public void k(View view, int i10, Object obj, int i11) {
        switch (this.f2383a) {
            case 0:
                TypeEntity typeEntity = (TypeEntity) obj;
                TypeManageActivity typeManageActivity = this.f2384b;
                if (typeManageActivity.isNotBatchClickGroup(i10, i11, typeEntity)) {
                    if (i11 != 0) {
                        if (((TypeManageViewModel) typeManageActivity.getViewModel()).hasGroup()) {
                            typeManageActivity.showGroupItemEditActivity((TypeEntity) null);
                        }
                    } else if (((BaseManageActivity) typeManageActivity).mGroupAdapter.getSelectPosition() == i10) {
                        typeManageActivity.showGroupItemActionDialog(typeEntity);
                    } else {
                        ((TypeManageViewModel) typeManageActivity.getViewModel()).setCurrentGroupPosition(i10);
                        typeManageActivity.updateChildView(((TypeManageViewModel) typeManageActivity.getViewModel()).getItemData(typeEntity));
                        ((BaseManageActivity) typeManageActivity).mGroupAdapter.setSelectPosition(i10);
                        ((BaseManageActivity) typeManageActivity).mGroupAdapter.notifyDataSetChanged();
                    }
                }
                break;
            default:
                ItemTypeEntity itemTypeEntity = (ItemTypeEntity) obj;
                TypeManageActivity typeManageActivity2 = this.f2384b;
                if (typeManageActivity2.isNotBatchClick(i10, i11, itemTypeEntity)) {
                    if (i11 != 0) {
                        typeManageActivity2.showChildItemEditActivity((ItemTypeEntity) null);
                    } else if (itemTypeEntity != null) {
                        typeManageActivity2.showChildItemActionDialog(itemTypeEntity);
                    } else {
                        Toaster.show(com.cxincx.jz.R.string.error_context_null);
                    }
                }
                break;
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v1, resolved type: Type */
    /* JADX DEBUG: Multi-variable search result rejected for r0v4, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r6v3, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public void l(int i10, Object obj) {
        TypeManageActivity typeManageActivity = this.f2384b;
        ItemTypeEntity itemTypeEntity = (ItemTypeEntity) ((BaseManageActivity) typeManageActivity).mAdapter.getItem(i10);
        if (itemTypeEntity == null) {
            return;
        }
        if (itemTypeEntity.commonlyOrder > 0) {
            itemTypeEntity.commonlyOrder = 0L;
        } else {
            itemTypeEntity.commonlyOrder = System.currentTimeMillis();
        }
        com.cxincx.jz.core.db.h.n(ItemTypeEntity.class).j(itemTypeEntity);
        ((BaseManageActivity) typeManageActivity).mAdapter.notifyItemChanged(i10);
        typeManageActivity.mBinding.tvCommonly.setText(String.valueOf(((TypeManageViewModel) typeManageActivity.getViewModel()).getCommonlyCount()));
        ((TypeManageViewModel) typeManageActivity.getViewModel()).setEditChanged(true);
    }
}
