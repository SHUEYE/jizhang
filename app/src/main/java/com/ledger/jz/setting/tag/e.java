package com.ledger.jz.setting.tag;

import com.ledger.jz.setting.tag.vm.TagEditViewModel;

/* JADX INFO: loaded from: classes3.dex */
public final class e implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2356a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f2357b;
    public final /* synthetic */ TagEditActivity c;

    public /* synthetic */ e(TagEditActivity tagEditActivity, String str, int i10) {
        this.f2356a = i10;
        this.c = tagEditActivity;
        this.f2357b = str;
    }

    /* JADX DEBUG: Class process forced to load method for inline: com.ledger.jz.setting.tag.TagEditActivity.i(com.ledger.jz.setting.tag.TagEditActivity, java.lang.String):void */
    /* JADX DEBUG: Multi-variable search result rejected for r0v3, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public final void run() {
        switch (this.f2356a) {
            case 0:
                this.c.save(this.f2357b);
                break;
            default:
                ((TagEditViewModel) this.c.getViewModel()).save(this.f2357b);
                break;
        }
    }
}
