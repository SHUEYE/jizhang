package com.cxincx.jz.setting;

/* JADX INFO: loaded from: classes3.dex */
public final class x0 implements com.google.android.material.slider.Slider.OnChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ SettingFontScaleActivity f2400a;

    public x0(SettingFontScaleActivity settingFontScaleActivity) {
        this.f2400a = settingFontScaleActivity;
    }
    @Override
    public final void onValueChange(com.google.android.material.slider.Slider slider, float f3, boolean fromUser) {
        this.f2400a.updateView(f3 / 10.0f);
    }
}
