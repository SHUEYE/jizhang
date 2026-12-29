package com.rd.animation.type;

import android.animation.Animator;
import android.animation.ArgbEvaluator;
import android.animation.PropertyValuesHolder;
import android.animation.ValueAnimator;
import android.view.animation.AccelerateDecelerateInterpolator;
import com.cxincx.jz.setting.auto.u;

/* JADX INFO: loaded from: classes4.dex */
public class b extends a {
    public final /* synthetic */ int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f4148e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f4149f;
    public n7.a g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(k7.b bVar) {
        super(bVar);
        this.d = 0;
        this.g = new o7.a();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b(k7.b bVar, int i10) {
        super(bVar);
        this.d = i10;
    }
    public Animator a() {
        switch (this.d) {
            case 0:
                return d();
            case 1:
                ValueAnimator valueAnimator = new ValueAnimator();
                valueAnimator.setDuration(350L);
                valueAnimator.setInterpolator(new AccelerateDecelerateInterpolator());
                valueAnimator.addUpdateListener(new u(10, this));
                return valueAnimator;
            default:
                ValueAnimator valueAnimator2 = new ValueAnimator();
                valueAnimator2.setDuration(350L);
                valueAnimator2.setInterpolator(new AccelerateDecelerateInterpolator());
                valueAnimator2.addUpdateListener(new u(11, this));
                return valueAnimator2;
        }
    }

    /* JADX INFO: renamed from: d */
    public ValueAnimator d() {
        ValueAnimator valueAnimator = new ValueAnimator();
        valueAnimator.setDuration(350L);
        valueAnimator.setInterpolator(new AccelerateDecelerateInterpolator());
        valueAnimator.addUpdateListener(new u(7, this));
        return valueAnimator;
    }

    public PropertyValuesHolder e(boolean z4) {
        int i10;
        int i11;
        String str;
        if (z4) {
            i10 = this.f4149f;
            i11 = this.f4148e;
            str = "ANIMATION_COLOR_REVERSE";
        } else {
            i10 = this.f4148e;
            i11 = this.f4149f;
            str = "ANIMATION_COLOR";
        }
        PropertyValuesHolder propertyValuesHolderOfInt = PropertyValuesHolder.ofInt(str, i10, i11);
        propertyValuesHolderOfInt.setEvaluator(new ArgbEvaluator());
        return propertyValuesHolderOfInt;
    }

    public a f(float f3) {
        Animator animator = this.c;
        if (animator != null) {
            long j3 = (long) (f3 * this.f4146a);
            if (((ValueAnimator) animator).getValues() != null && ((ValueAnimator) this.c).getValues().length > 0) {
                ((ValueAnimator) this.c).setCurrentPlayTime(j3);
            }
        }
        return this;
    }
}
