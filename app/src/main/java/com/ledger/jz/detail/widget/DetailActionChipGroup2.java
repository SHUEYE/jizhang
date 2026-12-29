package com.ledger.jz.detail.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import com.google.android.material.chip.ChipGroup;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
public class DetailActionChipGroup2 extends ChipGroup {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public DetailActionChip f1622l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public DetailActionChip f1623m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public DetailActionChip f1624n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public DetailActionChip f1625o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public DetailActionChip f1626p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public DetailActionChip f1627q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public DetailActionChip f1628r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public DetailActionChip f1629s;

    public DetailActionChipGroup2(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public DetailActionChipGroup2(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
    }

    public final void b(boolean z4) {
        ArrayList arrayList = new ArrayList();
        int i10 = z4 ? 15 : 12;
        for (int i11 = 8; i11 <= i10; i11++) {
            DetailActionChip detailActionChip = (DetailActionChip) LayoutInflater.from(getContext()).inflate(com.ledger.jz.R.layout.detail_action_chip_view, (ViewGroup) this, false);
            detailActionChip.setConfig(com.ledger.jz.core.state.d.s().g(i11));
            detailActionChip.setVisibility(8);
            if (i11 == 8) {
                detailActionChip.setText(com.ledger.jz.R.string.bx_none);
                this.f1622l = detailActionChip;
            } else if (i11 == 9) {
                detailActionChip.setText(com.ledger.jz.R.string.detail_refund_amount_none);
                this.f1623m = detailActionChip;
            } else if (i11 == 10) {
                detailActionChip.setText(com.ledger.jz.R.string.cycle_installment_none);
                detailActionChip.updateTextColor(false);
                this.f1624n = detailActionChip;
            } else if (i11 == 11) {
                detailActionChip.setText(com.ledger.jz.R.string.pre_income_none);
                this.f1625o = detailActionChip;
            } else if (i11 == 12) {
                this.f1626p = detailActionChip;
            } else if (i11 == 13) {
                this.f1627q = detailActionChip;
                detailActionChip.setText(com.ledger.jz.R.string.auto_income_to_bx);
                detailActionChip.updateTextColor(false);
            } else if (i11 == 14) {
                this.f1628r = detailActionChip;
                detailActionChip.setText(com.ledger.jz.R.string.auto_income_to_refund_speeding);
                detailActionChip.updateTextColor(false);
            } else {
                if (i11 != 15) {
                    throw new IllegalArgumentException(androidx.appcompat.app.f.g(i11, "chip2 type error:"));
                }
                this.f1629s = detailActionChip;
                detailActionChip.setText(com.ledger.jz.R.string.auto_income_to_pre_speeding);
                detailActionChip.updateTextColor(false);
            }
            arrayList.add(detailActionChip);
        }
        Collections.sort(arrayList);
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            addView((DetailActionChip) it.next());
        }
    }
}
