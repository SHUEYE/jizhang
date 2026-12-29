package com.cxincx.jz.setting;

/* JADX INFO: loaded from: classes3.dex */
public final class g implements com.google.android.material.slider.Slider.OnChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AppWidgetDataSettingActivity f2277a;

    public g(AppWidgetDataSettingActivity appWidgetDataSettingActivity) {
        this.f2277a = appWidgetDataSettingActivity;
    }
    @Override
    public final void onValueChange(com.google.android.material.slider.Slider slider, float f3, boolean fromUser) {
        AppWidgetDataSettingActivity appWidgetDataSettingActivity = this.f2277a;
        appWidgetDataSettingActivity.mBinding.imgBg.setAlpha(f3 / 100.0f);
        appWidgetDataSettingActivity.mDataConfig.alpha = (int) f3;
    }
}
