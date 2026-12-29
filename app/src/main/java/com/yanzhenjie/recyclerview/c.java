package com.yanzhenjie.recyclerview;

import android.view.View;
import android.widget.OverScroller;

/* JADX INFO: loaded from: classes4.dex */
public abstract class c {

    public static final class Checker {
        public int f3897a;
        public int f3898b;
        public boolean c;
    }

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f6079a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final View f6080b;
    public final Checker c = new Checker();

    public c(int i10, View view) {
        this.f6079a = i10;
        this.f6080b = view;
    }

    public abstract void a(OverScroller overScroller, int i10, int i11);

    public abstract void b(OverScroller overScroller, int i10, int i11);

    public abstract Checker c(int i10, int i11);

    public abstract boolean d(float f3, int i10);
}
