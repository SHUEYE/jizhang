package com.cxincx.jz.detail;

import android.view.View;
import com.cxincx.jz.detail.vm.DetailCreateFragmentViewModel;

/* JADX INFO: loaded from: classes3.dex */
public final class w implements View.OnLongClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ DetailCreateFragmentViewModel f1607a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ DetailCreateFragment f1608b;

    public w(DetailCreateFragment detailCreateFragment, DetailCreateFragmentViewModel detailCreateFragmentViewModel) {
        this.f1608b = detailCreateFragment;
        this.f1607a = detailCreateFragmentViewModel;
    }
    public final boolean onLongClick(View view) {
        DetailCreateFragment detailCreateFragment = this.f1608b;
        if (detailCreateFragment.getActivity() == null) {
            return true;
        }
        if (!k0.a.C(this.f1607a.getCommonModelLiveData().getValue().f1577e)) {
            return false;
        }
        com.cxincx.jz.widget.dialog.d.g(detailCreateFragment.getActivity(), com.cxincx.jz.R.string.detail_photo_clear_title, com.cxincx.jz.R.string.detail_photo_clear_msg, com.cxincx.jz.R.string.action_confirm, new f0(8, this));
        return true;
    }
}
