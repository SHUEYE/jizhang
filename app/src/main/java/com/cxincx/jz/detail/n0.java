package com.cxincx.jz.detail;

import android.view.View;
import com.cxincx.jz.detail.DetailPhotoActivity.SortDialog;

/* JADX INFO: loaded from: classes3.dex */
public final class n0 implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ DetailPhotoActivity f1399a;

    public n0(DetailPhotoActivity detailPhotoActivity) {
        this.f1399a = detailPhotoActivity;
    }
    public final void onClick(View view) {
        DetailPhotoActivity detailPhotoActivity = this.f1399a;
        detailPhotoActivity.new SortDialog(detailPhotoActivity.getActivity(), null).show();
    }
}
