package com.cxincx.jz.setting.tag;

import com.cxincx.jz.setting.tag.vm.TagEditViewModel;

/* JADX INFO: loaded from: classes3.dex */
public final class c implements w5.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d f2353a;

    public c(d dVar) {
        this.f2353a = dVar;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public final void b(int i10) {
        d dVar = this.f2353a;
        TagEditActivity tagEditActivity = dVar.f2355b;
        ((TagEditViewModel) tagEditActivity.getViewModel()).getEntity().color = i10;
        dVar.f2354a.notifyUpdate(-1);
        tagEditActivity.updateCustomTextColor();
    }
}
