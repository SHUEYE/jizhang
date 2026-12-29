package com.ledger.jz.detail;

import android.view.View;
import android.view.animation.AnimationUtils;
import androidx.core.view.ViewCompat;
import com.ledger.jz.base.XxActivity;

/* JADX INFO: loaded from: classes3.dex */
public final class q0 implements View.OnClickListener {
    public DetailPhotoActivity _outer() { return this.f1412a._outer(); }

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ DetailPhotoActivity.ImageAdapter f1412a;

    public q0(DetailPhotoActivity.ImageAdapter imageAdapter) {
        this.f1412a = imageAdapter;
    }
    public final void onClick(View view) {
        DetailPhotoActivity.ImageAdapter imageAdapter = this.f1412a;
        if (((XxActivity) this.f1412a._outer()).mAppBarLayout.getVisibility() == 0) {
            ((XxActivity) this.f1412a._outer()).mAppBarLayout.setVisibility(8);
            this.f1412a._outer().mBinding.indicator.setVisibility(8);
            this.f1412a._outer().mBinding.fab.setVisibility(8);
            ((XxActivity) this.f1412a._outer()).mAppBarLayout.startAnimation(AnimationUtils.loadAnimation(this.f1412a._outer().getActivity(), n2.a.slide_out_to_top));
            ((XxActivity) this.f1412a._outer()).mRootView.setBackgroundColor(ViewCompat.MEASURED_STATE_MASK);
            return;
        }
        ((XxActivity) this.f1412a._outer()).mAppBarLayout.setVisibility(0);
        this.f1412a._outer().mBinding.indicator.setVisibility(0);
        this.f1412a._outer().mBinding.fab.setVisibility(0);
        ((XxActivity) this.f1412a._outer()).mAppBarLayout.startAnimation(AnimationUtils.loadAnimation(this.f1412a._outer().getActivity(), n2.a.slide_in_from_top));
        ((XxActivity) this.f1412a._outer()).mRootView.setBackgroundColor(f6.e.b(this.f1412a._outer().getActivity(), a6.c.colorSurface, ViewCompat.MEASURED_STATE_MASK));
    }
}
