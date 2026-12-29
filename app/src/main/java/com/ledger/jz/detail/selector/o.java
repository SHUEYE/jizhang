package com.ledger.jz.detail.selector;

import android.view.View;
import com.ledger.jz.detail.selector.base.BaseManageEntitySelectDialog;
import com.ledger.jz.entity.ShopEntity;
import com.ledger.jz.entity.ShopGroupEntity;
import com.ledger.jz.setting.shop.vm.ShopManageViewModel;

/* JADX INFO: loaded from: classes3.dex */
public final class o implements com.ledger.base.adapter.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1504a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ShopSelectDialog f1505b;

    public /* synthetic */ o(ShopSelectDialog shopSelectDialog, int i10) {
        this.f1504a = i10;
        this.f1505b = shopSelectDialog;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r6v3, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r6v5, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public final void k(View view, int i10, Object obj, int i11) {
        switch (this.f1504a) {
            case 0:
                ShopGroupEntity shopGroupEntity = (ShopGroupEntity) obj;
                ShopSelectDialog shopSelectDialog = this.f1505b;
                if (i11 != 0) {
                    shopSelectDialog.showGroupItemEditActivity();
                } else if (((BaseManageEntitySelectDialog) shopSelectDialog).mGroupAdapter.getSelectPosition() != i10) {
                    ((ShopManageViewModel) shopSelectDialog.getViewModel()).setCurrentGroupPosition(i10);
                    shopSelectDialog.updateChildView(((ShopManageViewModel) shopSelectDialog.getViewModel()).getItemData(shopGroupEntity));
                    ((BaseManageEntitySelectDialog) shopSelectDialog).mGroupAdapter.setSelectPosition(i10);
                    ((BaseManageEntitySelectDialog) shopSelectDialog).mGroupAdapter.notifyDataSetChanged();
                }
                break;
            default:
                ShopEntity shopEntity = (ShopEntity) obj;
                ShopSelectDialog shopSelectDialog2 = this.f1505b;
                if (i11 != 0) {
                    shopSelectDialog2.showChildItemEditActivity();
                    break;
                } else if (shopEntity != null) {
                    ((BaseManageEntitySelectDialog) shopSelectDialog2).mListener.j(shopEntity.id, shopEntity);
                    shopSelectDialog2.dismiss();
                    break;
                }
                break;
        }
    }
}
