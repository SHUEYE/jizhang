package com.ledger.jz.detail.setting;

import android.view.View;

/* JADX INFO: loaded from: classes3.dex */
public final class a implements com.yanzhenjie.recyclerview.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ DetailCommonRemarkManageActivity f1514a;

    public a(DetailCommonRemarkManageActivity detailCommonRemarkManageActivity) {
        this.f1514a = detailCommonRemarkManageActivity;
    }
    public final void e(int i10, View view) {
        DetailCommonRemarkManageActivity detailCommonRemarkManageActivity = this.f1514a;
        detailCommonRemarkManageActivity.editRemark(detailCommonRemarkManageActivity.mAdapter.getItem(i10), i10);
    }
}
