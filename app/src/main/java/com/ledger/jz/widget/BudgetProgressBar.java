package com.ledger.jz.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.view.ViewCompat;

/* JADX INFO: loaded from: classes3.dex */
public class BudgetProgressBar extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ProgressBar f2415a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public TextView f2416b;
    public View c;

    public BudgetProgressBar(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        a(context);
    }

    public BudgetProgressBar(@NonNull Context context, @Nullable AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        a(context);
    }

    public final void a(Context context) {
        ProgressBar progressBar = (ProgressBar) LayoutInflater.from(context).inflate(com.ledger.jz.R.layout.widget_budget_progress_layout, (ViewGroup) this, false);
        this.f2415a = progressBar;
        progressBar.setAlpha(0.7f);
        addView(this.f2415a);
        View view = new View(context);
        this.c = view;
        view.setBackgroundColor(com.ledger.jz.core.util.c.e(context));
        addView(this.c, new FrameLayout.LayoutParams(f1.b.j(context, 1.6f), f1.b.j(context, 4.0f)));
        this.c.setVisibility(8);
    }

    public void setProgress(int i10) {
        this.f2415a.setProgress(i10);
    }

    public void setProgressDrawable(Drawable drawable) {
        this.f2415a.setProgressDrawable(drawable);
    }

    public void setSecondaryProgress(int i10) {
        if (i10 < 0) {
            i10 = 0;
        }
        if (i10 > this.f2415a.getMax()) {
            i10 = this.f2415a.getMax();
        }
        TextView textView = this.f2416b;
        if (textView != null) {
            if (i10 == 0) {
                textView.setVisibility(8);
            } else {
                textView.setVisibility(0);
            }
        }
        if (i10 == 0) {
            this.c.setVisibility(8);
            return;
        }
        this.c.setVisibility(0);
        if (this.f2416b == null) {
            if (this.f2415a.getProgress() > i10) {
                this.c.setBackgroundColor(f6.e.b(getContext(), a6.c.colorOnPrimary, ViewCompat.MEASURED_STATE_MASK));
            } else {
                this.c.setBackgroundColor(com.ledger.jz.core.util.c.e(getContext()));
            }
        }
        post(new com.ledger.jz.main.budget.b(i10, 4, this));
    }

    public void setType(int i10) {
        int color;
        if (i10 == 0) {
            color = com.ledger.jz.core.state.d.f9447e ? getContext().getColor(com.ledger.jz.R.color.icon_type_red) : getContext().getColor(com.ledger.jz.R.color.icon_type_green);
        } else if (i10 == 1) {
            color = com.ledger.jz.core.state.d.f9447e ? getContext().getColor(com.ledger.jz.R.color.icon_type_green) : getContext().getColor(com.ledger.jz.R.color.icon_type_red);
        } else {
            color = getContext().getColor(com.ledger.jz.R.color.budget_balance_icon);
        }
        this.f2415a.setProgressTintList(ColorStateList.valueOf(color));
    }
}
