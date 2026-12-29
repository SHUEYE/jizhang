package com.cxincx.jz.setting.type;

import android.content.DialogInterface;
import com.cxincx.jz.entity.TypeEntity;
import com.cxincx.jz.setting.base.BaseManageActivity;
import com.cxincx.jz.setting.type.vm.TypeManageViewModel;
import com.hjq.toast.Toaster;

/* JADX INFO: loaded from: classes3.dex */
public final class l implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ TypeEntity f2385a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ TypeManageActivity f2386b;

    public l(TypeManageActivity typeManageActivity, TypeEntity typeEntity) {
        this.f2386b = typeManageActivity;
        this.f2385a = typeEntity;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v1, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r3v1, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public final void onClick(DialogInterface dialogInterface, int i10) {
        TypeManageActivity typeManageActivity = this.f2386b;
        TypeManageViewModel typeManageViewModel = (TypeManageViewModel) typeManageActivity.getViewModel();
        TypeEntity typeEntity = this.f2385a;
        typeManageViewModel.deleteType(typeEntity);
        ((BaseManageActivity) typeManageActivity).mGroupAdapter.getData().remove(typeEntity);
        ((BaseManageActivity) typeManageActivity).mGroupAdapter.notifyDataSetChanged();
        TypeEntity current = ((TypeManageActivity.GroupAdapter) ((BaseManageActivity) typeManageActivity).mGroupAdapter).getCurrent();
        if (current != null) {
            typeManageActivity.updateChildView(((TypeManageViewModel) typeManageActivity.getViewModel()).getItemData(current));
        } else {
            typeManageActivity.updateChildView(null);
        }
        Toaster.show(com.cxincx.jz.R.string.delete_success);
    }
}
