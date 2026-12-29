package com.rd.animation.type;

import android.animation.IntEvaluator;
import android.animation.PropertyValuesHolder;
import android.animation.ValueAnimator;
import android.view.animation.AccelerateDecelerateInterpolator;
import com.cxincx.jz.setting.auto.u;

/* JADX INFO: loaded from: classes4.dex */
public class g extends b {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f4160h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f4161i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final o7.d f4162j;

    public g(k7.b bVar) {
        super(bVar);
        this.f4162j = new o7.d();
    }

    /* JADX DEBUG: Method merged with bridge method: a()Landroid/animation/Animator; */
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public final ValueAnimator a() {
        ValueAnimator valueAnimator = new ValueAnimator();
        valueAnimator.setDuration(350L);
        valueAnimator.setInterpolator(new AccelerateDecelerateInterpolator());
        valueAnimator.addUpdateListener(new u(9, this));
        return valueAnimator;
    }

    public PropertyValuesHolder g(boolean z4) {
        int i10;
        int i11;
        String str;
        if (z4) {
            i11 = this.f4160h;
            i10 = (int) (i11 * this.f4161i);
            str = "ANIMATION_SCALE_REVERSE";
        } else {
            i10 = this.f4160h;
            i11 = (int) (i10 * this.f4161i);
            str = "ANIMATION_SCALE";
        }
        PropertyValuesHolder propertyValuesHolderOfInt = PropertyValuesHolder.ofInt(str, i11, i10);
        propertyValuesHolderOfInt.setEvaluator(new IntEvaluator());
        return propertyValuesHolderOfInt;
    }

    public final void h(int i10, int i11, int i12, float f3) {
        if (this.c != null) {
            if (this.f4148e == i10 && this.f4149f == i11 && this.f4160h == i12 && this.f4161i == f3) {
                return;
            }
            this.f4148e = i10;
            this.f4149f = i11;
            this.f4160h = i12;
            this.f4161i = f3;
            ((ValueAnimator) this.c).setValues(e(false), e(true), g(false), g(true));
        }
    }
}
