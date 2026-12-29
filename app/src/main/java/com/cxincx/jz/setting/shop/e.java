package com.cxincx.jz.setting.shop;

import android.view.View;
import com.cxincx.jz.entity.ShopEntity;
import com.cxincx.jz.entity.ShopGroupEntity;
import com.cxincx.jz.setting.base.BaseManageActivity;
import com.cxincx.jz.setting.shop.vm.ShopManageViewModel;

/* JADX INFO: loaded from: classes3.dex */
public final class e implements com.cxincx.base.adapter.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2341a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ShopManageActivity f2342b;

    public /* synthetic */ e(ShopManageActivity shopManageActivity, int i10) {
        this.f2341a = i10;
        this.f2342b = shopManageActivity;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r5v3, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r5v5, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public final void k(View view, int i10, Object obj, int i11) {
        switch (this.f2341a) {
            case 0:
                ShopGroupEntity shopGroupEntity = (ShopGroupEntity) obj;
                ShopManageActivity shopManageActivity = this.f2342b;
                if (shopManageActivity.isNotBatchClickGroup(i10, i11, shopGroupEntity)) {
                    if (i11 != 0) {
                        shopManageActivity.showGroupItemEditActivity((ShopGroupEntity) null);
                    } else if (((BaseManageActivity) shopManageActivity).mGroupAdapter.getSelectPosition() == i10) {
                        shopManageActivity.showGroupItemActionDialog(shopGroupEntity);
                    } else {
                        ((ShopManageViewModel) shopManageActivity.getViewModel()).setCurrentGroupPosition(i10);
                        shopManageActivity.updateChildView(((ShopManageViewModel) shopManageActivity.getViewModel()).getItemData(shopGroupEntity));
                        ((BaseManageActivity) shopManageActivity).mGroupAdapter.setSelectPosition(i10);
                        ((BaseManageActivity) shopManageActivity).mGroupAdapter.notifyDataSetChanged();
                    }
                }
                break;
            default:
                ShopEntity shopEntity = (ShopEntity) obj;
                ShopManageActivity shopManageActivity2 = this.f2342b;
                if (shopManageActivity2.isNotBatchClick(i10, i11, shopEntity)) {
                    if (i11 != 0) {
                        shopManageActivity2.showChildItemEditActivity((ShopEntity) null);
                    } else {
                        shopManageActivity2.showChildItemActionDialog(shopEntity);
                    }
                }
                break;
        }
    }
}
