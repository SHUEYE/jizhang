package com.cxincx.jz.setting.auto;

import android.animation.ValueAnimator;
import android.view.View;
import android.widget.TextView;
import com.google.android.material.appbar.CollapsingToolbarLayout;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.textfield.TextInputLayout;
import com.haibin.calendarview.CalendarLayout;

/* JADX INFO: loaded from: classes3.dex */
public final class u implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2087a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f2088b;

    public /* synthetic */ u(int i10, Object obj) {
        this.f2087a = i10;
        this.f2088b = obj;
    }
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        switch (this.f2087a) {
            case 0:
                w wVar = (w) this.f2088b;
                com.cxincx.jz.core.util.j.m(((Integer) valueAnimator.getAnimatedValue()).intValue(), wVar.f2091b.mBinding.layoutTip);
                wVar.f2091b.mBinding.layoutTip.setAlpha(1.0f - valueAnimator.getAnimatedFraction());
                break;
            case 1:
                break;
            case 2:
                float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                TextView textView = (TextView) this.f2088b;
                textView.setScaleX(fFloatValue);
                textView.setScaleY(fFloatValue);
                break;
            case 3:
                ((TabLayout) this.f2088b).scrollTo(((Integer) valueAnimator.getAnimatedValue()).intValue(), 0);
                break;
            case 4:
            case 5:
                break;
            case 6:
                float fFloatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue() * 1.0f;
                com.haibin.calendarview.f fVar = (com.haibin.calendarview.f) this.f2088b;
                CalendarLayout calendarLayout = fVar.f4079b;
                calendarLayout.d.setTranslationY(calendarLayout.f4024l * (fFloatValue2 / calendarLayout.f4023k));
                fVar.f4079b.f4028p = true;
                break;
            case 7:
                com.rd.animation.type.b bVar = (com.rd.animation.type.b) this.f2088b;
                bVar.getClass();
                int iIntValue = ((Integer) valueAnimator.getAnimatedValue("ANIMATION_COLOR")).intValue();
                int iIntValue2 = ((Integer) valueAnimator.getAnimatedValue("ANIMATION_COLOR_REVERSE")).intValue();
                o7.a aVar = (o7.a) bVar.g;
                aVar.f7907a = iIntValue;
                aVar.f7908b = iIntValue2;
                k7.b bVar2 = bVar.f4147b;
                if (bVar2 != null) {
                    bVar2.a(aVar);
                }
                break;
            case 8:
                com.rd.animation.type.f fVar2 = (com.rd.animation.type.f) this.f2088b;
                fVar2.getClass();
                int iIntValue3 = ((Integer) valueAnimator.getAnimatedValue("ANIMATION_COLOR")).intValue();
                int iIntValue4 = ((Integer) valueAnimator.getAnimatedValue("ANIMATION_COLOR_REVERSE")).intValue();
                int iIntValue5 = ((Integer) valueAnimator.getAnimatedValue("ANIMATION_RADIUS")).intValue();
                int iIntValue6 = ((Integer) valueAnimator.getAnimatedValue("ANIMATION_RADIUS_REVERSE")).intValue();
                int iIntValue7 = ((Integer) valueAnimator.getAnimatedValue("ANIMATION_STROKE")).intValue();
                int iIntValue8 = ((Integer) valueAnimator.getAnimatedValue("ANIMATION_STROKE_REVERSE")).intValue();
                o7.c cVar = fVar2.f4157h;
                cVar.f7907a = iIntValue3;
                cVar.f7908b = iIntValue4;
                cVar.c = iIntValue5;
                cVar.d = iIntValue6;
                cVar.f7911e = iIntValue7;
                cVar.f7912f = iIntValue8;
                k7.b bVar3 = fVar2.f4147b;
                if (bVar3 != null) {
                    bVar3.a(cVar);
                }
                break;
            case 9:
                com.rd.animation.type.g gVar = (com.rd.animation.type.g) this.f2088b;
                gVar.getClass();
                int iIntValue9 = ((Integer) valueAnimator.getAnimatedValue("ANIMATION_COLOR")).intValue();
                int iIntValue10 = ((Integer) valueAnimator.getAnimatedValue("ANIMATION_COLOR_REVERSE")).intValue();
                int iIntValue11 = ((Integer) valueAnimator.getAnimatedValue("ANIMATION_SCALE")).intValue();
                int iIntValue12 = ((Integer) valueAnimator.getAnimatedValue("ANIMATION_SCALE_REVERSE")).intValue();
                o7.d dVar = gVar.f4162j;
                dVar.f7907a = iIntValue9;
                dVar.f7908b = iIntValue10;
                dVar.c = iIntValue11;
                dVar.d = iIntValue12;
                k7.b bVar4 = gVar.f4147b;
                if (bVar4 != null) {
                    bVar4.a(dVar);
                }
                break;
            case 10:
                com.rd.animation.type.b bVar5 = (com.rd.animation.type.b) this.f2088b;
                bVar5.getClass();
                int iIntValue13 = ((Integer) valueAnimator.getAnimatedValue("ANIMATION_COORDINATE")).intValue();
                o7.e eVar = (o7.e) bVar5.g;
                eVar.f7913a = iIntValue13;
                k7.b bVar6 = bVar5.f4147b;
                if (bVar6 != null) {
                    bVar6.a(eVar);
                }
                break;
            case 11:
                com.rd.animation.type.b bVar7 = (com.rd.animation.type.b) this.f2088b;
                bVar7.getClass();
                int iIntValue14 = ((Integer) valueAnimator.getAnimatedValue("ANIMATION_COORDINATE")).intValue();
                int iIntValue15 = ((Integer) valueAnimator.getAnimatedValue("ANIMATION_COORDINATE_REVERSE")).intValue();
                o7.f fVar3 = (o7.f) bVar7.g;
                fVar3.f7914a = iIntValue14;
                fVar3.f7915b = iIntValue15;
                k7.b bVar8 = bVar7.f4147b;
                if (bVar8 != null) {
                    bVar8.a(fVar3);
                }
                break;
            case 12:
                com.rd.animation.type.i iVar = (com.rd.animation.type.i) this.f2088b;
                iVar.getClass();
                int iIntValue16 = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                o7.g gVar2 = iVar.f4163i;
                gVar2.c = iIntValue16;
                k7.b bVar9 = iVar.f4147b;
                if (bVar9 != null) {
                    bVar9.a(gVar2);
                }
                break;
            default:
                ((View) this.f2088b).invalidate();
                break;
        }
    }
}
