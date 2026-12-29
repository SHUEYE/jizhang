package com.cxincx.jz.setting.type;

import android.view.View;
import android.view.animation.AnimationUtils;
import com.cxincx.base.adapter.GroupRecyclerAdapter;
import com.cxincx.jz.setting.type.vm.TypeEditViewModel;

/* JADX INFO: loaded from: classes3.dex */
public final class c implements com.yanzhenjie.recyclerview.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ TypeEditViewModel f2368a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ TypeEditActivity f2369b;

    public c(TypeEditActivity typeEditActivity, TypeEditViewModel typeEditViewModel) {
        this.f2369b = typeEditActivity;
        this.f2368a = typeEditViewModel;
    }
    public final void e(int i10, View view) {
        TypeEditActivity typeEditActivity = this.f2369b;
        if (typeEditActivity.mAdapter.getItemType(i10) != GroupRecyclerAdapter.ItemType.GROUP_TITLE) {
            com.cxincx.base.adapter.j groupChildPosition = typeEditActivity.mAdapter.getGroupChildPosition(i10);
            h hVar = (h) typeEditActivity.mAdapter.getGroup(groupChildPosition.f1106a).f2380b.get(groupChildPosition.f1107b);
            TypeEditViewModel typeEditViewModel = this.f2368a;
            if (typeEditViewModel.isEditBigType()) {
                typeEditViewModel.getTypeEntity().icon = hVar.f2377a;
                l3.b.j(typeEditViewModel.getTypeEntity(), typeEditActivity.mBinding.imgIcon);
            } else {
                typeEditViewModel.getItemTypeEntity().icon = hVar.f2377a;
                l3.b.i(typeEditViewModel.getItemTypeEntity(), typeEditActivity.mBinding.imgIcon, 0, false);
            }
            typeEditActivity.mBinding.imgIcon.performHapticFeedback(3);
            typeEditActivity.mBinding.imgIcon.startAnimation(AnimationUtils.loadAnimation(typeEditActivity.getActivity(), n2.a.anim_scale_in));
        }
    }
}
