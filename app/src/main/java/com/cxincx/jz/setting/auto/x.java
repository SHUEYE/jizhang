package com.cxincx.jz.setting.auto;

import android.view.KeyEvent;
import androidx.viewpager.widget.ViewPager;

/* JADX INFO: loaded from: classes3.dex */
public final class x implements com.google.android.material.tabs.TabLayout.OnTabSelectedListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2092a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final KeyEvent.Callback f2093b;

    public /* synthetic */ x(KeyEvent.Callback callback, int i10) {
        this.f2092a = i10;
        this.f2093b = callback;
    }

    @Override
    public void onTabSelected(com.google.android.material.tabs.TabLayout.Tab tab) {
        a(tab);
    }

    @Override
    public void onTabUnselected(com.google.android.material.tabs.TabLayout.Tab tab) {
    }

    @Override
    public void onTabReselected(com.google.android.material.tabs.TabLayout.Tab tab) {
    }
    public final void a(com.google.android.material.tabs.TabLayout.Tab gVar) {
        switch (this.f2092a) {
            case 0:
                AutoWidget autoWidget = (AutoWidget) this.f2093b;
                autoWidget.vm.f6127b.detailType = gVar.getPosition();
                autoWidget.updateDetailType();
                break;
            default:
                ((ViewPager) this.f2093b).setCurrentItem(gVar.getPosition());
                break;
        }
    }
}
