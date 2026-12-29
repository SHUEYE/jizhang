package com.ledger.base.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.GridView;

/* JADX INFO: loaded from: classes3.dex */
public class ExpandableGridView extends GridView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f1112a;

    public ExpandableGridView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f1112a = true;
    }

    public ExpandableGridView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f1112a = true;
    }
    public final void onMeasure(int i10, int i11) {
        if (!this.f1112a) {
            super.onMeasure(i10, i11);
            return;
        }
        super.onMeasure(i10, View.MeasureSpec.makeMeasureSpec(536870911, Integer.MIN_VALUE));
        getLayoutParams().height = getMeasuredHeight();
    }

    public void setExpanded(boolean z4) {
        this.f1112a = z4;
    }
}
