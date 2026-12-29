package com.cxincx.jz.detail.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import com.google.android.material.chip.ChipGroup;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
public class DetailActionChipGroup extends ChipGroup {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public DetailActionChip f1612l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public DetailActionChip f1613m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public DetailActionChip f1614n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public DetailActionChip f1615o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public DetailActionChip f1616p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public DetailActionChip f1617q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public DetailActionChip f1618r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public DetailActionChip f1619s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public DetailActionChip f1620t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public DetailActionChip f1621u;

    public DetailActionChipGroup(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public DetailActionChipGroup(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
    }

    public final DetailActionChip b(int i10, int i11) {
        DetailActionChip detailActionChip = (DetailActionChip) LayoutInflater.from(getContext()).inflate(com.cxincx.jz.R.layout.detail_action_chip_view, (ViewGroup) this, false);
        detailActionChip.setConfig(com.cxincx.jz.core.state.d.s().g(i10));
        if (i10 == 0) {
            this.f1612l = detailActionChip;
            return detailActionChip;
        }
        if (i10 == 1) {
            this.f1613m = detailActionChip;
            return detailActionChip;
        }
        if (i10 == 2) {
            this.f1614n = detailActionChip;
            return detailActionChip;
        }
        if (i10 == 3) {
            this.f1616p = detailActionChip;
            return detailActionChip;
        }
        if (i10 == 4) {
            this.f1615o = detailActionChip;
            return detailActionChip;
        }
        if (i10 == 5) {
            if (i11 == 0) {
                detailActionChip.setText(com.cxincx.jz.R.string.detail_create_preferential_none);
                this.f1617q = detailActionChip;
                return detailActionChip;
            }
            if (i11 == 2) {
                detailActionChip.setText(com.cxincx.jz.R.string.detail_create_handling_fee);
                this.f1618r = detailActionChip;
                return detailActionChip;
            }
            if (i11 == 3) {
                detailActionChip.setText(com.cxincx.jz.R.string.detail_create_interest);
                this.f1619s = detailActionChip;
            }
            return detailActionChip;
        }
        if (i10 == 6) {
            detailActionChip.setText(com.cxincx.jz.R.string.detail_create_borrow_date_repay);
            this.f1620t = detailActionChip;
            return detailActionChip;
        }
        if (i10 == 7) {
            this.f1621u = detailActionChip;
            return detailActionChip;
        }
        throw new IllegalArgumentException("chip type error:" + i10 + " " + i11);
    }

    public final void c(boolean z4) {
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 <= 7; i10++) {
            if (!z4 || i10 != 1) {
                if (i10 == 5) {
                    arrayList.add(b(i10, 0));
                    arrayList.add(b(i10, 2));
                    arrayList.add(b(i10, 3));
                } else {
                    arrayList.add(b(i10, 0));
                }
            }
        }
        Collections.sort(arrayList);
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            addView((DetailActionChip) it.next());
        }
    }
}
