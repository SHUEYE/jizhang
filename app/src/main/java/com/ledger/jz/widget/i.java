package com.ledger.jz.widget;

import android.view.View;
import com.google.android.material.carousel.CarouselLayoutManager;
import com.google.android.material.navigation.NavigationBarItemView;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class i implements View.OnLayoutChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2492a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f2493b;

    public /* synthetic */ i(int i10, Object obj) {
        this.f2492a = i10;
        this.f2493b = obj;
    }

    /* JADX DEBUG: Class process forced to load method for inline: com.google.android.material.carousel.CarouselLayoutManager.b(com.google.android.material.carousel.CarouselLayoutManager, android.view.View, int, int, int, int, int, int, int, int):void */
    /* JADX DEBUG: Class process forced to load method for inline: com.google.android.material.navigation.NavigationBarItemView.a(com.google.android.material.navigation.NavigationBarItemView, android.view.View, int, int, int, int, int, int, int, int):void */
    public final void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
        Object obj = this.f2493b;
        switch (this.f2492a) {
            case 0:
                int i18 = HorizontalScrollBar.f2426p;
                ((HorizontalScrollBar) obj).d();
                break;
            case 1:
                break;
            default:
                break;
        }
    }
}
