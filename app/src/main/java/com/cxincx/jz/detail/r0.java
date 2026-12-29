package com.cxincx.jz.detail;

import android.view.View;

/* JADX INFO: loaded from: classes3.dex */
public final class r0 implements com.yanzhenjie.recyclerview.e {
    public DetailPhotoActivity _outer() { return this.f1417a._outer(); }

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ DetailPhotoActivity.SortDialog f1417a;

    public r0(DetailPhotoActivity.SortDialog sortDialog) {
        this.f1417a = sortDialog;
    }
    public final void e(int i10, View view) {
        DetailPhotoActivity.SortDialog sortDialog = this.f1417a;
        this.f1417a._outer().mBinding.viewpager.setCurrentItem(i10);
        sortDialog.dismiss();
    }
}
