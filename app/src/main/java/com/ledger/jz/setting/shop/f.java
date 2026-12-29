package com.ledger.jz.setting.shop;

import android.content.DialogInterface;
import com.ledger.jz.entity.ShopGroupEntity;
import com.ledger.jz.setting.base.BaseManageActivity;
import com.ledger.jz.setting.shop.vm.ShopManageViewModel;
import com.hjq.toast.Toaster;

/* JADX INFO: loaded from: classes3.dex */
public final class f implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ShopGroupEntity f2343a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ShopManageActivity f2344b;

    public f(ShopManageActivity shopManageActivity, ShopGroupEntity shopGroupEntity) {
        this.f2344b = shopManageActivity;
        this.f2343a = shopGroupEntity;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v1, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r3v1, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public final void onClick(DialogInterface dialogInterface, int i10) {
        ShopManageActivity shopManageActivity = this.f2344b;
        ShopManageViewModel shopManageViewModel = (ShopManageViewModel) shopManageActivity.getViewModel();
        ShopGroupEntity shopGroupEntity = this.f2343a;
        shopManageViewModel.deleteType(shopGroupEntity);
        ((BaseManageActivity) shopManageActivity).mGroupAdapter.getData().remove(shopGroupEntity);
        ((BaseManageActivity) shopManageActivity).mGroupAdapter.notifyDataSetChanged();
        ShopGroupEntity current = ((ShopManageActivity.GroupAdapter) ((BaseManageActivity) shopManageActivity).mGroupAdapter).getCurrent();
        if (current != null) {
            shopManageActivity.updateChildView(((ShopManageViewModel) shopManageActivity.getViewModel()).getItemData(current));
        } else {
            shopManageActivity.updateChildView(null);
        }
        Toaster.show(com.ledger.jz.R.string.delete_success);
    }
}
