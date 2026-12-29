package com.rd.animation.type;

import android.animation.IntEvaluator;
import android.animation.PropertyValuesHolder;
import android.animation.ValueAnimator;
import android.view.animation.AccelerateDecelerateInterpolator;
import com.cxincx.jz.setting.auto.u;

/* JADX INFO: loaded from: classes4.dex */
public final class f extends b {
    public f(k7.b bVar) {
        super(bVar);
    }

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public o7.c f4157h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f4158i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f4159j;

    /* JADX DEBUG: Method merged with bridge method: a()Landroid/animation/Animator; */
    /* JADX INFO: renamed from: d */
    public final ValueAnimator a() {
        ValueAnimator valueAnimator = new ValueAnimator();
        valueAnimator.setDuration(350L);
        valueAnimator.setInterpolator(new AccelerateDecelerateInterpolator());
        valueAnimator.addUpdateListener(new u(8, this));
        return valueAnimator;
    }

    public final PropertyValuesHolder g(boolean z4) {
        int i10;
        int i11;
        String str;
        if (z4) {
            i11 = this.f4158i;
            i10 = i11 / 2;
            str = "ANIMATION_RADIUS_REVERSE";
        } else {
            i10 = this.f4158i;
            i11 = i10 / 2;
            str = "ANIMATION_RADIUS";
        }
        PropertyValuesHolder propertyValuesHolderOfInt = PropertyValuesHolder.ofInt(str, i10, i11);
        propertyValuesHolderOfInt.setEvaluator(new IntEvaluator());
        return propertyValuesHolderOfInt;
    }

    public final PropertyValuesHolder h(boolean z4) {
        int i10;
        String str;
        int i11 = 0;
        if (z4) {
            str = "ANIMATION_STROKE_REVERSE";
            i11 = this.f4158i;
            i10 = 0;
        } else {
            i10 = this.f4158i;
            str = "ANIMATION_STROKE";
        }
        PropertyValuesHolder propertyValuesHolderOfInt = PropertyValuesHolder.ofInt(str, i11, i10);
        propertyValuesHolderOfInt.setEvaluator(new IntEvaluator());
        return propertyValuesHolderOfInt;
    }
}
