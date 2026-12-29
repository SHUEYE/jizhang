package com.yanzhenjie.recyclerview;

import android.view.View;
import android.widget.OverScroller;

/* JADX INFO: loaded from: classes4.dex */
public final class h extends c {
    public h(int i10, View view) {
        super(i10, view);
    }

    public final void a(OverScroller overScroller, int i10, int i11) {
        overScroller.startScroll(-Math.abs(i10), 0, Math.abs(i10), 0, i11);
    }
    public final void b(OverScroller overScroller, int i10, int i11) {
        overScroller.startScroll(Math.abs(i10), 0, this.f6080b.getWidth() - Math.abs(i10), 0, i11);
    }
    public final c.Checker c(int i10, int i11) {
        c.Checker cVar = this.c;
        cVar.f3897a = i10;
        cVar.f3898b = i11;
        cVar.c = false;
        if (i10 == 0) {
            cVar.c = true;
        }
        if (i10 < 0) {
            cVar.f3897a = 0;
        }
        int i12 = cVar.f3897a;
        View view = this.f6080b;
        if (i12 > view.getWidth()) {
            cVar.f3897a = view.getWidth();
        }
        return cVar;
    }
    public final boolean d(float f3, int i10) {
        return f3 < ((float) (i10 - this.f6080b.getWidth()));
    }
}
