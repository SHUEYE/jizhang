package com.cxincx.jz.detail;

import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class o0 implements com.cxincx.jz.widget.q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ DetailPhotoActivity f1402a;

    public o0(DetailPhotoActivity detailPhotoActivity) {
        this.f1402a = detailPhotoActivity;
    }
    public final void b(String str) {
        DetailPhotoActivity detailPhotoActivity = this.f1402a;
        detailPhotoActivity.mList.add(str);
        detailPhotoActivity.mAdapter.notifyDataSetChanged();
        detailPhotoActivity.mBinding.viewpager.setCurrentItem(detailPhotoActivity.mList.size() - 1);
    }
    public final void d(List list) {
        DetailPhotoActivity detailPhotoActivity = this.f1402a;
        detailPhotoActivity.mList.addAll(list);
        detailPhotoActivity.mAdapter.notifyDataSetChanged();
        detailPhotoActivity.mBinding.viewpager.setCurrentItem(detailPhotoActivity.mList.size() - 1);
    }
}
