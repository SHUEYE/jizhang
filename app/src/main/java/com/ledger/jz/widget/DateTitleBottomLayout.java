package com.ledger.jz.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.ledger.jz.databinding.WidgetDateTitleBottomLayoutBinding;
import com.ledger.jz.detail.u0;

/* JADX INFO: loaded from: classes3.dex */
public class DateTitleBottomLayout extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public WidgetDateTitleBottomLayoutBinding f2423a;

    public DateTitleBottomLayout(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        a(context);
    }

    public DateTitleBottomLayout(@NonNull Context context, @Nullable AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        a(context);
    }

    public final void a(Context context) {
        WidgetDateTitleBottomLayoutBinding widgetDateTitleBottomLayoutBindingInflate = WidgetDateTitleBottomLayoutBinding.inflate(LayoutInflater.from(context));
        this.f2423a = widgetDateTitleBottomLayoutBindingInflate;
        widgetDateTitleBottomLayoutBindingInflate.imgLeft.setOnClickListener(new u0(4));
        this.f2423a.imgRight.setOnClickListener(new u0(5));
        this.f2423a.tvTitle.setOnClickListener(new u0(6));
    }
}
