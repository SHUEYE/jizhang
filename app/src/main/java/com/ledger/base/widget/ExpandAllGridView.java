package com.ledger.base.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.GridView;

/* JADX INFO: loaded from: classes3.dex */
public class ExpandAllGridView extends GridView {
    public ExpandAllGridView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public ExpandAllGridView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
    }
    public final void onMeasure(int i10, int i11) {
        super.onMeasure(i10, View.MeasureSpec.makeMeasureSpec(536870911, Integer.MIN_VALUE));
    }
}
