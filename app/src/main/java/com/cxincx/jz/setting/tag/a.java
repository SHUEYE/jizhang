package com.cxincx.jz.setting.tag;

import android.view.View;

/* JADX INFO: loaded from: classes3.dex */
public final class a implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2349a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ TagEditActivity f2350b;

    public /* synthetic */ a(TagEditActivity tagEditActivity, int i10) {
        this.f2349a = i10;
        this.f2350b = tagEditActivity;
    }
    public final void onClick(View view) {
        switch (this.f2349a) {
            case 0:
                this.f2350b.showGroupSelectDialog();
                break;
            default:
                this.f2350b.mBinding.layoutCustom.performClick();
                break;
        }
    }
}
