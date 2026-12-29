package com.rd.animation.type;

import android.animation.IntEvaluator;
import android.animation.PropertyValuesHolder;

/* JADX INFO: loaded from: classes4.dex */
public final class h extends g {
    public h(k7.b bVar) {
        super(bVar);
    }
    public final PropertyValuesHolder g(boolean z4) {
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
        PropertyValuesHolder propertyValuesHolderOfInt = PropertyValuesHolder.ofInt(str, i10, i11);
        propertyValuesHolderOfInt.setEvaluator(new IntEvaluator());
        return propertyValuesHolderOfInt;
    }
}
