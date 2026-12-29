package com.cxincx.jz.setting.type;

import android.view.View;
import com.cxincx.jz.setting.type.vm.TypeEditViewModel;

/* JADX INFO: loaded from: classes3.dex */
public final class d implements com.yanzhenjie.recyclerview.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ TypeEditActivity.ColorAdapter f2370a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ TypeEditViewModel f2371b;
    public final /* synthetic */ TypeEditActivity c;

    public d(TypeEditActivity typeEditActivity, TypeEditActivity.ColorAdapter colorAdapter, TypeEditViewModel typeEditViewModel) {
        this.c = typeEditActivity;
        this.f2370a = colorAdapter;
        this.f2371b = typeEditViewModel;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public final void e(int i10, View view) {
        TypeEditActivity typeEditActivity = this.c;
        ((TypeEditViewModel) typeEditActivity.getViewModel()).setTint(i10);
        this.f2370a.notifyDataSetChanged();
        TypeEditViewModel typeEditViewModel = this.f2371b;
        if (typeEditViewModel.isEditBigType()) {
            typeEditViewModel.getTypeEntity().tint = i10;
            l3.b.j(typeEditViewModel.getTypeEntity(), typeEditActivity.mBinding.imgIcon);
        } else {
            typeEditViewModel.getItemTypeEntity().tint = i10;
            l3.b.i(typeEditViewModel.getItemTypeEntity(), typeEditActivity.mBinding.imgIcon, 0, false);
        }
        typeEditActivity.mBinding.imgIcon.performHapticFeedback(3);
    }
}
