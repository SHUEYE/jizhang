package com.ledger.base.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.drawable.ColorDrawable;
import android.util.AttributeSet;
import com.google.android.material.card.MaterialCardView;
import n2.g;

/* JADX INFO: loaded from: classes3.dex */
public class RadiusCardView extends MaterialCardView {
    public final float blRadius;
    public final float brRadius;
    public final Path path;
    public final float tlRadius;
    public final float trRadius;

    public RadiusCardView(Context context) {
        this(context, null);
    }

    public RadiusCardView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, a6.c.materialCardViewElevatedStyle);
    }

    public RadiusCardView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.path = new Path();
        setRadius(0.0f);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, g.RadiusCardView);
        this.tlRadius = typedArrayObtainStyledAttributes.getDimension(g.RadiusCardView_rcv_topLeftRadius, 0.0f);
        this.trRadius = typedArrayObtainStyledAttributes.getDimension(g.RadiusCardView_rcv_topRightRadius, 0.0f);
        this.brRadius = typedArrayObtainStyledAttributes.getDimension(g.RadiusCardView_rcv_bottomRightRadius, 0.0f);
        this.blRadius = typedArrayObtainStyledAttributes.getDimension(g.RadiusCardView_rcv_bottomLeftRadius, 0.0f);
        typedArrayObtainStyledAttributes.recycle();
        setBackground(new ColorDrawable());
    }

    public RectF getRectF() {
        Rect rect = new Rect();
        getDrawingRect(rect);
        return new RectF(rect);
    }
    public void onDraw(Canvas canvas) {
        RectF rectF = getRectF();
        float f3 = this.tlRadius;
        float f7 = this.trRadius;
        float f10 = this.brRadius;
        float f11 = this.blRadius;
        this.path.reset();
        this.path.addRoundRect(rectF, new float[]{f3, f3, f7, f7, f10, f10, f11, f11}, Path.Direction.CW);
        canvas.clipPath(this.path, Region.Op.INTERSECT);
        super.onDraw(canvas);
    }
}
