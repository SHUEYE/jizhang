package com.ledger.jz.detail;

import android.view.View;

/* JADX INFO: loaded from: classes3.dex */
public final class p0 implements View.OnLongClickListener {
    public DetailPhotoActivity _outer() { return this.f1407a._outer(); }

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ DetailPhotoActivity.ImageAdapter f1407a;

    public p0(DetailPhotoActivity.ImageAdapter imageAdapter) {
        this.f1407a = imageAdapter;
    }
    public final boolean onLongClick(View view) {
        this.f1407a._outer().showShareDialog();
        return true;
    }
}
