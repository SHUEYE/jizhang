package com.yanzhenjie.recyclerview.widget;

import android.graphics.Canvas;
import android.graphics.drawable.ColorDrawable;
import android.view.View;

/* JADX INFO: loaded from: classes4.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ColorDrawable f6087a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f6088b;
    public final int c;

    public b(ColorDrawable colorDrawable, int i10, int i11) {
        this.f6087a = colorDrawable;
        this.f6088b = i10;
        this.c = i11;
    }

    public final void a(View view, Canvas canvas) {
        int left = view.getLeft();
        int i10 = this.f6088b;
        int i11 = left - i10;
        int bottom = view.getBottom();
        int right = view.getRight() + i10;
        int i12 = this.c + bottom;
        ColorDrawable colorDrawable = this.f6087a;
        colorDrawable.setBounds(i11, bottom, right, i12);
        colorDrawable.draw(canvas);
    }

    public final void b(View view, Canvas canvas) {
        int left = view.getLeft();
        int i10 = this.f6088b;
        int i11 = left - i10;
        int top = view.getTop();
        int i12 = this.c;
        int bottom = view.getBottom() + i12;
        ColorDrawable colorDrawable = this.f6087a;
        colorDrawable.setBounds(i11, top - i12, i10 + i11, bottom);
        colorDrawable.draw(canvas);
    }

    public final void c(View view, Canvas canvas) {
        int right = view.getRight();
        int top = view.getTop();
        int i10 = this.c;
        int i11 = top - i10;
        int i12 = this.f6088b + right;
        int bottom = view.getBottom() + i10;
        ColorDrawable colorDrawable = this.f6087a;
        colorDrawable.setBounds(right, i11, i12, bottom);
        colorDrawable.draw(canvas);
    }

    public final void d(View view, Canvas canvas) {
        int left = view.getLeft();
        int i10 = this.f6088b;
        int top = view.getTop();
        int i11 = this.c;
        int i12 = top - i11;
        ColorDrawable colorDrawable = this.f6087a;
        colorDrawable.setBounds(left - i10, i12, view.getRight() + i10, i11 + i12);
        colorDrawable.draw(canvas);
    }
}
