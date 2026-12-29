package com.ledger.jz.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.material.card.MaterialCardView;

/* JADX INFO: loaded from: classes3.dex */
public class PositionCardView extends MaterialCardView {
    public static final int POSITION_BOTTOM = 2;
    public static final int POSITION_CENTER = 1;
    public static final int POSITION_SINGLE = 3;
    public static final int POSITION_TOP = 0;
    public int mPositionMode;

    public PositionCardView(@NonNull Context context) {
        super(context);
        this.mPositionMode = 3;
        init(context, null);
    }

    public PositionCardView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mPositionMode = 3;
        init(context, attributeSet);
    }

    public PositionCardView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.mPositionMode = 3;
        init(context, attributeSet);
    }

    public void applyPositionMode() {
        float dimension = getContext().getResources().getDimension(com.ledger.jz.R.dimen.card_radius);
        float dimension2 = getContext().getResources().getDimension(com.ledger.jz.R.dimen.card_radius_small);
        int i10 = this.mPositionMode;
        if (i10 == 0) {
            com.ledger.jz.core.util.j.c(this, dimension, dimension, dimension2, dimension2);
            return;
        }
        if (i10 == 1) {
            setRadius(dimension2);
        } else if (i10 != 2) {
            setRadius(dimension);
        } else {
            com.ledger.jz.core.util.j.c(this, dimension2, dimension2, dimension, dimension);
        }
    }

    public void init(Context context, @Nullable AttributeSet attributeSet) {
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, com.ledger.jz.R.styleable.PositionCardView);
            this.mPositionMode = typedArrayObtainStyledAttributes.getInt(com.ledger.jz.R.styleable.PositionCardView_position_mode, 3);
            typedArrayObtainStyledAttributes.recycle();
        }
        setCardBackgroundColor(com.ledger.jz.core.util.c.h(context));
        applyPositionMode();
    }

    public int getPositionMode() {
        return this.mPositionMode;
    }

    public void setAsBottomItem() {
        setPositionMode(2);
    }

    public void setAsCenterItem() {
        setPositionMode(1);
    }

    public void setAsSingleItem() {
        setPositionMode(3);
    }

    public void setAsTopItem() {
        setPositionMode(0);
    }

    public void setPositionMode(int i10) {
        if (this.mPositionMode != i10) {
            this.mPositionMode = i10;
            applyPositionMode();
        }
    }
}
