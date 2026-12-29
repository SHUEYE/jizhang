package com.cxincx.jz.detail;

import com.cxincx.jz.detail.vm.DetailTemplateCreateViewModel;
import com.cxincx.jz.entity.TemplateEntity;

/* JADX INFO: loaded from: classes3.dex */
public final class s1 implements com.google.android.material.tabs.TabLayout.OnTabSelectedListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ TemplateEntity f1423a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ DetailTemplateCreateActivity f1424b;

    public s1(DetailTemplateCreateActivity detailTemplateCreateActivity, TemplateEntity templateEntity) {
        this.f1424b = detailTemplateCreateActivity;
        this.f1423a = templateEntity;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    @Override
    public final void onTabSelected(com.google.android.material.tabs.TabLayout.Tab gVar) {
        int i10 = gVar.getPosition();
        TemplateEntity templateEntity = this.f1423a;
        templateEntity.detailType = i10;
        DetailTemplateCreateActivity detailTemplateCreateActivity = this.f1424b;
        ((DetailTemplateCreateViewModel) detailTemplateCreateActivity.getViewModel()).initEntity(gVar.getPosition());
        detailTemplateCreateActivity.updateView(templateEntity);
        detailTemplateCreateActivity.mBinding.scrollView.scrollTo(0, 0);
    }
    @Override
    public final void onTabUnselected(com.google.android.material.tabs.TabLayout.Tab gVar) {
    }
    @Override
    public final void onTabReselected(com.google.android.material.tabs.TabLayout.Tab gVar) {
    }
}
