package com.cxincx.jz.detail.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.util.AttributeSet;
import androidx.core.view.ViewCompat;
import com.cxincx.jz.entity.DetailActionConfig;
import com.google.android.material.chip.Chip;

/* JADX INFO: loaded from: classes3.dex */
public class DetailActionChip extends Chip implements Comparable<DetailActionChip> {
    public DetailActionConfig.Item config;

    public DetailActionChip(Context context) {
        super(context);
    }

    public DetailActionChip(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public DetailActionChip(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
    }

    /* JADX DEBUG: Method merged with bridge method: compareTo(Ljava/lang/Object;)I */
    public int compareTo(DetailActionChip detailActionChip) {
        return this.config.order - detailActionChip.config.order;
    }

    public DetailActionConfig.Item getConfig() {
        return this.config;
    }
    public void setCheckable(boolean z4) {
        super.setCheckable(z4);
    }

    public void setConfig(DetailActionConfig.Item item) {
        this.config = item;
        if (item.hide) {
            super.setVisibility(8);
        }
    }
    public void setVisibility(int i10) {
        DetailActionConfig.Item item = this.config;
        if (item == null || !item.hide) {
            super.setVisibility(i10);
        } else if (getVisibility() != 8) {
            setVisibility(8);
        }
    }

    public void updateTextColor(boolean z4) {
        int iE;
        int iB;
        Context context = getContext();
        if (z4) {
            iE = f6.e.b(context, a6.c.colorOnSecondaryContainer, ViewCompat.MEASURED_STATE_MASK);
            iB = f6.e.b(context, a6.c.colorSecondaryContainer, ViewCompat.MEASURED_STATE_MASK);
        } else {
            iE = com.cxincx.jz.core.util.c.e(context);
            iB = f6.e.b(context, a6.c.colorSurfaceContainerHigh, ViewCompat.MEASURED_STATE_MASK);
        }
        setTextColor(iE);
        setChipBackgroundColor(ColorStateList.valueOf(iB));
    }
}
