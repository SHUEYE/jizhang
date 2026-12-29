package com.cxincx.jz.setting.tag;

import com.cxincx.jz.setting.tag.vm.TagGroupEditViewModel;

/* JADX INFO: loaded from: classes3.dex */
public final class f implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2358a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f2359b;
    public final /* synthetic */ TagGroupEditActivity c;

    public /* synthetic */ f(TagGroupEditActivity tagGroupEditActivity, String str, int i10) {
        this.f2358a = i10;
        this.c = tagGroupEditActivity;
        this.f2359b = str;
    }

    /* JADX DEBUG: Class process forced to load method for inline: com.cxincx.jz.setting.tag.TagGroupEditActivity.h(com.cxincx.jz.setting.tag.TagGroupEditActivity, java.lang.String):void */
    /* JADX DEBUG: Multi-variable search result rejected for r0v3, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public final void run() {
        switch (this.f2358a) {
            case 0:
                this.c.save(this.f2359b);
                break;
            default:
                ((TagGroupEditViewModel) this.c.getViewModel()).save(this.f2359b);
                break;
        }
    }
}
